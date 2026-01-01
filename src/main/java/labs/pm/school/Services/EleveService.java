package labs.pm.school.Services;



import labs.pm.school.entities.Eleve;

import java.util.List;

public interface EleveService {

    List<Eleve> getAllEleves();
    List<Eleve> getElevesByFiliere(Long filiereId);
    Eleve getEleveById(Long id);
    Eleve saveEleve(Eleve eleve);
    Eleve updateEleve(Eleve eleve);
    void deleteEleve(Long id);


    void affecterCours(Long eleveId,Long coursId);
    void retirerCours(Long eleveId, Long coursId);

    void affecterFiliere(Long eleveId, Long filiereId);
}
