package com.fortress.BookingHub.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

@Entity
public class ApartmentImage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fileName;
    private String filePath; // npr: /uploads/apartments/{id}/img1.jpg

    @ManyToOne(fetch = FetchType.LAZY, optional = true)
    @JoinColumn(name = "apartment_unit_id", nullable = true)
    @JsonIgnore
    private ApartmentUnit apartmentUnit;

    @Column(name = "main_img", nullable = false)
    private Boolean mainImg = false;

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

    public Boolean getMainImg() {
        return mainImg;
    }

    public void setMainImg(Boolean mainImg) {
        this.mainImg = mainImg;
    }

    public ApartmentImage() {
    }
}

