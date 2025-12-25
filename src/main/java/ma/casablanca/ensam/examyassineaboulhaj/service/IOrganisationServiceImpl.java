package ma.casablanca.ensam.examyassineaboulhaj.service;
import ma.casablanca.ensam.examyassineaboulhaj.dao.entities.Organisation;
import ma.casablanca.ensam.examyassineaboulhaj.dao.repositories.OrganisationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
@Service
public class IOrganisationServiceImpl implements IOrganisationService {
    @Autowired
    private OrganisationRepository organisationRepository;
    @Override
    public List<Organisation> listerOrganisations() {
        return organisationRepository.findAll();
    }
    @Override
    public Organisation saveOrganisation(Organisation organisation) {
        return organisationRepository.save(organisation);
    }
    @Override
    public Optional<Organisation> getOrganisationById(Long id) {
        return organisationRepository.findById(id);
    }
    @Override
    public boolean deleteOrganisation(Long id) {
        organisationRepository.deleteById(id);
        return !organisationRepository.existsById(id);
    }
    @Override
    public Organisation updateOrganisation(Organisation organisation) {
        return organisationRepository.save(organisation);
    }
}
