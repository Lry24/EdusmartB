package com.edusmart.modele.entite;

import com.edusmart.modele.enumeration.RoleUtilisateur;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Utilisateur {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String uidFirebase;

    private String prenom;
    private String nom;

    @Column(unique = true, nullable = false)
    private String email;

    @Enumerated(EnumType.STRING)
    private RoleUtilisateur role;

    private String photoProfil;

    private LocalDateTime dateCreation;

    @OneToMany(mappedBy = "expediteur")
    private List<Message> messagesEnvoyes;

    @OneToMany(mappedBy = "etudiant")
    private List<Note> notes;

    @OneToMany(mappedBy = "etudiant")
    private List<TentativeQuiz> tentativesQuiz;

    @PrePersist
    protected void onCreate() {
        dateCreation = LocalDateTime.now();
    }
}
