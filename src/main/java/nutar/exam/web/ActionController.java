package nutar.exam.web;

import nutar.exam.dao.entities.Action;
import nutar.exam.service.IActionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.sql.Date;

@Controller
public class ActionController {

    @Autowired
    private IActionService actionService;

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("actions",actionService.getActions());
        return "index";
    }

    @GetMapping("ajouterAction")
    public String ajouterAction(Model model)
    {
        Action action = new Action();
        model.addAttribute("action", new Action());
        model.addAttribute("etats", actionService.getEtats());

        return "ajouterAction";
    }

    @PostMapping("ajouterAction")
    public String ajouterAction(Action action)
    {
        action.setDateCreation(new Date(System.currentTimeMillis()));
        Action a = actionService.ajouterAction(action);
        return "redirect:/";
    }

    @GetMapping("afficherDons/{id}")
    public String afficherDons(Model model, @PathVariable Long id)
    {
        model.addAttribute("action",actionService.getActionById(id));
        model.addAttribute("dons",actionService.getActionById(id).getDons());
        model.addAttribute("montantTot",actionService.montantTot(actionService.getActionById(id)));
        return "afficherDons";
    }

    @GetMapping("modifierAction/{id}")
    public String modifierConference(Model model, @PathVariable("id") Long id){
        Action a_modifier = actionService.getActionById(id);
        model.addAttribute("action",a_modifier);
        model.addAttribute("dons",actionService.consulterDons(a_modifier));
        model.addAttribute("etats", actionService.getEtats());

        return "ajouterAction";
    }

    @PostMapping("modifierAction/{id}")
    public String modifierAction(Action d){
        actionService.modifierAction(d);
        return "redirect:/";}

    @GetMapping("supprimerAction/{id}")
    public String supprimerAction(Model model, @PathVariable("id") Long id){
        actionService.supprimerAction(id);
        return "redirect:/";
    }
}
