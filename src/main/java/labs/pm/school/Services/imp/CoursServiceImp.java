package labs.pm.school.Services.imp;



import labs.pm.school.Services.CoursService;

import labs.pm.school.entities.Cours;
import labs.pm.school.repositories.CoursRepositoty;
import labs.pm.school.repositories.FiliereRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class CoursServiceImp implements CoursService {

    private final CoursRepositoty coursRepository;
    private final FiliereRepository filiereRepository;

    public CoursServiceImp (CoursRepositoty coursRepository, FiliereRepository filiereRepository) {
        this.coursRepository = coursRepository;
        this.filiereRepository = filiereRepository;
    }

    @Override
    public List<Cours> getAllCours() {
        return coursRepository.findAll();
    }

    @Override
    public Cours getCoursById(Long id) {
        return coursRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Cours introuvable, id=" + id));
    }

    @Override
    public Cours saveCours(Cours cours) {
        if (cours.getFiliere() == null || cours.getFiliere().getId() == null) {
            throw new IllegalArgumentException("Le cours doit avoir une filière");
        }
        filiereRepository.findById(cours.getFiliere().getId())
                .orElseThrow(() -> new RuntimeException("Filière introuvable pour ce cours"));

        return coursRepository.save(cours);
    }

    @Override
    public void deleteCours(Long id) {
        coursRepository.deleteById(id);
    }

    @Override
    public Cours getCoursByCode(String code) {
        return coursRepository.findByCode(code);
    }

    @Override
    public List<Cours> getCoursByFiliere(Long filiereId) {
        if (!filiereRepository.existsById(filiereId)) {
            throw new RuntimeException("Filière introuvable");
        }
        return coursRepository.findByFiliereId(filiereId);
    }
}
