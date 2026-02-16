package com.edusmart.controleur;

import com.edusmart.modele.dto.NoteDTO;
import com.edusmart.service.ServiceNote;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/notes")
@RequiredArgsConstructor
public class ControleurNote {

    private final ServiceNote serviceNote;

    @GetMapping
    public ResponseEntity<List<NoteDTO>> obtenirNotes() {
        String uid = (String) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        return ResponseEntity.ok(serviceNote.obtenirNotesParEtudiant(uid));
    }
}
