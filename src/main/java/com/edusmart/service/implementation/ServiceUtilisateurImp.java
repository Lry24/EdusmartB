package com.edusmart.service.implementation;

import com.edusmart.modele.dto.ProfilUtilisateurDTO;
import com.edusmart.modele.entite.Utilisateur;
import com.edusmart.repository.UtilisateurRepository;
import com.edusmart.service.ServiceUtilisateur;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ServiceUtilisateurImp implements ServiceUtilisateur {

    private final UtilisateurRepository utilisateurRepository;

    @Override
    public ProfilUtilisateurDTO obtenirProfil(String uidFirebase) {
        Utilisateur utilisateur = utilisateurRepository.findByUidFirebase(uidFirebase)
                .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));

        return mapToDTO(utilisateur);
    }

    @Override
    public ProfilUtilisateurDTO modifierProfil(ProfilUtilisateurDTO profilDTO) {
        Utilisateur utilisateur = utilisateurRepository.findByUidFirebase(profilDTO.getUidFirebase())
                .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));

        utilisateur.setPrenom(profilDTO.getPrenom());
        utilisateur.setNom(profilDTO.getNom());
        utilisateur.setEmail(profilDTO.getEmail());
        utilisateur.setPhotoProfil(profilDTO.getPhotoProfil());

        Utilisateur updated = utilisateurRepository.save(utilisateur);
        return mapToDTO(updated);
    }

    @Override
    public void supprimerCompte(String uidFirebase) {
        Utilisateur utilisateur = utilisateurRepository.findByUidFirebase(uidFirebase)
                .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));
        utilisateurRepository.delete(utilisateur);
    }

    private ProfilUtilisateurDTO mapToDTO(Utilisateur u) {
        return ProfilUtilisateurDTO.builder()
                .id(u.getId())
                .uidFirebase(u.getUidFirebase())
                .prenom(u.getPrenom())
                .nom(u.getNom())
                .email(u.getEmail())
                .role(u.getRole())
                .photoProfil(u.getPhotoProfil())
                .dateCreation(u.getDateCreation())
                .build();
    }
}
