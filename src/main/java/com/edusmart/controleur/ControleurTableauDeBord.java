package com.edusmart.controleur;

import com.edusmart.modele.dto.ReponseTableauDeBordDTO;
import com.edusmart.service.ServiceTableauDeBord;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping("/api/dashboard")
@RequiredArgsConstructor
public class ControleurTableauDeBord {

    private final ServiceTableauDeBord serviceTableauDeBord;

    @GetMapping
    public ResponseEntity<ReponseTableauDeBordDTO> obtenirDonnees() {
        String uid = getUid();
        return ResponseEntity.ok(serviceTableauDeBord.obtenirDonneesCompletes(uid));
    }

    @GetMapping("/planning")
    public ResponseEntity<List<?>> obtenirPlanning() {
        return ResponseEntity.ok(serviceTableauDeBord.obtenirPlanningDuJour(getUid()));
    }

    @GetMapping("/taches")
    public ResponseEntity<List<?>> obtenirTaches() {
        return ResponseEntity.ok(serviceTableauDeBord.obtenirTachesEnCours(getUid()));
    }

    private String getUid() {
        return (String) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
    }
}
