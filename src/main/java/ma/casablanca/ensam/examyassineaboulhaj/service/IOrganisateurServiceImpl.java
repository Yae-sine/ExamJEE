package ma.casablanca.ensam.examyassineaboulhaj.service;
import ma.casablanca.ensam.examyassineaboulhaj.dao.entities.Organisateur;
import ma.casablanca.ensam.examyassineaboulhaj.dao.repositories.OrganisateurRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class IOrganisateurServiceImpl implements IOrganisateurService {
    @Autowired
    private OrganisateurRepository organisateurRepository;
    @Override
    public List<Organisateur> listerOrganisateurs() {
        return organisateurRepository.findAll();
    }
    @Override
    public Organisateur getOrganisateurById(Long id) {
        return organisateurRepository.findById(id).orElse(null);
    }
    @Override
    public Organisateur saveOrganisateur(Organisateur organisateur) {
        return organisateurRepository.save(organisateur);
    }
    @Override
    public boolean deleteOrganisateur(Long id) {
        organisateurRepository.deleteById(id);
        return !organisateurRepository.existsById(id);
    }
    @Override
    public Organisateur updateOrganisateur(Organisateur organisateur) {
        return organisateurRepository.save(organisateur);
    }
}
