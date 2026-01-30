package com.fortress.BookingHub.entity;

import jakarta.persistence.*;

import java.util.UUID;

@Entity
public class ApartmentImage {

    @Id
    @GeneratedValue
    private Long id;

    private String fileName;
    private String filePath; // npr: /uploads/apartments/{id}/img1.jpg

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "apartment_unit_id")
    private ApartmentUnit apartmentUnit; // ime mora da odgovara mappedBy

    // getters / setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public String getFilePath() {
        return filePath;
    }

    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }

    public ApartmentUnit getApartmentUnit() {
        return apartmentUnit;
    }

    public void setApartmentUnit(ApartmentUnit apartmentUnit) {
        this.apartmentUnit = apartmentUnit;
    }

    public ApartmentImage() {
    }
}

