package ma.casablanca.ensam.examyassineaboulhaj.service;
import ma.casablanca.ensam.examyassineaboulhaj.dao.entities.Action;
import ma.casablanca.ensam.examyassineaboulhaj.dao.entities.Don;
import ma.casablanca.ensam.examyassineaboulhaj.dao.repositories.ActionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class IActionServiceImpl implements IActionService{
    @Autowired
    private ActionRepository actionRepository;

    @Override
    public Action enregistrerAction(Action action) {
        return actionRepository.save(action);
    }
    @Override
    public List<Don> listerDonsParAction(Long actionId) {
        Action action = actionRepository.findById(actionId).orElse(null);
        if (action != null) {
            return action.getDons();
        }
        return null;
    }
    @Override
    public Optional<Action> getActionById(Long id) {
        return actionRepository.findById(id);
    }
    @Override
    public float calculerMontantTotalDons(Long actionId) {
        List<Don> dons = listerDonsParAction(actionId);
        if (dons == null || dons.isEmpty()) {
            return 0;
        }
        return (float) dons.stream().mapToDouble(Don::getMontant).sum();
    }




    @Override
    public List<Action> listerActions() {
        List<Action> actions = actionRepository.findAll();
        if(actions.isEmpty()){
            return null;
        }
        return actions;
    }

    @Override
    public boolean supprimeAction(Long id) {
        actionRepository.deleteById(id);
        return !actionRepository.existsById(id);

    }

    @Override
    public Action mettreAJourAction(Action action) {
        return actionRepository.save(action);
    }
}
