package labs.pm.school.Services.imp;





import labs.pm.school.Services.DossierAdminService;
import labs.pm.school.entities.DossierAdministratif;
import labs.pm.school.entities.Eleve;
import labs.pm.school.repositories.DossierAdministratifRepository;
import labs.pm.school.repositories.EleveRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@Transactional
public class DossierAdminServiceImp implements DossierAdminService {

    private final DossierAdministratifRepository dossierRepository;
    private final EleveRepository eleveRepository;

    public DossierAdminServiceImp(DossierAdministratifRepository dossierRepository, EleveRepository eleveRepository) {
        this.dossierRepository = dossierRepository;
        this.eleveRepository = eleveRepository;
    }

    @Override
    public List<DossierAdministratif> getAllDossiers() {
        return dossierRepository.findAll();
    }

    @Override
    public DossierAdministratif getDossierById(Long id) {
        return dossierRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Dossier introuvable, id=" + id));
    }

    @Override
    public DossierAdministratif getDossierByNemeroInsc(String numeroInsc) {
        return dossierRepository.findByNumeroInscription(numeroInsc).orElseThrow(() -> new IllegalArgumentException("Dossier introuvable"));
    }

    @Override
    public DossierAdministratif saveDossier(DossierAdministratif dossier) {
        return dossierRepository.save(dossier);
    }

    @Override
    public void deleteDossier(Long id) {
        dossierRepository.deleteById(id);
    }

}
