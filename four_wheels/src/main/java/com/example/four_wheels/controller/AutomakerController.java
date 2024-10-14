package com.example.four_wheels.controller;

import com.example.four_wheels.model.Automaker;
import com.example.four_wheels.service.AutomakerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/fourwheels/automakers")
public class AutomakerController {
    private final AutomakerService automakerService;

    @Autowired
    public AutomakerController(AutomakerService automakerService) {
        this.automakerService = automakerService;
    }

    @GetMapping("/new")
    public String createAutomakerForm(Model model) {
        Automaker automaker = new Automaker();
        model.addAttribute("automaker", automaker);
        return "automaker-form";
    }

    @PostMapping()
    public String addAutomaker(@ModelAttribute("automaker") @Validated Automaker automaker,
                               BindingResult result) {
        if (result.hasErrors()) {
            return "automaker-form";
        }

        return automakerService.saveAutomaker(automaker)?
                "redirect:/fourwheels/automakers" : "automaker-conflict";
    }

    @GetMapping
    public String displayAutomakers(Model model) {
        model.addAttribute("automakers", automakerService.getAllAutomakers());
        return "automaker-list";
    }

    @GetMapping("/edit/{id}")
    public String createAutomakerEdit(@PathVariable Long id, Model model) {
        Automaker automaker = automakerService.getAutomakerById(id);
        model.addAttribute("automaker", automaker);
        return (automaker != null)? "automaker-edit" : "automaker-not-found";
    }

    @PostMapping("/edit")
    public String updateAutomaker(@ModelAttribute("automaker") @Validated Automaker automaker,
                                  BindingResult result) {
        if (result.hasErrors()) {
            return "automaker-edit";
        }
        return automakerService.saveAutomaker(automaker)?
                "redirect:/fourwheels/automakers" : "automaker-conflict";
    }

    @GetMapping("/delete/{id}")
    public String deleteAutomaker(@PathVariable Long id) {
        return automakerService.deleteAutomaker(id)?
                "redirect:/fourwheels/automakers" : "automaker-not-found";
    }
}