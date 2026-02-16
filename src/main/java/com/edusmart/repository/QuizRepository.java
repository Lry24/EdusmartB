package com.edusmart.repository;

import com.edusmart.modele.entite.Quiz;
import com.edusmart.modele.entite.Cours;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface QuizRepository extends JpaRepository<Quiz, Long> {
    List<Quiz> findByCours(Cours cours);
}
