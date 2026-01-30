package com.fortress.BookingHub.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
public class ApartmentUnit {

    @Id
    private UUID id;
    private BigDecimal pricePerNight;

    private String name;


    // Veza sa slikama
    @OneToMany(mappedBy = "apartmentUnit", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ApartmentImage> images = new ArrayList<>();

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<ApartmentImage> getImages() {
        return images;
    }

    public void setImages(List<ApartmentImage> images) {
        this.images = images;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public BigDecimal getPricePerNight() {
        return pricePerNight;
    }

    public void setPricePerNight(BigDecimal pricePerNight) {
        this.pricePerNight = pricePerNight;
    }

    public ApartmentUnit(UUID id, BigDecimal pricePerNight) {
        this.id = id;
        this.pricePerNight = pricePerNight;
    }

    public ApartmentUnit(UUID unitId) {
    }

    public ApartmentUnit() {}

}
