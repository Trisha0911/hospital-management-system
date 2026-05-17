package hospital_management_system.repository;

import hospital_management_system.model.Patient;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PatientRepository
        extends JpaRepository<Patient, Long> {

    List<Patient> findByNameContainingIgnoreCase(
            String name);
}