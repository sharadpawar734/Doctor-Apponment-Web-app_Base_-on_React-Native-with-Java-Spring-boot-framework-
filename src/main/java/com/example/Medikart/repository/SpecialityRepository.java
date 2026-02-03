package com.example.Medikart.repository;

import com.example.Medikart.model.Speciality;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface SpecialityRepository extends MongoRepository<Speciality, String> {

}
