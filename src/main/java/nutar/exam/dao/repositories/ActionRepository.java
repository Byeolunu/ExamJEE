package nutar.exam.dao.repositories;

import nutar.exam.dao.entities.Action;
import nutar.exam.dao.entities.Organisation;
import nutar.exam.dao.enums.Etat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface ActionRepository extends JpaRepository<Action,Long> {
    List<Action> findByOrganisation(Organisation organisation);
    Action findByEtat(Etat etat);

    Action findByTitre(String titre);
}
