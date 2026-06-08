package com.healthprediction.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import com.healthprediction.entity.Patient;
import com.healthprediction.service.PatientService;
import com.healthprediction.service.AIService;

@Controller
public class PatientController {
	@Autowired
	private AIService aiService;

    @Autowired
    private PatientService patientService;

 

    @GetMapping("/patients")
    public String viewPatients(Model model) {
        model.addAttribute("patients",
                patientService.getAllPatients());

        return "view-patients";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {

        model.addAttribute("patient",
                new Patient());

        return "add-patient";
    }

  
    @GetMapping("/edit/{id}")
    public String showEditForm(
            @PathVariable Integer id,
            Model model) {

        Patient patient =
                patientService.getPatientById(id);

        model.addAttribute("patient", patient);

        return "update-patient";
    }
    @GetMapping("/delete/{id}")
    public String deletePatient(
            @PathVariable Integer id) {

        patientService.deletePatient(id);

        return "redirect:/patients";
    }
    @PostMapping("/update")
    public String updatePatient(
            @ModelAttribute Patient patient) {

        String remarks =
                aiService.predictRisk(
                        patient.getGlucose(),
                        patient.getHaemoglobin(),
                        patient.getCholesterol());

        patient.setRemarks(remarks);

        patientService.updatePatient(patient);

        return "redirect:/patients";
    }
    @PostMapping("/save")
    public String savePatient(
            @ModelAttribute Patient patient) {

        String remarks =
                aiService.predictRisk(
                        patient.getGlucose(),
                        patient.getHaemoglobin(),
                        patient.getCholesterol());

        patient.setRemarks(remarks);

        patientService.savePatient(patient);

        return "redirect:/patients";
    }
}