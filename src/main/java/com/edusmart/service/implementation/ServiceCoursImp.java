package com.edusmart.service.implementation;

import com.edusmart.modele.dto.CoursDTO;
import com.edusmart.modele.entite.Cours;
import com.edusmart.modele.entite.Matiere;
import com.edusmart.repository.CoursRepository;
import com.edusmart.repository.MatiereRepository;
import com.edusmart.service.ServiceCours;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ServiceCoursImp implements ServiceCours {

    private final CoursRepository coursRepository;
    private final MatiereRepository matiereRepository;

    @Override
    public List<CoursDTO> obtenirCoursParMatiere(Long matiereId) {
        Matiere matiere = matiereRepository.findById(matiereId)
                .orElseThrow(() -> new RuntimeException("Matière non trouvée"));
        return coursRepository.findByMatiere(matiere).stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public CoursDTO ajouterCours(CoursDTO coursDTO) {
        Matiere matiere = matiereRepository.findById(coursDTO.getMatiereId())
                .orElseThrow(() -> new RuntimeException("Matière non trouvée"));

        Cours cours = Cours.builder()
                .titre(coursDTO.getTitre())
                .description(coursDTO.getDescription())
                .matiere(matiere)
                .urlPdf(coursDTO.getUrlPdf())
                .urlVideo(coursDTO.getUrlVideo())
                .telechargeable(coursDTO.isTelechargeable())
                .build();

        return mapToDTO(coursRepository.save(cours));
    }

    @Override
    public CoursDTO detailCours(Long coursId) {
        return coursRepository.findById(coursId)
                .map(this::mapToDTO)
                .orElseThrow(() -> new RuntimeException("Cours non trouvé"));
    }

    @Override
    public byte[] telechargerCours(Long coursId) {
        Cours cours = coursRepository.findById(coursId)
                .orElseThrow(() -> new RuntimeException("Cours non trouvé"));

        if (!cours.isTelechargeable()) {
            throw new RuntimeException("Ce cours n'est pas autorisé au téléchargement");
        }

        // Simulation d'un fichier PDF
        String content = "%PDF-1.4\n1 0 obj\n<< /Title (" + cours.getTitre()
                + ") /Author (EduSmart) >>\nendobj\ntrailer\n<< /Root 1 0 R >>\n%%EOF";
        return content.getBytes();
    }

    private CoursDTO mapToDTO(Cours c) {
        return CoursDTO.builder()
                .id(c.getId())
                .titre(c.getTitre())
                .description(c.getDescription())
                .matiereId(c.getMatiere().getId())
                .nomMatiere(c.getMatiere().getNom())
                .urlPdf(c.getUrlPdf())
                .urlVideo(c.getUrlVideo())
                .telechargeable(c.isTelechargeable())
                .dateCreation(c.getDateCreation())
                .build();
    }
}
