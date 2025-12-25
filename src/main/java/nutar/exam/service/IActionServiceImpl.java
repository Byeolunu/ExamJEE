package nutar.exam.service;

import nutar.exam.dao.entities.Action;
import nutar.exam.dao.entities.Don;
import nutar.exam.dao.enums.Etat;
import nutar.exam.dao.repositories.ActionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;
@Service
public class IActionServiceImpl implements IActionService{
    @Autowired
    private ActionRepository actionRepository;

    @Override
    public Action ajouterAction(Action action) {
        Action a =actionRepository.findByTitre(action.getTitre());
        if(a==null)
        {
            actionRepository.save(action);
        }
        return action;
    }

    @Override
    public List<Don> consulterDons(Action action) {
        Action a=actionRepository.findById(action.getId()).orElse(null);
        if(a==null)
        {
            return null;
        }
        return a.getDons();
    }

    @Override
    public List<Action> getActions() {
        return actionRepository.findAll();
    }
    @Override
    public Action getActionById(Long id) {
        return actionRepository.findById(id).orElse(null);
    }

    @Override
    public Long montantTot(Action action) {
        long montant=0;
        Action a=actionRepository.findById(action.getId()).orElse(null);
        if(a!=null) {
            for (Don d : a.getDons())
            {
                montant+=d.getMontant();
            }
        }
        return montant;
    }

    @Override
    public List<Etat> getEtats()
    {
        return List.of(Etat.values());
    }

    @Override
    public Action modifierAction(Action action) {
        Action a=actionRepository.findById(action.getId()).orElse(null);
        if(a==null)
        {
            return null;
        }
        else {
            actionRepository.save(action);
        }
        return action;
    }

    @Override
    public boolean supprimerAction(Long id) {
        if(actionRepository.existsById(id))
        {
            actionRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
