package com.edusmart.controleur;

import com.edusmart.modele.dto.ProfilUtilisateurDTO;
import com.edusmart.service.ServiceUtilisateur;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/profil")
@RequiredArgsConstructor
public class ControleurUtilisateur {

    private final ServiceUtilisateur serviceUtilisateur;

    @GetMapping
    public ResponseEntity<ProfilUtilisateurDTO> obtenirProfil() {
        String uid = (String) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        return ResponseEntity.ok(serviceUtilisateur.obtenirProfil(uid));
    }

    @PutMapping
    public ResponseEntity<ProfilUtilisateurDTO> modifierProfil(@RequestBody ProfilUtilisateurDTO dto) {
        String uid = (String) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        dto.setUidFirebase(uid);
        return ResponseEntity.ok(serviceUtilisateur.modifierProfil(dto));
    }

    @DeleteMapping
    public ResponseEntity<Void> supprimerCompte() {
        String uid = (String) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        serviceUtilisateur.supprimerCompte(uid);
        return ResponseEntity.noContent().build();
    }
}
