package com.edusmart.controleur;

import com.edusmart.modele.entite.Tache;
import com.edusmart.service.ServiceTache;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/taches")
@RequiredArgsConstructor
public class ControleurTache {

    private final ServiceTache serviceTache;

    @GetMapping
    public ResponseEntity<List<Tache>> obtenirTaches() {
        String uid = (String) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        return ResponseEntity.ok(serviceTache.obtenirTachesParEtudiant(uid));
    }

    @PatchMapping("/{id}/terminer")
    public ResponseEntity<Void> marquerTerminee(@PathVariable Long id) {
        serviceTache.marquerTacheCommeTerminee(id);
        return ResponseEntity.noContent().build();
    }
}
