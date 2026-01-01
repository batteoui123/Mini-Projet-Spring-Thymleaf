package labs.pm.school.repositories;


import labs.pm.school.entities.Cours;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CoursRepositoty extends JpaRepository<Cours, Long> {
    Cours findByCode(String code);
    List<Cours> findByFiliereId(Long filiereId);
}
