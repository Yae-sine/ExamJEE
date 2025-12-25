package ma.casablanca.ensam.examyassineaboulhaj.service;
import ma.casablanca.ensam.examyassineaboulhaj.dao.entities.Don;
import ma.casablanca.ensam.examyassineaboulhaj.dao.repositories.DonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
@Service
public class IDonServiceImpl implements IDonService {
    @Autowired
    private DonRepository donRepository;
    @Override
    public List<Don> listerDons() {
        return donRepository.findAll();
    }
    @Override
    public List<Don> getDonsByActionId(Long actionId) {
        return donRepository.findByActionId(actionId);
    }
    @Override
    public double getTotalDonations() {
        double totalDonations = 0.0;
        for (Don don : donRepository.findAll()) {
            totalDonations += don.getMontant();
        }
        return totalDonations;
    }
    @Override
    public Optional<Don> getDonById(Long id) {
        return donRepository.findById(id);
    }
    @Override
    public Don ajouterDon(Don don) {
        return donRepository.save(don);
    }
    @Override
    public boolean supprimeDon(Long id) {
        donRepository.deleteById(id);
        return !donRepository.existsById(id);
    }
    @Override
    public Don mettreAJourDon(Long id, Don don) {
        Don existingDon = donRepository.findById(id).orElse(null);
        if (existingDon != null) {
            existingDon.setTitre(don.getTitre());
            existingDon.setMontant(don.getMontant());
            existingDon.setType(don.getType());
            existingDon.setDonateur(don.getDonateur());
            existingDon.setAction(don.getAction());
            return donRepository.save(existingDon);
        }
        return null;
    }
}
