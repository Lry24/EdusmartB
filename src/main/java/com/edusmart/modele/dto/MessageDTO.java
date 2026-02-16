package com.edusmart.modele.dto;

import lombok.*;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MessageDTO {
    private Long id;
    private Long expediteurId;
    private String nomExpediteur;
    private Long destinataireId;
    private String nomDestinataire;
    private String contenu;
    private String urlFichier;
    private LocalDateTime dateEnvoi;
    private boolean lu;
}
