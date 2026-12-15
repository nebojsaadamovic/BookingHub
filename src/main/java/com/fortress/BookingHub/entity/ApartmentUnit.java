package com.fortress.BookingHub.entity;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name="apartment_unit") // naziv tabele
public class ApartmentUnit {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    private BigDecimal pricePerNight;
    private String name;
    private int maxGuests;

    // Veza sa slikama
    @OneToMany(mappedBy = "apartmentUnit", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ApartmentImage> images = new ArrayList<>();

    // Veza sa opstinama
    @ManyToOne
    @JoinColumn(name = "municipality_id")
    private Municipality municipality;

    @OneToMany
    @JoinColumn(name = "unitId") // Kažeš mu da koristi unitId iz druge tabele za spajanje
    private List<AvailabilityDay> availabilityDays;

    @ManyToOne
    @JoinColumn(name = "user_id") // kolona u tabeli apartment_unit
    private User user;

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public List<AvailabilityDay> getAvailabilityDay() {
        return availabilityDays;
    }

    public void setAvailabilityDays(List<AvailabilityDay> availabilityDay) {
        this.availabilityDays = availabilityDay;
    }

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

    public Municipality getMunicipality() {
        return municipality;
    }

    public void setMunicipality(Municipality municipality) {
        this.municipality = municipality;
    }


    public int getMaxGuests() {
        return maxGuests;
    }

    public void setMaxGuests(int maxGuests) {
        this.maxGuests = maxGuests;
    }




    public ApartmentUnit(UUID id, BigDecimal pricePerNight) {
        this.id = id;
        this.pricePerNight = pricePerNight;
    }

    public ApartmentUnit(UUID unitId) {
    }

    public ApartmentUnit() {}

}
