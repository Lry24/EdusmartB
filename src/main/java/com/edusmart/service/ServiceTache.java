package com.edusmart.service;

import com.edusmart.modele.entite.Tache;
import java.util.List;

public interface ServiceTache {
    List<Tache> obtenirTachesParEtudiant(String uidFirebase);

    void marquerTacheCommeTerminee(Long tacheId);
}
