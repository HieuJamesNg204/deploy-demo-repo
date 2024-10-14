package com.example.four_wheels.controller;

import com.example.four_wheels.model.Automaker;
import com.example.four_wheels.model.Car;
import com.example.four_wheels.service.AutomakerService;
import com.example.four_wheels.service.CarService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/fourwheels/cars")
public class CarController {
    private final CarService carService;
    private final AutomakerService automakerService;

    @Autowired
    public CarController(CarService carService,
                         AutomakerService automakerService) {
        this.carService = carService;
        this.automakerService = automakerService;
    }

    @GetMapping("/new")
    public String createCarForm(Model model) {
        Car car = new Car();
        List<Automaker> automakers = automakerService.getAllAutomakers();
        model.addAttribute("car", car);
        model.addAttribute("automakers", automakers);
        return "car-form";
    }

    @PostMapping
    public String addCar(@ModelAttribute("car") @Validated Car car, BindingResult result, Model model) {
        if (result.hasErrors()) {
            List<Automaker> automakers = automakerService.getAllAutomakers();
            model.addAttribute("automakers", automakers);
            return "car-form";
        }
        carService.saveCar(car);
        return "redirect:/fourwheels/cars";
    }

    @GetMapping
    public String displayCars(Model model) {
        List<Automaker> automakers = automakerService.getAllAutomakers();
        model.addAttribute("cars", carService.getAllCars());
        model.addAttribute("automakers", automakers);
        return "car-list";
    }

    @GetMapping("/getByAutomaker/{automakerName}")
    public String displayCarsByAutomaker(@PathVariable String automakerName, Model model) {
        List<Automaker> automakers = automakerService.getAllAutomakers();
        model.addAttribute("cars", carService.getCarsByAutomaker(automakerName));
        model.addAttribute("automakers", automakers);
        return "car-list";
    }

    @GetMapping("/{id}")
    public String displayCarDetail(@PathVariable Long id, Model model) {
        Car car = carService.getCarById(id);
        model.addAttribute("car", car);
        return (car != null)? "car-detail" : "car-not-found";
    }

    @GetMapping("/edit/{id}")
    public String createCarEdit(@PathVariable Long id, Model model) {
        Car car = carService.getCarById(id);
        List<Automaker> automakers = automakerService.getAllAutomakers();
        model.addAttribute("car", car);
        model.addAttribute("automakers", automakers);
        return (car != null)? "car-edit" : "car-not-found";
    }

    @PostMapping("/edit")
    public String updateCar(@ModelAttribute("car") @Validated Car car, BindingResult result, Model model) {
        if (result.hasErrors()) {
            List<Automaker> automakers = automakerService.getAllAutomakers();
            model.addAttribute("automakers", automakers);
            return "car-edit";
        }
        carService.saveCar(car);
        return "redirect:/fourwheels/cars/" + car.getId();
    }

    @GetMapping("/delete/{id}")
    public String deleteCar(@PathVariable Long id) {
        return carService.deleteCar(id)? "redirect:/fourwheels/cars" : "car-not-found";
    }
}