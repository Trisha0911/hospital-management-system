package hospital_management_system.service;

import hospital_management_system.model.Doctor;
import hospital_management_system.repository.DoctorRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DoctorService {

    @Autowired
    private DoctorRepository doctorRepository;

    public void saveDoctor(Doctor doctor) {

        doctorRepository.save(doctor);
    }

    public List<Doctor> getAllDoctors() {

        return doctorRepository.findAll();
    }

    public void deleteDoctor(Long id) {

        doctorRepository.deleteById(id);
    }

    public Doctor getDoctorById(Long id) {

        return doctorRepository.findById(id)
                .orElse(null);
    }
}