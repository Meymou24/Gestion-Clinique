package com.example.Gestion.du.clinique.controller;
import java.util.List;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Gestion.du.clinique.entity.patient;
import com.example.Gestion.du.clinique.services.PatientService;
@RestController
@RequestMapping("/patients")
public class PatientController {
    private final PatientService patientService;

    public PatientController(PatientService patientService) {
        this.patientService = patientService;
    }
    @PostMapping
    public patient ajouterPatient(@RequestBody patient patient) {
        return patientService.savePatient(patient);
    }
    @GetMapping
    public List<patient> getAllPatients() {
        return patientService.getAllPatients();
    }
    @GetMapping("/{id}")
    public patient getPatientById(@PathVariable Long id) {
        return patientService.getPatientById(id);
    }
    @PutMapping("/{id}")
    public patient modifierPatient(@PathVariable Long id, @RequestBody patient patient) {
        return patientService.updatePatient(id, patient);
    }
    @DeleteMapping("/{id}")
    public void supprimerPatient(@PathVariable Long id) {
        patientService.deletePatient(id);
    }
}

