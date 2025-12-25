package ma.casablanca.ensam.examyassineaboulhaj.dao.repositories;

import ma.casablanca.ensam.examyassineaboulhaj.dao.entities.Don;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DonRepository extends JpaRepository<Don, Long> {
    public List<Don> findByActionId(Long actionId);
}
