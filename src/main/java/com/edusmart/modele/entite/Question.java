package com.edusmart.modele.entite;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Question {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "quiz_id")
    private Quiz quiz;

    private String intitule;

    @Column(columnDefinition = "TEXT")
    private String optionsJson;

    private String reponseCorrecte;
    private Integer points;
}
