package com.example.Medikart.repository;

import com.example.Medikart.model.Docter;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DoctorRepository extends MongoRepository<Docter,String> {

}
