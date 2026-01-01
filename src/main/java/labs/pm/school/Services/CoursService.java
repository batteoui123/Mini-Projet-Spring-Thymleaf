package labs.pm.school.Services;



import labs.pm.school.entities.Cours;

import java.util.List;

public interface CoursService {
    List<Cours> getAllCours();

    Cours getCoursById(Long id);

    Cours saveCours(Cours cours);

    void deleteCours(Long id);

    Cours getCoursByCode(String code);
    List<Cours> getCoursByFiliere(Long filiereId);
}