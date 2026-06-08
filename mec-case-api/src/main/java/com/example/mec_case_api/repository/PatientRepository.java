package com.example.mec_case_api.repository;

import com.example.mec_case_api.model.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface PatientRepository extends JpaRepository<Patient, Long> {

    List<Patient> findByFirstName(String firstName);

    @Query("SELECT p FROM Patient p WHERE p.age >= :age ORDER BY p.lastName")
    List<Patient> findPatientsByMinimumAgeOrderedByLastName(@Param("age") int age);

}
