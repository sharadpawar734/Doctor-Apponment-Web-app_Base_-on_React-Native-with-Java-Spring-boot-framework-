package com.example.Medikart.controller;


import com.example.Medikart.model.Speciality;
import com.example.Medikart.service.SpecialityServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/specialities")
public class SpecialityController {

    @Autowired
    private SpecialityServices specialityServices;

    @GetMapping
    public List<Speciality> getAll(){
     return specialityServices.getAll();
    }
}
