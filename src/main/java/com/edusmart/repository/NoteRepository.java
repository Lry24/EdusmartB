package com.edusmart.repository;

import com.edusmart.modele.entite.Note;
import com.edusmart.modele.entite.Utilisateur;
import com.edusmart.modele.entite.Matiere;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface NoteRepository extends JpaRepository<Note, Long> {
    List<Note> findByEtudiant(Utilisateur etudiant);

    List<Note> findByEtudiantAndMatiere(Utilisateur etudiant, Matiere matiere);

    List<Note> findByEtudiantAndDateEvaluationBetween(Utilisateur etudiant, java.time.LocalDateTime debut,
            java.time.LocalDateTime fin);
}
