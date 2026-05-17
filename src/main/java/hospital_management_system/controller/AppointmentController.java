package hospital_management_system.controller;

import hospital_management_system.model.Appointment;
import hospital_management_system.service.AppointmentService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class AppointmentController {

    @Autowired
    private AppointmentService appointmentService;

    @GetMapping("/appointments")
    public String appointmentsPage(Model model) {

        model.addAttribute(
                "appointments",
                appointmentService.getAllAppointments());

        model.addAttribute(
                "appointment",
                new Appointment());

        return "appointments";
    }

    @PostMapping("/saveAppointment")
    public String saveAppointment(
            @ModelAttribute Appointment appointment) {

        appointmentService.saveAppointment(appointment);

        return "redirect:/appointments";
    }

    @GetMapping("/deleteAppointment/{id}")
    public String deleteAppointment(
            @PathVariable Long id) {

        appointmentService.deleteAppointment(id);

        return "redirect:/appointments";
    }
}