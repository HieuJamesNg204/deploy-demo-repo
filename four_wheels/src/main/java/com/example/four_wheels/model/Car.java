package com.example.four_wheels.model;

import jakarta.persistence.*;

@Entity
@Table
public class Car {
    @Id
    @SequenceGenerator(
            name = "car_sequence",
            sequenceName = "car_sequence",
            allocationSize = 1
    )
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "car_sequence"
    )
    private Long id;

    @ManyToOne
    @JoinColumn(name = "automaker_id")
    private Automaker automaker;

    private String model;
    private Integer year;
    private String bodyStyle;
    private Long price;
    private String colour;
    private String engineType;
    private String transmission;
    private Double mileage;
    private Integer seatingCapacity;

    public Car() {}

    public Car(Automaker automaker,
               String model,
               Integer year,
               String bodyStyle,
               Long price,
               String colour,
               String engineType,
               String transmission,
               Double mileage,
               Integer seatingCapacity) {
        this.automaker = automaker;
        this.model = model;
        this.year = year;
        this.bodyStyle = bodyStyle;
        this.price = price;
        this.colour = colour;
        this.engineType = engineType;
        this.transmission = transmission;
        this.mileage = mileage;
        this.seatingCapacity = seatingCapacity;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Automaker getAutomaker() {
        return automaker;
    }

    public void setAutomaker(Automaker automaker) {
        this.automaker = automaker;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public Integer getYear() {
        return year;
    }

    public void setYear(Integer year) {
        this.year = year;
    }

    public String getBodyStyle() {
        return bodyStyle;
    }

    public void setBodyStyle(String bodyStyle) {
        this.bodyStyle = bodyStyle;
    }

    public Long getPrice() {
        return price;
    }

    public void setPrice(Long price) {
        this.price = price;
    }

    public String getColour() {
        return colour;
    }

    public void setColour(String colour) {
        this.colour = colour;
    }

    public String getEngineType() {
        return engineType;
    }

    public void setEngineType(String engineType) {
        this.engineType = engineType;
    }

    public String getTransmission() {
        return transmission;
    }

    public void setTransmission(String transmission) {
        this.transmission = transmission;
    }

    public Double getMileage() {
        return mileage;
    }

    public void setMileage(Double mileage) {
        this.mileage = mileage;
    }

    public Integer getSeatingCapacity() {
        return seatingCapacity;
    }

    public void setSeatingCapacity(Integer seatingCapacity) {
        this.seatingCapacity = seatingCapacity;
    }
}