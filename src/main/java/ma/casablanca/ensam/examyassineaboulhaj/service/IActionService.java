package ma.casablanca.ensam.examyassineaboulhaj.service;
import ma.casablanca.ensam.examyassineaboulhaj.dao.entities.Action;
import ma.casablanca.ensam.examyassineaboulhaj.dao.entities.Don;
import java.util.List;
import java.util.Optional;

public interface IActionService {
    Action enregistrerAction(Action action);
    List<Don> listerDonsParAction(Long actionId);
    Optional<Action> getActionById(Long id);
    float calculerMontantTotalDons(Long actionId);


    List<Action> listerActions();
    boolean supprimeAction(Long id);
    Action mettreAJourAction(Action action);
}
