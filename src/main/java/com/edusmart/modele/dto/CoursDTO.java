package com.edusmart.modele.dto;

import lombok.*;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CoursDTO {
    private Long id;
    private String titre;
    private String description;
    private Long matiereId;
    private String nomMatiere;
    private String urlPdf;
    private String urlVideo;
    private boolean telechargeable;
    private LocalDateTime dateCreation;
}
