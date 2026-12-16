package com.milia.ventevelos.controller;

import com.milia.ventevelos.repository.EmployeRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class EmployeController {

    private final EmployeRepository employeRepository;

    public EmployeController(EmployeRepository employeRepository) {
        this.employeRepository = employeRepository;
    }

    @GetMapping("/employes")
    public String listerEmployes(Model model) {
        model.addAttribute("employes", employeRepository.findAll());
        return "employes";
    }
}
