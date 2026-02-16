package com.edusmart.modele.dto;

import com.edusmart.modele.enumeration.RoleUtilisateur;
import lombok.*;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProfilUtilisateurDTO {
    private Long id;
    private String uidFirebase;
    private String prenom;
    private String nom;
    private String email;
    private RoleUtilisateur role;
    private String photoProfil;
    private LocalDateTime dateCreation;
}
