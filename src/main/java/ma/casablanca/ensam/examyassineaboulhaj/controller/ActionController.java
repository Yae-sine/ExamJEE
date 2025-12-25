package ma.casablanca.ensam.examyassineaboulhaj.controller;
import ma.casablanca.ensam.examyassineaboulhaj.dao.entities.Action;
import ma.casablanca.ensam.examyassineaboulhaj.dao.entities.Don;
import ma.casablanca.ensam.examyassineaboulhaj.service.IActionService;
import ma.casablanca.ensam.examyassineaboulhaj.service.IDonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@Controller
@RequestMapping("/actions")
public class ActionController {
    @Autowired
    private IActionService actionService;
    @Autowired
    private IDonService donService;
    @GetMapping
    public String listerActions(Model model) {
        List<Action> actions = actionService.listerActions();
        model.addAttribute("actions", actions);
        return "actions";
    }
    @GetMapping("/addform")
    public String showActionForm(Model model) {
        model.addAttribute("action", new Action());
        return "actionForm";
    }
    @PostMapping
    public String enregistrerAction(Action action, Model model) {
        try {
            actionService.enregistrerAction(action);
            model.addAttribute("message", "Action enregistree avec succes");
            return "redirect:/actions";
        } catch (Exception ex) {
            model.addAttribute("error", ex.getMessage());
            return "actionForm";
        }
    }
    @GetMapping("/{id}")
    public String getActionById(@PathVariable Long id, Model model) {
        try {
            Action action = actionService.getActionById(id).orElse(null);
            model.addAttribute("action", action);
            return "actionDetail";
        } catch (Exception ex) {
            model.addAttribute("error", ex.getMessage());
            return "actions";
        }
    }
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        try {
            Action action = actionService.getActionById(id).orElse(null);
            model.addAttribute("action", action);
            return "actionForm";
        } catch (Exception ex) {
            model.addAttribute("error", ex.getMessage());
            return "actions";
        }
    }
    @PostMapping("/update")
    public String mettreAJourAction(Action action, Model model) {
        try {
            actionService.mettreAJourAction(action);
            model.addAttribute("message", "Action mise a jour avec succes");
            return "redirect:/actions";
        } catch (Exception ex) {
            model.addAttribute("error", ex.getMessage());
            return "actionForm";
        }
    }
    @GetMapping("/delete/{id}")
    public String supprimerAction(@PathVariable Long id, Model model) {
        try {
            actionService.supprimeAction(id);
            model.addAttribute("message", "Action supprimee avec succes");
        } catch (Exception ex) {
            model.addAttribute("error", ex.getMessage());
        }
        return "redirect:/actions";
    }
    @GetMapping("/{id}/dons")
    public String consulterDonsCollectes(@PathVariable Long id, Model model) {
        try {
            Action action = actionService.getActionById(id).orElse(null);
            List<Don> dons = donService.getDonsByActionId(id);
            float montantTotal = actionService.calculerMontantTotalDons(id);
            model.addAttribute("action", action);
            model.addAttribute("dons", dons);
            model.addAttribute("montantTotal", montantTotal);
            return "donsList";
        } catch (Exception ex) {
            model.addAttribute("error", ex.getMessage());
            return "actions";
        }
    }
}