package hospital_management_system.controller;

import hospital_management_system.repository.PatientRepository;
import hospital_management_system.repository.DoctorRepository;
import hospital_management_system.repository.AppointmentRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private DoctorRepository doctorRepository;

    @Autowired
    private AppointmentRepository appointmentRepository;

    @GetMapping("/dashboard")
    public String dashboard(Model model) {

        long patientCount =
                patientRepository.count();

        long doctorCount =
                doctorRepository.count();

        long appointmentCount =
                appointmentRepository.count();

        model.addAttribute("patientCount",
                patientCount);

        model.addAttribute("doctorCount",
                doctorCount);

        model.addAttribute("appointmentCount",
                appointmentCount);

        return "dashboard";
    }
}