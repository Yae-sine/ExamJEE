package ma.casablanca.ensam.examyassineaboulhaj.controller;
import ma.casablanca.ensam.examyassineaboulhaj.dao.entities.Don;
import ma.casablanca.ensam.examyassineaboulhaj.service.IDonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@Controller
@RequestMapping("/dons")
public class DonController {
    @Autowired
    private IDonService donService;
    @GetMapping
    public String listerDons(Model model) {
        List<Don> dons = donService.listerDons();
        model.addAttribute("dons", dons);
        return "dons";
    }
    @GetMapping("/addform")
    public String showDonForm(Model model) {
        model.addAttribute("don", new Don());
        return "donForm";
    }
    @PostMapping
    public String ajouterDon(Don don, Model model) {
        try {
            donService.ajouterDon(don);
            model.addAttribute("message", "Don ajoute avec succes");
            return "redirect:/dons";
        } catch (Exception ex) {
            model.addAttribute("error", ex.getMessage());
            return "donForm";
        }
    }
    @GetMapping("/{id}")
    public String getDonById(@PathVariable Long id, Model model) {
        try {
            Don don = donService.getDonById(id).orElse(null);
            model.addAttribute("don", don);
            return "donDetail";
        } catch (Exception ex) {
            model.addAttribute("error", ex.getMessage());
            return "dons";
        }
    }
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        try {
            Don don = donService.getDonById(id).orElse(null);
            model.addAttribute("don", don);
            return "donForm";
        } catch (Exception ex) {
            model.addAttribute("error", ex.getMessage());
            return "dons";
        }
    }
    @PostMapping("/update/{id}")
    public String mettreAJourDon(@PathVariable Long id, Don don, Model model) {
        try {
            donService.mettreAJourDon(id, don);
            model.addAttribute("message", "Don mis a jour avec succes");
            return "redirect:/dons";
        } catch (Exception ex) {
            model.addAttribute("error", ex.getMessage());
            return "donForm";
        }
    }
    @GetMapping("/delete/{id}")
    public String supprimerDon(@PathVariable Long id, Model model) {
        try {
            donService.supprimeDon(id);
            model.addAttribute("message", "Don supprime avec succes");
        } catch (Exception ex) {
            model.addAttribute("error", ex.getMessage());
        }
        return "redirect:/dons";
    }
}