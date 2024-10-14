package com.example.four_wheels.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.util.List;

@Entity
@Table
public class Automaker {
    @Id
    @SequenceGenerator(
            name = "automaker_sequence",
            sequenceName = "automaker_sequence",
            allocationSize = 1
    )
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "automaker_sequence"
    )
    private Long id;
    private String name;

    @JsonIgnore
    @OneToMany(
            mappedBy = "automaker",
            cascade = CascadeType.ALL
    )
    private List<Car> cars;

    public Automaker() {}

    public Automaker(String name) {
        this.name = name;
    }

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

    public List<Car> getCars() {
        return cars;
    }

    public void setCars(List<Car> cars) {
        this.cars = cars;
    }
}