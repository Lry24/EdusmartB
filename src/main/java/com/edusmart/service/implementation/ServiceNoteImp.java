package com.edusmart.service.implementation;

import com.edusmart.modele.dto.NoteDTO;
import com.edusmart.modele.entite.Note;
import com.edusmart.modele.entite.Utilisateur;
import com.edusmart.repository.NoteRepository;
import com.edusmart.repository.UtilisateurRepository;
import com.edusmart.service.ServiceNote;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ServiceNoteImp implements ServiceNote {

    private final NoteRepository noteRepository;
    private final UtilisateurRepository utilisateurRepository;

    @Override
    public List<NoteDTO> obtenirNotesParEtudiant(String uidFirebase) {
        Utilisateur etudiant = utilisateurRepository.findByUidFirebase(uidFirebase)
                .orElseThrow(() -> new RuntimeException("Étudiant non trouvé"));

        return noteRepository.findByEtudiant(etudiant).stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    private NoteDTO mapToDTO(Note n) {
        return NoteDTO.builder()
                .id(n.getId())
                .etudiantId(n.getEtudiant().getId())
                .matiereId(n.getMatiere().getId())
                .nomMatiere(n.getMatiere().getNom())
                .valeur(n.getValeur())
                .type(n.getType())
                .dateEvaluation(n.getDateEvaluation())
                .build();
    }
}
