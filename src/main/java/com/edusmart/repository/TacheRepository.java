package com.edusmart.repository;

import com.edusmart.modele.entite.Tache;
import com.edusmart.modele.entite.Utilisateur;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface TacheRepository extends JpaRepository<Tache, Long> {
    List<Tache> findByEtudiant(Utilisateur etudiant);

    List<Tache> findByEtudiantAndTerminee(Utilisateur etudiant, boolean terminee);
}
