package com.example.mec_case_api.repository;

import com.example.mec_case_api.model.Patient;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.EmbeddedDatabaseConnection;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
@AutoConfigureTestDatabase(connection = EmbeddedDatabaseConnection.H2)
public class PatientRepositoryTests {

    @Autowired
    private PatientRepository patientRepository;

    @Test
    public void PatientRepository_Save_ReturnsSavedPatient(){
        Patient patient = new Patient("Lilit", "Martirosyan", 21);

        Patient savedPatient = patientRepository.save(patient);

        assertNotNull(savedPatient);
        assertNotNull(savedPatient.getId());
        assertEquals("Lilit", savedPatient.getFirstName());
        assertEquals("Martirosyan", savedPatient.getLastName());
        assertEquals(21, savedPatient.getAge());

    }


    @Test
    public void PatientRepository_FindById_ReturnsPatient(){
        Patient patient = new Patient("Anna", "Sargsyan", 25);
        Patient savedPatient = patientRepository.save(patient);

        Optional<Patient> foundPatient = patientRepository.findById(savedPatient.getId());
        assertTrue(foundPatient.isPresent());
        assertEquals("Anna", foundPatient.get().getFirstName());
        assertEquals("Sargsyan", foundPatient.get().getLastName());
        assertEquals(25, foundPatient.get().getAge());
    }

    @Test
    public void PatientRepository_Update_ReturnsUpdatedPatient(){
        Patient patient = new Patient("Maria", "Avagyan", 25);
        Patient savedPatient = patientRepository.save(patient);

        savedPatient.setLastName("Petrosyan");
        savedPatient.setAge(26);

        Patient updatedPatient = patientRepository.save(savedPatient);

        assertEquals("Petrosyan", updatedPatient.getLastName());
        assertEquals(26, updatedPatient.getAge());
    }


    @Test
    public void PatientRepository_Delete_RemovesPatient(){
        Patient patient = new Patient("Maria", "Avagyan", 26);
        Patient savedPatient = patientRepository.save(patient);

        patientRepository.delete(savedPatient);

        Optional<Patient> deletedPatient = patientRepository.findById(savedPatient.getId());

        assertFalse(deletedPatient.isPresent());
    }


    @Test
    public void PatientRepository_FindByFirstName_ReturnsPatientsWithGivenLastName(){
        Patient patient1 = new Patient("Aram", "Sargsyan", 25);
        Patient patient2 = new Patient("Aram", "Sargsyan", 30);
        Patient patient3 = new Patient("Lilit", "Martirosyan", 21);

        patientRepository.save(patient1);
        patientRepository.save(patient2);
        patientRepository.save(patient3);

        List<Patient> patients = patientRepository.findByFirstName("Aram");

        assertEquals(2, patients.size());
        assertTrue(patients.stream().allMatch(patient -> patient.getFirstName().equals("Aram")));
    }


    @Test
    public void PatientRepository_FindPatientsByMinimumAgeOrderedByLastName_ReturnsMinAgePatientsOrderedByLastName(){
        Patient patient1 = new Patient("Anna", "Sargsyan", 25);
        Patient patient2 = new Patient("Lilit", "Martirosyan", 21);
        Patient patient3 = new Patient("Aram", "Hakobyan", 30);
        Patient patient4 = new Patient("Meri", "Petrosyan", 18);

        patientRepository.save(patient1);
        patientRepository.save(patient2);
        patientRepository.save(patient3);
        patientRepository.save(patient4);

        List<Patient> patients = patientRepository.findPatientsByMinimumAgeOrderedByLastName(20);

        assertEquals(3, patients.size());

        assertEquals("Hakobyan", patients.get(0).getLastName());
        assertEquals("Martirosyan", patients.get(1).getLastName());
        assertEquals("Sargsyan", patients.get(2).getLastName());

        assertTrue(patients.stream().allMatch(patient -> patient.getAge() >= 20));
    }
}
