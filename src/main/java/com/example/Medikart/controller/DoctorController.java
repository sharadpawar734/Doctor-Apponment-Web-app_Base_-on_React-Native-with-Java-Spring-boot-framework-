package com.example.Medikart.controller;

import com.example.Medikart.dto.DoctorDto;
import com.example.Medikart.model.Docter;
import com.example.Medikart.service.DoctorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/doctors")
public class DoctorController {

    @Autowired
    private DoctorService doctorService;


    @GetMapping
    public List<DoctorDto> getDoctors(){
        return doctorService.getAllDoctors();
    }
    @PostMapping
    public ResponseEntity<Docter> create(Docter docter){
        return new ResponseEntity<>(doctorService.createDoctor(docter), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public DoctorDto getDoctor(@PathVariable String id){
        return doctorService.getDoctorById(id);
    }
}
