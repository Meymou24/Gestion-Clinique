package com.example.Gestion.du.clinique.services;

import com.example.Gestion.du.clinique.entity.medecin;
import com.example.Gestion.du.clinique.repository.MedecinRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MedecinService {

    private final MedecinRepository medecinRepository;

    public MedecinService(MedecinRepository medecinRepository) {
        this.medecinRepository = medecinRepository;
    }

    public medecin saveMedecin(medecin medecin) {
        return medecinRepository.save(medecin);
    }

    public List<medecin> getAllMedecins() {
        return medecinRepository.findAll();
    }

    public medecin getMedecinById(Long id) {
        return medecinRepository.findById(id).orElse(null);
    }
    public medecin updateMedecin(Long id, medecin newMedecin) {
        return medecinRepository.findById(id)
                .map(medecin -> {
                    medecin.setNom(newMedecin.getNom());
                    medecin.setSpécialité(newMedecin.getSpécialité());
                    return medecinRepository.save(medecin);
                })
                .orElse(null); }

    public void deleteMedecin(Long id) {
        medecinRepository.deleteById(id);
    }
}

