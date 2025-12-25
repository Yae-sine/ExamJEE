package ma.casablanca.ensam.examyassineaboulhaj.service;
import ma.casablanca.ensam.examyassineaboulhaj.dao.entities.Don;
import java.util.List;
import java.util.Optional;
public interface IDonService {
    List<Don> listerDons();
    List<Don> getDonsByActionId(Long actionId);
    double getTotalDonations();
    Optional<Don> getDonById(Long id);
    Don ajouterDon(Don don);
    boolean supprimeDon(Long id);
    Don mettreAJourDon(Long id, Don don);
}
