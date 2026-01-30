package com.fortress.BookingHub.controller;

import com.fortress.BookingHub.dto.calendar.CalendarDayDTO;
import com.fortress.BookingHub.entity.ApartmentImage;
import com.fortress.BookingHub.entity.ApartmentUnit;
import com.fortress.BookingHub.repository.ApartmentUnitRepository;
import com.fortress.BookingHub.service.calendar.ApartmentService;
import com.fortress.BookingHub.service.icalsync.ICalSyncService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/apartments")
@RequiredArgsConstructor
public class ApartmentController {

    @Autowired
    private ApartmentService apartmentService;

    @Autowired
    private ApartmentUnitRepository apartmenRepo;

    @GetMapping("/list")
    public List<ApartmentUnit> getListApartments() {
        return apartmenRepo.findAll();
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



}
