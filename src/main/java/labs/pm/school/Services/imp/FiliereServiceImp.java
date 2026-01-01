package labs.pm.school.Services.imp;


import labs.pm.school.Services.FiliereService;
import labs.pm.school.entities.Cours;
import labs.pm.school.entities.Filiere;
import labs.pm.school.repositories.FiliereRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


import java.util.List;

@Service
@Transactional
public class FiliereServiceImp implements FiliereService {

    private final FiliereRepository filiereRepository;

    public FiliereServiceImp(FiliereRepository filiereRepository) {
        this.filiereRepository = filiereRepository;
    }

    @Override
    public List<Filiere> getAllFilieres() {
        return filiereRepository.findAll();
    }

    @Override
    public List<Cours> getAllCoursByFiliere(Long filiereId) {
        return List.of();
    }

    @Override
    public Filiere getFiliereById(Long id) {
        return filiereRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Filiere introuvable, id=" + id));
    }

    @Override
    public Filiere saveFiliere(Filiere filiere) {
        return filiereRepository.save(filiere);
    }

    @Override
    public Filiere updateFiliere(Filiere filiere) {
        if (filiere.getId() == null || !filiereRepository.existsById(filiere.getId())) {
            throw new RuntimeException("Filière introuvable pour mise à jour");
        }
        return filiereRepository.save(filiere);
    }

    @Override
    public void deleteFiliere(Long id) {
        filiereRepository.deleteById(id);
    }

    @Override
    public Filiere getFiliereByCode(String code) {
        return filiereRepository.findByCode(code);
    }




}

