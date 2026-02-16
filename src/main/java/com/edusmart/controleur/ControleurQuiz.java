package com.edusmart.controleur;

import com.edusmart.modele.dto.SoumissionQuizDTO;
import com.edusmart.modele.dto.ResultatQuizDTO;
import com.edusmart.service.ServiceQuiz;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/quiz")
@RequiredArgsConstructor
public class ControleurQuiz {

    private final ServiceQuiz serviceQuiz;

    @PostMapping("/soumettre")
    public ResponseEntity<ResultatQuizDTO> soumettre(@RequestBody SoumissionQuizDTO dto) {
        String uid = (String) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        return ResponseEntity.ok(serviceQuiz.soumettreQuiz(uid, dto));
    }

    @GetMapping("/cours/{coursId}")
    public ResponseEntity<List<?>> obtenirParCours(@PathVariable Long coursId) {
        return ResponseEntity.ok(serviceQuiz.obtenirQuizParCours(coursId));
    }
}
