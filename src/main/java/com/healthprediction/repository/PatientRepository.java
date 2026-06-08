package com.healthprediction.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.healthprediction.entity.Patient;

@Repository
public interface PatientRepository
        extends JpaRepository<Patient, Integer> {

}