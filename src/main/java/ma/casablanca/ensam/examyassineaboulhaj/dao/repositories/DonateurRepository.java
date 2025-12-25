package ma.casablanca.ensam.examyassineaboulhaj.dao.repositories;

import ma.casablanca.ensam.examyassineaboulhaj.dao.entities.Donateur;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DonateurRepository extends JpaRepository<Donateur, Long> {
}
