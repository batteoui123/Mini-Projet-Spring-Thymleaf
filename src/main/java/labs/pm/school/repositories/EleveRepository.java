package labs.pm.school.repositories;


import labs.pm.school.entities.Eleve;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EleveRepository extends JpaRepository<Eleve, Long> {
    List<Eleve> findByFiliereId(Long filiereId);
}
