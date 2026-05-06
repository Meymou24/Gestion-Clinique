package com.example.Gestion.du.clinique.services;
import com.example.Gestion.du.clinique.entity.patient;
import com.example.Gestion.du.clinique.repository.PatientRepository; 
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PatientService {
    private final PatientRepository patientRepository ;
    public PatientService(PatientRepository patientRepository) {
    this.patientRepository = patientRepository;
} 
  public patient savePatient(patient patient){
    return patientRepository.save(patient);
  } 
  public List<patient> getAllPatients(){
    return patientRepository.findAll();
  } 
  public patient getPatientById(Long id){
    return patientRepository.findById(id).orElse(null);
  } 
  public patient updatePatient(Long id, patient newPatient) {
    return patientRepository.findById(id)
            .map(patient -> {
                patient.setNom(newPatient.getNom());
                patient.setDateNaissance(newPatient.getDateNaissance());
                return patientRepository.save(patient);
            })
            .orElse(null);
} 
public void deletePatient(Long id){
     patientRepository.deleteById(id);
} 

}
