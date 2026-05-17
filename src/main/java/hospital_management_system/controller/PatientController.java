package hospital_management_system.controller;

import hospital_management_system.model.Patient;
import hospital_management_system.service.PatientService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class PatientController {

    @Autowired
    private PatientService patientService;

    // Show Patients Page + Search
    @GetMapping("/patients")
    public String patientPage(

            @RequestParam(required = false)
            String keyword,

            Model model) {

        if (keyword != null
                && !keyword.isEmpty()) {

            model.addAttribute("patients",
                    patientService.searchPatients(keyword));

        } else {

            model.addAttribute("patients",
                    patientService.getAllPatients());
        }

        model.addAttribute("patient",
                new Patient());

        return "patients";
    }

    // Save Patient
    @PostMapping("/savePatient")
    public String savePatient(
            @ModelAttribute Patient patient) {

        patientService.savePatient(patient);

        return "redirect:/patients";
    }

    // Delete Patient
    @GetMapping("/deletePatient/{id}")
    public String deletePatient(
            @PathVariable Long id) {

        patientService.deletePatient(id);

        return "redirect:/patients";
    }

    // Edit Patient
    @GetMapping("/editPatient/{id}")
    public String editPatient(
            @PathVariable Long id,
            Model model) {

        Patient patient =
                patientService.getPatientById(id);

        model.addAttribute("patient", patient);

        model.addAttribute("patients",
                patientService.getAllPatients());

        return "patients";
    }
}