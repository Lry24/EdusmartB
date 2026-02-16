package com.edusmart.service;

import com.edusmart.modele.dto.NoteDTO;
import java.util.List;

public interface ServiceNote {
    List<NoteDTO> obtenirNotesParEtudiant(String uidFirebase);
}
