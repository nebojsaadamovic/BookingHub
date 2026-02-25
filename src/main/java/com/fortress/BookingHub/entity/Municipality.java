package com.fortress.BookingHub.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.util.List;

@Entity
public class Municipality {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @OneToMany(mappedBy = "municipality")
    @JsonIgnore
    private List<ApartmentUnit> apartments;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<ApartmentUnit> getApartments() {
        return apartments;
    }

    public void setApartments(List<ApartmentUnit> apartments) {
        this.apartments = apartments;
    }

    public Municipality() {
    }
}
