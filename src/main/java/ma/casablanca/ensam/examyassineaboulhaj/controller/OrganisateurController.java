package ma.casablanca.ensam.examyassineaboulhaj.controller;
import ma.casablanca.ensam.examyassineaboulhaj.dao.entities.Organisateur;
import ma.casablanca.ensam.examyassineaboulhaj.service.IOrganisateurService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@Controller
@RequestMapping("/organisateurs")
public class OrganisateurController {
    @Autowired
    private IOrganisateurService organisateurService;
    @GetMapping
    public String listerOrganisateurs(Model model) {
        List<Organisateur> organisateurs = organisateurService.listerOrganisateurs();
        model.addAttribute("organisateurs", organisateurs);
        return "organisateurs";
    }
    @GetMapping("/addform")
    public String showOrganisateurForm(Model model) {
        model.addAttribute("organisateur", new Organisateur());
        return "organisateurForm";
    }
    @PostMapping
    public String saveOrganisateur(Organisateur organisateur, Model model) {
        try {
            organisateurService.saveOrganisateur(organisateur);
            model.addAttribute("message", "Organisateur ajoute avec succes");
            return "redirect:/organisateurs";
        } catch (Exception ex) {
            model.addAttribute("error", ex.getMessage());
            return "organisateurForm";
        }
    }
    @GetMapping("/{id}")
    public String getOrganisateurById(@PathVariable Long id, Model model) {
        try {
            Organisateur organisateur = organisateurService.getOrganisateurById(id);
            model.addAttribute("organisateur", organisateur);
            return "organisateurDetail";
        } catch (Exception ex) {
            model.addAttribute("error", ex.getMessage());
            return "organisateurs";
        }
    }
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        try {
            Organisateur organisateur = organisateurService.getOrganisateurById(id);
            model.addAttribute("organisateur", organisateur);
            return "organisateurForm";
        } catch (Exception ex) {
            model.addAttribute("error", ex.getMessage());
            return "organisateurs";
        }
    }
    @PostMapping("/update")
    public String updateOrganisateur(Organisateur organisateur, Model model) {
        try {
            organisateurService.updateOrganisateur(organisateur);
            model.addAttribute("message", "Organisateur mis a jour avec succes");
            return "redirect:/organisateurs";
        } catch (Exception ex) {
            model.addAttribute("error", ex.getMessage());
            return "organisateurForm";
        }
    }
    @GetMapping("/delete/{id}")
    public String deleteOrganisateur(@PathVariable Long id, Model model) {
        try {
            organisateurService.deleteOrganisateur(id);
            model.addAttribute("message", "Organisateur supprime avec succes");
        } catch (Exception ex) {
            model.addAttribute("error", ex.getMessage());
        }
        return "redirect:/organisateurs";
    }
}