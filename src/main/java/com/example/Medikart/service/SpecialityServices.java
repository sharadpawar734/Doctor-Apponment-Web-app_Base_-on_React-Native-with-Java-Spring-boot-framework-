package com.example.Medikart.service;

import com.example.Medikart.model.Speciality;
import com.example.Medikart.repository.SpecialityRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SpecialityServices {

    @Autowired
    private SpecialityRepository specialityRepository;

    public List<Speciality> getAll(){
       return specialityRepository.findAll();
    }
}
