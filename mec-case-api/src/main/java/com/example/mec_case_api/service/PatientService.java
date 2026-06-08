package com.example.mec_case_api.service;

import com.example.mec_case_api.dto.PatientRequest;
import com.example.mec_case_api.dto.PatientResponse;
import com.example.mec_case_api.exception.ResourceNotFoundException;
import com.example.mec_case_api.model.Patient;
import com.example.mec_case_api.repository.PatientRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class PatientService {

    private final PatientRepository patientRepository;

    public PatientService(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    public List getAllPatients(){
        return patientRepository.findAll().stream().map(this::mapToResponse).toList();
    }

    public PatientResponse createPatient(PatientRequest request){
        Patient patient = new Patient(request.getFirstName(), request.getLastName(), request.getAge());
        Patient savedPatient = patientRepository.save(patient);
        return mapToResponse(savedPatient);
    }

    public PatientResponse getPatientById(Long id){
        Patient patient = findPatientEntityById(id);
        return mapToResponse(patient);
    }

    public PatientResponse updatePatient(Long id, PatientRequest request){
        Patient patient = findPatientEntityById(id);

        patient.setFirstName(request.getFirstName());
        patient.setLastName(request.getLastName());
        patient.setAge(request.getAge());
        Patient savedPatient =  patientRepository.save(patient);
        return mapToResponse(savedPatient);
    }


    public void deletePatient(Long id){
        Patient patient = findPatientEntityById(id);
        patientRepository.delete(patient);
    }

    public List<PatientResponse> getPatientsByFirstName(String firstName) {
        return patientRepository.findByFirstName(firstName)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    public List<PatientResponse> getPatientsByMinimumAgeOrderedByLastName(int age) {
        return patientRepository.findPatientsByMinimumAgeOrderedByLastName(age)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    private PatientResponse mapToResponse(Patient patient){
        return new PatientResponse(
                patient.getId(),
                patient.getFirstName(),
                patient.getLastName(),
                patient.getAge());
    }

    private Patient findPatientEntityById(Long id){
        return patientRepository.findById(id).
                orElseThrow(() -> new ResourceNotFoundException("Patient with id " + id + " was not found" ));
    }
}
