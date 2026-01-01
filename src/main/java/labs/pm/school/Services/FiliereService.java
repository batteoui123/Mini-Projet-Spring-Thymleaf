package labs.pm.school.Services;



import labs.pm.school.entities.Cours;
import labs.pm.school.entities.Filiere;

import java.util.List;

public interface FiliereService {
    List<Filiere> getAllFilieres();
    List<Cours> getAllCoursByFiliere(Long filiereId);
    Filiere getFiliereById(Long id);
    Filiere getFiliereByCode(String code);
    Filiere saveFiliere(Filiere filiere);
    Filiere updateFiliere(Filiere filiere);
    void deleteFiliere(Long id);


}
