package com.edusmart.service;

import com.edusmart.modele.dto.ReponseTableauDeBordDTO;
import java.util.List;

public interface ServiceTableauDeBord {
    List<?> obtenirPlanningDuJour(String uidFirebase);

    List<?> obtenirTachesEnCours(String uidFirebase);

    List<?> obtenirQuizProchains(String uidFirebase);

    List<ReponseTableauDeBordDTO.ProgressionMatiereDTO> calculerProgressionParMatiere(String uidFirebase);

    ReponseTableauDeBordDTO obtenirDonneesCompletes(String uidFirebase);
}
