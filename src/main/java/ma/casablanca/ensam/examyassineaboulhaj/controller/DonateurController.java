package ma.casablanca.ensam.examyassineaboulhaj.controller;
import ma.casablanca.ensam.examyassineaboulhaj.dao.entities.Donateur;
import ma.casablanca.ensam.examyassineaboulhaj.service.IDonateurService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@Controller
@RequestMapping("/donateurs")
public class DonateurController {
    @Autowired
    private IDonateurService donateurService;
    @GetMapping
    public String listerDonateurs(Model model) {
        List<Donateur> donateurs = donateurService.listerDonateurs();
        model.addAttribute("donateurs", donateurs);
        return "donateurs";
    }
    @GetMapping("/addform")
    public String showDonateurForm(Model model) {
        model.addAttribute("donateur", new Donateur());
        return "donateurForm";
    }
    @PostMapping
    public String ajouterDonateur(Donateur donateur, Model model) {
        try {
            donateurService.ajouterDonateur(donateur);
            model.addAttribute("message", "Donateur ajoute avec succes");
            return "redirect:/donateurs";
        } catch (Exception ex) {
            model.addAttribute("error", ex.getMessage());
            return "donateurForm";
        }
    }
    @GetMapping("/{id}")
    public String getDonateurById(@PathVariable Long id, Model model) {
        try {
            Donateur donateur = donateurService.getDonateurById(id).orElse(null);
            model.addAttribute("donateur", donateur);
            return "donateurDetail";
        } catch (Exception ex) {
            model.addAttribute("error", ex.getMessage());
            return "donateurs";
        }
    }
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        try {
            Donateur donateur = donateurService.getDonateurById(id).orElse(null);
            model.addAttribute("donateur", donateur);
            return "donateurForm";
        } catch (Exception ex) {
            model.addAttribute("error", ex.getMessage());
            return "donateurs";
        }
    }
    @PostMapping("/update")
    public String mettreAJourDonateur(Donateur donateur, Model model) {
        try {
            donateurService.mettreAJourDonateur(donateur);
            model.addAttribute("message", "Donateur mis a jour avec succes");
            return "redirect:/donateurs";
        } catch (Exception ex) {
            model.addAttribute("error", ex.getMessage());
            return "donateurForm";
        }
    }
    @GetMapping("/delete/{id}")
    public String supprimerDonateur(@PathVariable Long id, Model model) {
        try {
            donateurService.supprimeDonateur(id);
            model.addAttribute("message", "Donateur supprime avec succes");
        } catch (Exception ex) {
            model.addAttribute("error", ex.getMessage());
        }
        return "redirect:/donateurs";
    }
}