package ma.casablanca.ensam.examyassineaboulhaj.controller;
import ma.casablanca.ensam.examyassineaboulhaj.dao.entities.Organisation;
import ma.casablanca.ensam.examyassineaboulhaj.service.IOrganisationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@Controller
@RequestMapping("/organisations")
public class OrganisationController {
    @Autowired
    private IOrganisationService organisationService;
    @GetMapping
    public String listerOrganisations(Model model) {
        List<Organisation> organisations = organisationService.listerOrganisations();
        model.addAttribute("organisations", organisations);
        return "organisations";
    }
    @GetMapping("/addform")
    public String showOrganisationForm(Model model) {
        model.addAttribute("organisation", new Organisation());
        return "organisationForm";
    }
    @PostMapping
    public String saveOrganisation(Organisation organisation, Model model) {
        try {
            organisationService.saveOrganisation(organisation);
            model.addAttribute("message", "Organisation ajoutee avec succes");
            return "redirect:/organisations";
        } catch (Exception ex) {
            model.addAttribute("error", ex.getMessage());
            return "organisationForm";
        }
    }
    @GetMapping("/{id}")
    public String getOrganisationById(@PathVariable Long id, Model model) {
        try {
            Organisation organisation = organisationService.getOrganisationById(id).orElse(null);
            model.addAttribute("organisation", organisation);
            return "organisationDetail";
        } catch (Exception ex) {
            model.addAttribute("error", ex.getMessage());
            return "organisations";
        }
    }
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        try {
            Organisation organisation = organisationService.getOrganisationById(id).orElse(null);
            model.addAttribute("organisation", organisation);
            return "organisationForm";
        } catch (Exception ex) {
            model.addAttribute("error", ex.getMessage());
            return "organisations";
        }
    }
    @PostMapping("/update")
    public String updateOrganisation(Organisation organisation, Model model) {
        try {
            organisationService.updateOrganisation(organisation);
            model.addAttribute("message", "Organisation mise a jour avec succes");
            return "redirect:/organisations";
        } catch (Exception ex) {
            model.addAttribute("error", ex.getMessage());
            return "organisationForm";
        }
    }
    @GetMapping("/delete/{id}")
    public String deleteOrganisation(@PathVariable Long id, Model model) {
        try {
            organisationService.deleteOrganisation(id);
            model.addAttribute("message", "Organisation supprimee avec succes");
        } catch (Exception ex) {
            model.addAttribute("error", ex.getMessage());
        }
        return "redirect:/organisations";
    }
}