package com.edusmart.repository;

import com.edusmart.modele.entite.TentativeQuiz;
import com.edusmart.modele.entite.Utilisateur;
import com.edusmart.modele.entite.Quiz;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface TentativeQuizRepository extends JpaRepository<TentativeQuiz, Long> {
    List<TentativeQuiz> findByEtudiant(Utilisateur etudiant);

    List<TentativeQuiz> findByQuiz(Quiz quiz);
}
