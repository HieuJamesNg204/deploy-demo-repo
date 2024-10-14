package com.example.four_wheels.service;

import com.example.four_wheels.model.Car;
import com.example.four_wheels.repository.CarRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CarService {
    private final CarRepository carRepository;

    @Autowired
    public CarService(CarRepository carRepository) {
        this.carRepository = carRepository;
    }

    public void saveCar(Car car) {
        carRepository.save(car);
    }

    public List<Car> getAllCars() {
        return carRepository.findAll();
    }

    public Car getCarById(Long id) {
        return carRepository.findById(id).orElse(null);
    }

    public List<Car> getCarsByAutomaker(String automakerName) {
        return carRepository.findByAutomaker(automakerName).orElse(null);
    }

    public boolean updateCar(Long id, Car updated) {
        Car carById = getCarById(id);
        if (carById == null) {
            return false;
        }

        carById.setAutomaker(updated.getAutomaker());
        carById.setModel(updated.getModel());
        carById.setYear(updated.getYear());
        carById.setBodyStyle(updated.getBodyStyle());
        carById.setPrice(updated.getPrice());
        carById.setColour(updated.getColour());
        carById.setEngineType(updated.getEngineType());
        carById.setTransmission(updated.getTransmission());
        carById.setMileage(updated.getMileage());
        carById.setSeatingCapacity(updated.getSeatingCapacity());
        carRepository.save(carById);

        return true;
    }

    public boolean deleteCar(Long id) {
        Car carById = getCarById(id);
        if (carById != null) {
            carRepository.deleteById(id);
            return true;
        } else {
            return false;
        }
    }
}