package nutar.exam.service;

import nutar.exam.dao.entities.Action;
import nutar.exam.dao.entities.Don;
import nutar.exam.dao.enums.Etat;

import java.util.List;


public interface IActionService {
    Action ajouterAction(Action action);
    List<Don> consulterDons(Action actions);
    List<Action> getActions();
    Action getActionById(Long id);
    Long montantTot(Action action);
    List<Etat> getEtats();
    Action modifierAction(Action action);
    boolean supprimerAction(Long id);
}
