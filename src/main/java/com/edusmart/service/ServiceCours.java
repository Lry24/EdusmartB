package com.edusmart.service;

import com.edusmart.modele.dto.CoursDTO;
import java.util.List;

public interface ServiceCours {
    List<CoursDTO> obtenirCoursParMatiere(Long matiereId);

    CoursDTO ajouterCours(CoursDTO coursDTO);

    CoursDTO detailCours(Long coursId);

    byte[] telechargerCours(Long coursId);
}
