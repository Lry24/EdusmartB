package com.edusmart.repository;

import com.edusmart.modele.entite.Cours;
import com.edusmart.modele.entite.Matiere;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface CoursRepository extends JpaRepository<Cours, Long> {
    List<Cours> findByMatiere(Matiere matiere);
}
