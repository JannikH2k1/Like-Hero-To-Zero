package de.likeherotozero.controller;

import de.likeherotozero.model.Co2Emission;
import de.likeherotozero.repository.Co2EmissionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import java.util.List;

@Controller
public class HomeController {

    @Autowired
    private Co2EmissionRepository repository;

    @GetMapping("/")
        public String home(
            @RequestParam(required = false) String suche,
               Model model) {

            List<Co2Emission> daten;

            if (suche != null && !suche.isEmpty()) {
                daten = repository.findByCountryNameContainingIgnoreCase(suche);

                if (daten.isEmpty()) {
                    model.addAttribute("message", "Dieses Land ist leider nicht in der Liste verfügbar");
                    }
                    
            } else {
              daten = repository.findAll();
            }

            model.addAttribute("emissions", daten);

            return "index";
    }
}