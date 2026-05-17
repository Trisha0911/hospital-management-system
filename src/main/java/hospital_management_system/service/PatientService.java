package hospital_management_system.service;

import hospital_management_system.model.Patient;
import hospital_management_system.repository.PatientRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PatientService {

    @Autowired
    private PatientRepository patientRepository;

    // Save Patient
    public void savePatient(Patient patient) {

        patientRepository.save(patient);
    }

    // Get All Patients
    public List<Patient> getAllPatients() {

        return patientRepository.findAll();
    }

    public List<Patient> searchPatients(String keyword) {

        return patientRepository
                .findByNameContainingIgnoreCase(keyword);
    }

    // Delete Patient
    public void deletePatient(Long id) {

        patientRepository.deleteById(id);
    }

    // Get Patient By ID
    public Patient getPatientById(Long id) {

        return patientRepository.findById(id)
                .orElse(null);
    }
}