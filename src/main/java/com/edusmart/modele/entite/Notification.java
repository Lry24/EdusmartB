package com.edusmart.modele.entite;

import com.edusmart.modele.enumeration.TypeNotification;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Notification {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "utilisateur_id")
    private Utilisateur utilisateur;

    private String titre;
    private String message;

    @Enumerated(EnumType.STRING)
    private TypeNotification type;

    private LocalDateTime dateCreation;
    private boolean lue;

    @PrePersist
    protected void onCreate() {
        dateCreation = LocalDateTime.now();
    }
}
