package com.example.four_wheels.service;

import com.example.four_wheels.model.Automaker;
import com.example.four_wheels.repository.AutomakerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AutomakerService {
    private final AutomakerRepository automakerRepository;

    @Autowired
    public AutomakerService(AutomakerRepository automakerRepository) {
        this.automakerRepository = automakerRepository;
    }

    public boolean saveAutomaker(Automaker automaker) {
        Optional<Automaker> automakerOptional = automakerRepository.findByName(automaker.getName());
        if (automakerOptional.isPresent()) {
            return false;
        }
        automakerRepository.save(automaker);
        return true;
    }

    public List<Automaker> getAllAutomakers() {
        return automakerRepository.findAll();
    }

    public Automaker getAutomakerById(Long id) {
        return automakerRepository.findById(id).orElse(null);
    }

    public Integer updateAutomaker(Long id, Automaker updated) {
        Automaker automakerById = getAutomakerById(id);
        if (automakerById == null) {
            return 404; // Not found
        }

        Optional<Automaker> automakerOptional = automakerRepository.findByName(updated.getName());
        if (automakerOptional.isPresent()) {
            return 409; // Conflict
        }

        automakerById.setName(updated.getName());
        automakerRepository.save(automakerById);

        return 200; // OK
    }

    public boolean deleteAutomaker(Long id) {
        Automaker automakerById = getAutomakerById(id);
        if (automakerById != null) {
            automakerRepository.deleteById(id);
            return true;
        } else {
            return false;
        }
    }
}