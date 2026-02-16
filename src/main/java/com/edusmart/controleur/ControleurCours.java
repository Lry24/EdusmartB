package com.edusmart.controleur;

import com.edusmart.modele.dto.CoursDTO;
import com.edusmart.service.ServiceCours;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/cours")
@RequiredArgsConstructor
public class ControleurCours {

    private final ServiceCours serviceCours;

    @GetMapping("/matiere/{matiereId}")
    public ResponseEntity<List<CoursDTO>> obtenirParMatiere(@PathVariable Long matiereId) {
        return ResponseEntity.ok(serviceCours.obtenirCoursParMatiere(matiereId));
    }

    @PostMapping
    public ResponseEntity<CoursDTO> ajouterCours(@RequestBody CoursDTO dto) {
        return ResponseEntity.ok(serviceCours.ajouterCours(dto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<CoursDTO> detail(@PathVariable Long id) {
        return ResponseEntity.ok(serviceCours.detailCours(id));
    }

    @GetMapping("/{id}/telecharger")
    public ResponseEntity<byte[]> telecharger(@PathVariable Long id) {
        return ResponseEntity.ok(serviceCours.telechargerCours(id));
    }
}
