package ma.casablanca.ensam.examyassineaboulhaj.service;
import ma.casablanca.ensam.examyassineaboulhaj.dao.entities.Donateur;
import ma.casablanca.ensam.examyassineaboulhaj.dao.repositories.DonateurRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
@Service
public class IDonateurServiceImpl implements IDonateurService {
    @Autowired
    private DonateurRepository donateurRepository;
    @Override
    public List<Donateur> listerDonateurs() {
        return donateurRepository.findAll();
    }
    @Override
    public Optional<Donateur> getDonateurById(Long id) {
        return donateurRepository.findById(id);
    }
    @Override
    public boolean supprimeDonateur(Long id) {
        donateurRepository.deleteById(id);
        return !donateurRepository.existsById(id);
    }
    @Override
    public Donateur mettreAJourDonateur(Donateur donateur) {
        return donateurRepository.save(donateur);
    }
    @Override
    public Donateur ajouterDonateur(Donateur donateur) {
        return donateurRepository.save(donateur);
    }
}
