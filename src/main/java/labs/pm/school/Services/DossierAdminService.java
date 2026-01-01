package labs.pm.school.Services;



import labs.pm.school.entities.DossierAdministratif;

import java.util.List;

public interface DossierAdminService {
    List<DossierAdministratif> getAllDossiers();

    DossierAdministratif getDossierById(Long id);
    DossierAdministratif getDossierByNemeroInsc(String numeroInsc);
    DossierAdministratif saveDossier(DossierAdministratif dossier);
    void deleteDossier(Long id);

}
