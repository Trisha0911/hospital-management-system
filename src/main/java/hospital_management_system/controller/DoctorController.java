package hospital_management_system.controller;

import hospital_management_system.model.Doctor;
import hospital_management_system.service.DoctorService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class DoctorController {

    @Autowired
    private DoctorService doctorService;

    @GetMapping("/doctors")
    public String doctorsPage(Model model) {

        model.addAttribute("doctors",
                doctorService.getAllDoctors());

        model.addAttribute("doctor",
                new Doctor());

        return "doctors";
    }

    @PostMapping("/saveDoctor")
    public String saveDoctor(
            @ModelAttribute Doctor doctor) {

        doctorService.saveDoctor(doctor);

        return "redirect:/doctors";
    }

    @GetMapping("/deleteDoctor/{id}")
    public String deleteDoctor(
            @PathVariable Long id) {

        doctorService.deleteDoctor(id);

        return "redirect:/doctors";
    }

    @GetMapping("/editDoctor/{id}")
    public String editDoctor(
            @PathVariable Long id,
            Model model) {

        Doctor doctor =
                doctorService.getDoctorById(id);

        model.addAttribute("doctor", doctor);

        model.addAttribute("doctors",
                doctorService.getAllDoctors());

        return "doctors";
    }
}