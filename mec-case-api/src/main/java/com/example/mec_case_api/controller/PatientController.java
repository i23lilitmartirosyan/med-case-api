package com.example.mec_case_api.controller;

import com.example.mec_case_api.dto.PatientRequest;
import com.example.mec_case_api.dto.PatientResponse;
import com.example.mec_case_api.model.Patient;
import com.example.mec_case_api.service.PatientService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/patients")
@Tag(name = "Patients", description = "Endpoints for managing patient records")
public class PatientController {
    private final PatientService patientService;

    public PatientController(PatientService patientService){
        this.patientService = patientService;
    }


    @GetMapping()
    @Operation(summary = "Get all patients", description = "Returns a list of all patients")
    public ResponseEntity<List<Patient>> getAllPatients(){
        return ResponseEntity.ok(patientService.getAllPatients());
    }

    @PostMapping()
    @Operation(summary = "Create patient", description = "Creates a new patient record")
    public ResponseEntity<PatientResponse> createPatient(@Valid @RequestBody PatientRequest request){
        PatientResponse createdPatient = patientService.createPatient(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdPatient);

    }

    @GetMapping("/{id}")
    @Operation(summary = "Get patient by ID", description = "Returns one patient by ID")
    public ResponseEntity<PatientResponse> getPatinetById(@PathVariable Long id){
        return ResponseEntity.ok(patientService.getPatientById(id));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update patient", description = "Updates an existing patient by ID")
    public ResponseEntity<PatientResponse> updatePatient(@PathVariable Long id, @Valid @RequestBody PatientRequest request){
        return ResponseEntity.ok(patientService.updatePatient(id, request));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete patient", description = "Deletes a patient by ID")
    public ResponseEntity<Void> deletePatient(@PathVariable Long id){
        patientService.deletePatient(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/by-first-name")
    public ResponseEntity<List<PatientResponse>> getPatientsByFirstName(@RequestParam String firstName){
        return ResponseEntity.ok(patientService.getPatientsByFirstName(firstName));
    }

    @GetMapping("/ordered-by-last-name")
    public ResponseEntity<List<PatientResponse>> getPatientsByMinimumAgeOrderedByLastName(@RequestParam int age){
        return ResponseEntity.ok(patientService.getPatientsByMinimumAgeOrderedByLastName(age));
    }
}
