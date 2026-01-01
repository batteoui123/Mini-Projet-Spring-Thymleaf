package labs.pm.school.repositories;


import labs.pm.school.entities.DossierAdministratif;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface DossierAdministratifRepository extends JpaRepository<DossierAdministratif, Long> {
 Optional<DossierAdministratif> findByNumeroInscription(String numeroInscripcion);
}
