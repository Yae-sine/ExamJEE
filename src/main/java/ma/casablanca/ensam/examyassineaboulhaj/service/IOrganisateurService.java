package ma.casablanca.ensam.examyassineaboulhaj.service;
import ma.casablanca.ensam.examyassineaboulhaj.dao.entities.Organisateur;
import java.util.List;
public interface IOrganisateurService {
    List<Organisateur> listerOrganisateurs();
    Organisateur getOrganisateurById(Long id);
    Organisateur saveOrganisateur(Organisateur organisateur);
    boolean deleteOrganisateur(Long id);
    Organisateur updateOrganisateur(Organisateur organisateur);
}
