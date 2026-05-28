package de.likeherotozero.controller;

import de.likeherotozero.model.Co2Emission;
import de.likeherotozero.repository.Co2EmissionRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class AdminController {

    private final Co2EmissionRepository repository;

    public AdminController(Co2EmissionRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/admin")
    public String admin(Model model) {
        model.addAttribute("emissions", repository.findAll());
        return "admin";
    }

    @GetMapping("/admin/new")
    public String showForm(Model model) {
        model.addAttribute("emission", new Co2Emission());
        return "form";
    }

    @PostMapping("/admin/save")
    public String save(@ModelAttribute Co2Emission emission) {
        repository.save(emission);
        return "redirect:/admin";
    }

    @GetMapping("/admin/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        Co2Emission emission = repository.findById(id).orElseThrow();
        model.addAttribute("emission", emission);
        return "form";
    }

    @GetMapping("/admin/delete/{id}")
        public String delete(@PathVariable Long id) {
            repository.deleteById(id);
            return "redirect:/admin";
    }
}