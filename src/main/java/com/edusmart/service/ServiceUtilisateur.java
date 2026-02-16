package com.edusmart.service;

import com.edusmart.modele.dto.ProfilUtilisateurDTO;

public interface ServiceUtilisateur {
    ProfilUtilisateurDTO obtenirProfil(String uidFirebase);

    ProfilUtilisateurDTO modifierProfil(ProfilUtilisateurDTO profilDTO);

    void supprimerCompte(String uidFirebase);
}
