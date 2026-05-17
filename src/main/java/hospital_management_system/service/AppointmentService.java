package hospital_management_system.service;

import hospital_management_system.model.Appointment;
import hospital_management_system.repository.AppointmentRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AppointmentService {

    @Autowired
    private AppointmentRepository appointmentRepository;

    public List<Appointment> getAllAppointments() {

        return appointmentRepository.findAll();
    }

    public void saveAppointment(Appointment appointment) {

        appointmentRepository.save(appointment);
    }

    public void deleteAppointment(Long id) {

        appointmentRepository.deleteById(id);
    }
}