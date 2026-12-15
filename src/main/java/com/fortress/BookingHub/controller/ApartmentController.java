package com.fortress.BookingHub.controller;

import com.fortress.BookingHub.dto.apartment.ApartmentDTO;
import com.fortress.BookingHub.dto.apartment.ApartmentWithImagesDTO;
import com.fortress.BookingHub.entity.ApartmentImage;
import com.fortress.BookingHub.entity.ApartmentUnit;
import com.fortress.BookingHub.entity.Municipality;
import com.fortress.BookingHub.repository.ApartmentUnitRepository;
import com.fortress.BookingHub.repository.MunicipalityRepository;
import com.fortress.BookingHub.service.calendar.ApartmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/apartments")
@RequiredArgsConstructor
public class ApartmentController {

    @Autowired
    private ApartmentService apartmentService;

    @Autowired
    private ApartmentUnitRepository apartmenRepo;

    @Autowired
    private MunicipalityRepository municipalityRepository;


    @GetMapping("/list")
    public ResponseEntity<List<ApartmentWithImagesDTO>> findAllWithImages() {
        return ResponseEntity.ok(apartmentService.getAllApartments());
    }



    //upload slike
    @PostMapping(
            value = "/{id}/images",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    public ResponseEntity<?> uploadImages(
            @PathVariable UUID id,
            @RequestParam("images") List<MultipartFile> files
    ) {
        apartmentService.uploadImages(id, files);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/{id}/images")
    public List<String> getImages(@PathVariable UUID id) {
        ApartmentUnit apartment = apartmenRepo.findById(id)
                .orElseThrow();

        return apartment.getImages()
                .stream()
                .map(ApartmentImage::getFilePath)
                .toList();
    }


    @GetMapping("/search")
    public ResponseEntity<List<ApartmentDTO>> searchApartments(
            @RequestParam(required = false) String city,
            @RequestParam(required = false) Integer guests,
            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateFrom,
            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateTo
    ) {
        return ResponseEntity.ok(
                apartmentService.search(city, guests, dateFrom, dateTo)
        );
    }



    @GetMapping("/list/cities")
    public ResponseEntity<List<Municipality>> findAllmunicipality() {
        return ResponseEntity.ok(municipalityRepository.findAll());
    }

    @GetMapping("/{apartmentUnitId}/main-image")
    public ResponseEntity<?> getMainImage(@PathVariable UUID apartmentUnitId) {
        ApartmentImage mainImage = apartmentService.getMainImage(apartmentUnitId);

        if (mainImage == null) {
            return ResponseEntity.notFound().build();
        }

        // možeš vratiti ceo entity ili samo putanju
        return ResponseEntity.ok(Map.of(
                "fileName", mainImage.getFileName(),
                "filePath", mainImage.getFilePath()
        ));
    }

    @PostMapping("/create")
    public ResponseEntity<ApartmentDTO> createApartment(
            @RequestBody ApartmentDTO dto
    ) {
        ApartmentDTO saved = apartmentService.createApartment(dto);

        return ResponseEntity.status(201).body(saved);
    }

}
