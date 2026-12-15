package com.fortress.BookingHub.service.calendar;

import com.fortress.BookingHub.dto.apartment.ApartmentDTO;
import com.fortress.BookingHub.dto.apartment.CreateApartmentDTO;
import com.fortress.BookingHub.dto.apartment.ApartmentImageDTO;
import com.fortress.BookingHub.dto.apartment.ApartmentWithImagesDTO;
import com.fortress.BookingHub.dto.apartment.AvailabilityDayDTO;
import com.fortress.BookingHub.entity.*;
import com.fortress.BookingHub.repository.ApartmentImageRepository;
import com.fortress.BookingHub.repository.ApartmentUnitRepository;
import com.fortress.BookingHub.repository.AvailabilityRepository;
import com.fortress.BookingHub.repository.MunicipalityRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;


@Service
public class ApartmentService {

    @Autowired
    private ApartmentUnitRepository apartmentRepo;

    @Autowired
    private ApartmentImageRepository apartmentImageRepository;

    @Autowired
    private AvailabilityRepository availabilityRepository;

    @Autowired
    private MunicipalityRepository municipalityRepository;


    public List<ApartmentUnit> apartmentUnitList() {
        return apartmentRepo.findAll();
    }


    private final Path root = Paths.get("uploads/apartments");

//    @Transactional
//    public void uploadImages(UUID apartmentId, List<MultipartFile> files) {
//
//        if (files.size() > 10) {
//            throw new RuntimeException("Max 10 images allowed");
//        }
//
//        ApartmentUnit apartment = apartmentRepo.findById(apartmentId)
//                .orElseThrow(() -> new RuntimeException("Apartment not found"));
//
//        try {
//            Path apartmentDir = root.resolve(apartmentId.toString());
//            Files.createDirectories(apartmentDir);
//
//            for (MultipartFile file : files) {
//
//                String fileName = UUID.randomUUID() + "_" + file.getOriginalFilename();
//                Path filePath = apartmentDir.resolve(fileName);
//
//                Files.copy(
//                        file.getInputStream(),
//                        filePath,
//                        StandardCopyOption.REPLACE_EXISTING
//                );
//
//                ApartmentImage image = new ApartmentImage();
//                image.setFileName(fileName);
//                image.setFilePath("/uploads/apartments/" + apartmentId + "/" + fileName);
//                image.setApartmentUnit(apartment);
//
//                apartmentImageRepository.save(image);
//            }
//
//        } catch (IOException e) {
//            throw new RuntimeException("Image upload failed", e);
//        }
//    }

    @Transactional
    public void uploadImages(UUID apartmentId, List<MultipartFile> files) {

        if (files == null || files.isEmpty()) {
            throw new RuntimeException("At least one image is required");
        }

        if (files.size() > 10) {
            throw new RuntimeException("Max 10 images allowed");
        }

        ApartmentUnit apartment = apartmentRepo.findById(apartmentId)
                .orElseThrow(() -> new RuntimeException("Apartment not found"));

        try {
            Path apartmentDir = root.resolve(apartmentId.toString());
            Files.createDirectories(apartmentDir);

            for (MultipartFile file : files) {
                if (file.isEmpty()) {
                    continue;
                }

                String originalFilename = file.getOriginalFilename() != null
                        ? Paths.get(file.getOriginalFilename())
                        .getFileName().toString()
                        : "image";

                String fileName = UUID.randomUUID() + "_" + originalFilename;
                Path filePath = apartmentDir.resolve(fileName);

                try (var inputStream = file.getInputStream()) {
                    Files.copy(
                            inputStream,
                            filePath,
                            StandardCopyOption.REPLACE_EXISTING
                    );
                }

                ApartmentImage image = new ApartmentImage();
                image.setFileName(fileName);
                image.setFilePath(
                        "/uploads/apartments/" + apartmentId + "/" + fileName
                );
                image.setApartmentUnit(apartment);

                apartmentImageRepository.save(image);
            }
        } catch (IOException e) {
            throw new RuntimeException("Image upload failed", e);
        }
    }

    public List<ApartmentDTO> search(String city, Integer guests, LocalDate dateFrom, LocalDate dateTo) {
        // 1. Pronađi apartmane (tvoj postojeći query)
        List<ApartmentUnit> apartments = apartmentRepo.searchAvailableApartments(city, guests, dateFrom, dateTo);

        if (apartments.isEmpty()) return List.of();

        // 2. Izvuci sve njihove ID-eve
        List<UUID> unitIds = apartments.stream().map(ApartmentUnit::getId).toList();

        // 3. Povuci sve dane dostupnosti za te ID-eve iz tabele availability
        List<AvailabilityDay> allDays = availabilityRepository.findAllByUnitIdIn(unitIds);

        // 4. Mapiraj u DTO i ručno "prilepi" dane filtriranjem po unitId
        return apartments.stream()
                .map(a -> new ApartmentDTO(
                        a.getId(),
                        a.getName(),
                        a.getMaxGuests(),
                        a.getPricePerNight(),
                        a.getMunicipality() != null ? a.getMunicipality().getName() : "Nepoznato",
                        a.getUser() != null ? new User(
                                a.getUser().getId(),
                                a.getUser().getEmail(),
                                a.getUser().getFirstName(),
                                a.getUser().getLastName()
                        ) : null,
                        allDays.stream() //List<AvailabilityDayDTO> unavailableDays,
                                .filter(d -> d.getUnitId().equals(a.getId())) // Ovde ih spajamo
                                .map(d -> new AvailabilityDayDTO(d.getDate(), d.getStatus().name()))
                                .toList(),

                        // 2️⃣ images DTO
                        a.getImages().stream()
                                .map(img -> new ApartmentImageDTO(
                                        img.getId(),
                                        img.getFileName(),
                                        img.getFilePath()
                                ))
                                .toList()
                ))
                .toList();
    }

    public List<ApartmentWithImagesDTO> getAllApartments() {
        return apartmentRepo.findAll().stream()
                .map(a -> new ApartmentWithImagesDTO(
                        a.getId(),
                        a.getName(),
                        a.getMaxGuests(),
                        a.getPricePerNight(),
                        a.getImages().stream()
                                .map(ApartmentImage::getFilePath)
                                .toList()
                ))
                .toList();
    }


    public ApartmentImage getMainImage(UUID apartmentUnitId) {
        return apartmentImageRepository.findByApartmentUnitIdAndMainImgTrue(apartmentUnitId)
                .orElse(null); // ili baci custom exception ako želiš
    }



    @Transactional
    public ApartmentDTO createApartment(ApartmentDTO dto) {
        ApartmentUnit apartment = new ApartmentUnit();

        apartment.setName(dto.name());
        apartment.setMaxGuests(dto.maxGuests());
        apartment.setPricePerNight(dto.pricePerNight());

        System.out.println("dto.city()");
        System.out.println(dto.city());
        Municipality municipality = municipalityRepository
                .findByName(dto.city())
                .orElseThrow(() ->
                        new RuntimeException("Municipality not found")
                );

        apartment.setMunicipality(municipality);

        ApartmentUnit saved = apartmentRepo.save(apartment);

        return new ApartmentDTO(
                saved.getId(),
                saved.getName(),
                saved.getMaxGuests(),
                saved.getPricePerNight(),
                saved.getMunicipality().getName(),
                saved.getUser(),
                List.of(),
                List.of()
        );
    }
}