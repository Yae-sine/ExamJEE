package ma.casablanca.ensam.examyassineaboulhaj.service;
import ma.casablanca.ensam.examyassineaboulhaj.dao.entities.Organisation;
import java.util.List;
import java.util.Optional;
public interface IOrganisationService {
    List<Organisation> listerOrganisations();
    Organisation saveOrganisation(Organisation organisation);
    Optional<Organisation> getOrganisationById(Long id);
    boolean deleteOrganisation(Long id);
    Organisation updateOrganisation(Organisation organisation);
}
