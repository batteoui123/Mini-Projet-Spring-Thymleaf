package labs.pm.school.repositories;



import labs.pm.school.entities.Filiere;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FiliereRepository extends JpaRepository<Filiere, Long> {
    Filiere findByCode(String code);


}
