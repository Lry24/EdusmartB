package com.edusmart.controleur;

import com.edusmart.modele.dto.StatistiqueDTO;
import com.edusmart.service.ServiceStatistique;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/statistiques")
@RequiredArgsConstructor
public class ControleurStatistique {

    private final ServiceStatistique serviceStatistique;

    @GetMapping
    public ResponseEntity<StatistiqueDTO> obtenirStats() {
        String uid = getUid();
        return ResponseEntity.ok(serviceStatistique.genererDonneesGraphique(uid));
    }

    @GetMapping("/moyennes")
    public ResponseEntity<Map<String, Double>> obtenirMoyennes() {
        return ResponseEntity.ok(serviceStatistique.obtenirMoyenneParMatiere(getUid()));
    }

    private String getUid() {
        return (String) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
    }
}
