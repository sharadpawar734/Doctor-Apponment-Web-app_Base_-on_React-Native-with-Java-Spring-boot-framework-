package com.example.Medikart.service;

import com.example.Medikart.dto.DoctorDto;
import com.example.Medikart.model.Docter;
import com.example.Medikart.repository.DoctorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class DoctorService {

    @Autowired
    private DoctorRepository doctorRepository;

    public List<DoctorDto> getAllDoctors() {
     List<Docter> doctors = doctorRepository.findAll();
       return doctors.stream().map(docter -> DoctorDto.builder()
                  .email(docter.getEmail())
                  .name(docter.getName())
                  .id(docter.getId())
                  .phone(docter.getPhone())
                  .availableTimeSlots(docter.getAvailableTimeSlots())
                  .image(docter.getImage())
                  .fee(docter.getConsultations())
                  .rating(docter.getRating())
                  .user(docter.getUser().getId())
                  .specialty(docter.getSpeciality().getId())
                  .build()).collect(Collectors.toList());
    }

    public DoctorDto getDoctorById(String doctorId){
        return doctorRepository.findById(doctorId)
                .map(docter -> DoctorDto.builder()
                        .email(docter.getEmail())
                        .name(docter.getName())
                        .id(docter.getId())
                        .phone(docter.getPhone())
                        .availableTimeSlots(docter.getAvailableTimeSlots())
                        .image(docter.getImage())
                        .fee(docter.getConsultations())
                        .rating(docter.getRating())
                        .user(docter.getUser().getId())
                        .specialty(docter.getSpeciality().getId())
                        .build())
                .orElseThrow(() -> new RuntimeException("Doctors not found"));
    }

    public Docter createDoctor(Docter docter) {
        return doctorRepository.save(docter);
    }
}
