package labs.pm.school.Services.imp;



import labs.pm.school.Services.EleveService;
import labs.pm.school.entities.Cours;
import labs.pm.school.entities.Eleve;
import labs.pm.school.entities.Filiere;
import labs.pm.school.repositories.CoursRepositoty;
import labs.pm.school.repositories.EleveRepository;
import labs.pm.school.repositories.FiliereRepository;
import labs.pm.school.repositories.DossierAdministratifRepository;
import labs.pm.school.entities.DossierAdministratif;
import java.time.LocalDate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@Transactional
public class EleveServiceImp implements EleveService {

    private final EleveRepository eleveRepository;
    private final FiliereRepository filiereRepository;
    private final CoursRepositoty coursRepositoty;
    private final DossierAdministratifRepository dossierAdministratifRepository;

    public EleveServiceImp(EleveRepository eleveRepository, FiliereRepository filiereRepository, CoursRepositoty coursRepositoty, DossierAdministratifRepository dossierAdministratifRepository) {
        this.eleveRepository = eleveRepository;
        this.filiereRepository = filiereRepository;
        this.coursRepositoty = coursRepositoty;
        this.dossierAdministratifRepository = dossierAdministratifRepository;
    }

    @Override
    public List<Eleve> getAllEleves() {
        return eleveRepository.findAll();
    }

    @Override
    public Eleve getEleveById(Long id) {
        return eleveRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Élève introuvable, id=" + id));
    }

    @Override
    public Eleve saveEleve(Eleve eleve) {
        // Sauvegarder d'abord pour avoir l'ID
        Eleve savedEleve = eleveRepository.save(eleve);

        if (savedEleve.getDossierAdministratif() == null) {
            DossierAdministratif dossier = new DossierAdministratif();
            dossier.setDateCreation(LocalDate.now());
            dossier.setEleve(savedEleve);
            
            // Générer le numéro d'inscription: FILIERE-ANNEE-ID
            String codeFiliere = "Inconnu";
            if (savedEleve.getFiliere() != null) {
                // Recharger la filière pour être sûr d'avoir le code
                Filiere f = filiereRepository.findById(savedEleve.getFiliere().getId()).orElse(null);
                if (f != null) {
                    codeFiliere = f.getCode();
                }
            }
            String numero = codeFiliere + "-" + LocalDate.now().getYear() + "-" + savedEleve.getId();
            dossier.setNumeroInscription(numero);
            
            dossierAdministratifRepository.save(dossier);
            savedEleve.setDossierAdministratif(dossier);
        }
        
        return savedEleve;
    }

    @Override
    public Eleve updateEleve(Eleve eleve) {
        if(eleve.getId() == null || !eleveRepository.existsById(eleve.getId())){
            throw new RuntimeException("eleve introuvable avec ID= "+eleve.getId());
        }
        return eleveRepository.save(eleve);
    }

    @Override
    public void deleteEleve(Long id) {
        eleveRepository.deleteById(id);
    }

    @Override
    public void affecterCours(Long eleveId, Long coursId) {
        Eleve eleve = getEleveById(eleveId);
        Cours cours=coursRepositoty.findById(coursId).orElseThrow(() -> new IllegalArgumentException("cours introuvable, id=" + coursId));
         if(eleve.getCours()==null){
             eleve.setCours(new ArrayList<>());
         }
         eleve.getCours().add(cours);

         if(cours.getEleves()==null){
             cours.setEleves(new ArrayList<>());
         }
         cours.getEleves().add(eleve);

         eleveRepository.save(eleve);
    }

    @Override
    public void retirerCours(Long eleveId, Long coursId) {
       Eleve eleve = getEleveById(eleveId);
       Cours cours=coursRepositoty.findById(coursId).orElse(null);
        if(eleve.getCours()==null){
            throw new RuntimeException("cours introuvable, id=" + coursId);
        }
        eleve.getCours().remove(cours);
        cours.getEleves().remove(eleve);
        eleveRepository.save(eleve);

    }

    @Override
    public void affecterFiliere(Long eleveId, Long filiereId) {
        Eleve eleve = getEleveById(eleveId);
        Filiere filiere= filiereRepository.findById(filiereId).orElseThrow(() -> new IllegalArgumentException("filiere introuvable"));
        eleve.setFiliere(filiere);
        if(filiere.getEleves()==null){
            filiere.setEleves(new ArrayList<>());
        }
        filiere.getEleves().add(eleve);
        eleveRepository.save(eleve);

    }


    @Override
    public List<Eleve> getElevesByFiliere(Long filiereId) {
        return eleveRepository.findByFiliereId(filiereId);
    }
}
