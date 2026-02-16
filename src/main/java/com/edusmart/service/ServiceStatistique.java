package com.edusmart.service;

import com.edusmart.modele.dto.StatistiqueDTO;
import java.util.Map;

public interface ServiceStatistique {
    Map<String, Double> obtenirMoyenneParMatiere(String uidFirebase);

    Map<String, Double> comparaisonHebdomadaire(String uidFirebase);

    Map<String, Double> comparaisonMensuelle(String uidFirebase);

    StatistiqueDTO genererDonneesGraphique(String uidFirebase);
}
