package com.fortress.BookingHub.service.calendar;


import com.fortress.BookingHub.dto.calendar.CalendarDayDTO;
import com.fortress.BookingHub.entity.ApartmentImage;
import com.fortress.BookingHub.entity.ApartmentUnit;
import com.fortress.BookingHub.repository.ApartmentImageRepository;
import com.fortress.BookingHub.repository.ApartmentUnitRepository;
import com.fortress.BookingHub.repository.AvailabilityRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.UUID;

@Service
public class ApartmentService {

    @Autowired
    private ApartmentUnitRepository apartmentRepo;

    @Autowired
    private ApartmentImageRepository apartmentImageRepository;


    public List<ApartmentUnit> apartmentUnitList() {
        return apartmentRepo.findAll();
    }


    private final Path root = Paths.get("uploads/apartments");

        @Transactional
        public void uploadImages(UUID apartmentId, List<MultipartFile> files) {

            if (files.size() > 10) {
                throw new RuntimeException("Max 10 images allowed");
            }

            ApartmentUnit apartment = apartmentRepo.findById(apartmentId)
                    .orElseThrow(() -> new RuntimeException("Apartment not found"));

            try {
                Path apartmentDir = root.resolve(apartmentId.toString());
                Files.createDirectories(apartmentDir);

                for (MultipartFile file : files) {

                    String fileName = UUID.randomUUID() + "_" + file.getOriginalFilename();
                    Path filePath = apartmentDir.resolve(fileName);

                    Files.copy(
                            file.getInputStream(),
                            filePath,
                            StandardCopyOption.REPLACE_EXISTING
                    );

                    ApartmentImage image = new ApartmentImage();
                    image.setFileName(fileName);
                    image.setFilePath("/uploads/apartments/" + apartmentId + "/" + fileName);
                    image.setApartmentUnit(apartment);

                    apartmentImageRepository.save(image);
                }

            } catch (IOException e) {
                throw new RuntimeException("Image upload failed", e);
            }
        }
    }



