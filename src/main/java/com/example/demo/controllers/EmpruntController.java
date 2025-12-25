package com.example.demo.controllers;

import org.springframework.ui.Model;
import com.example.demo.service.IEmpruntService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;


@Controller
@RequestMapping("/emprunts")
public class EmpruntController {
    private final IEmpruntService service;
    public EmpruntController(IEmpruntService service){this.service=service;}

    @GetMapping("/utilisateur/{id}")
    public String list(@PathVariable Long id, Model m){
        m.addAttribute("emprunts", service.getEmpruntsParUtilisateur(id));
        return "emprunts";
    }
}

