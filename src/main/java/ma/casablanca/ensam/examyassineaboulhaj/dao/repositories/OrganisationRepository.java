package ma.casablanca.ensam.examyassineaboulhaj.dao.repositories;

import ma.casablanca.ensam.examyassineaboulhaj.dao.entities.Organisation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrganisationRepository extends JpaRepository<Organisation, Long> {
}
