package com.edusmart.service.implementation;

import com.edusmart.modele.entite.Tache;
import com.edusmart.modele.entite.Utilisateur;
import com.edusmart.repository.TacheRepository;
import com.edusmart.repository.UtilisateurRepository;
import com.edusmart.service.ServiceTache;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ServiceTacheImp implements ServiceTache {

    private final TacheRepository tacheRepository;
    private final UtilisateurRepository utilisateurRepository;

    @Override
    public List<Tache> obtenirTachesParEtudiant(String uidFirebase) {
        Utilisateur etudiant = utilisateurRepository.findByUidFirebase(uidFirebase)
                .orElseThrow(() -> new RuntimeException("Étudiant non trouvé"));
        return tacheRepository.findByEtudiant(etudiant);
    }

    @Override
    public void marquerTacheCommeTerminee(Long tacheId) {
        Tache tache = tacheRepository.findById(tacheId)
                .orElseThrow(() -> new RuntimeException("Tâche non trouvée"));
        tache.setTerminee(true);
        tacheRepository.save(tache);
    }
}
