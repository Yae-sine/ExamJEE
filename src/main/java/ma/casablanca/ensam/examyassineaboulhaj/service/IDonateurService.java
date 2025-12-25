package ma.casablanca.ensam.examyassineaboulhaj.service;
import ma.casablanca.ensam.examyassineaboulhaj.dao.entities.Donateur;
import java.util.List;
import java.util.Optional;
public interface IDonateurService {
    List<Donateur> listerDonateurs();
    Optional<Donateur> getDonateurById(Long id);
    boolean supprimeDonateur(Long id);
    Donateur mettreAJourDonateur(Donateur donateur);
    Donateur ajouterDonateur(Donateur donateur);
}
