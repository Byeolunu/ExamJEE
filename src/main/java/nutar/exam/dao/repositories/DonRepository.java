package nutar.exam.dao.repositories;

import nutar.exam.dao.entities.Action;
import nutar.exam.dao.entities.Don;
import nutar.exam.dao.entities.Donateur;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface DonRepository extends JpaRepository<Don, Long> {
    List<Don> findByAction(Action action);
    Don findByDonateur(Donateur donateur);
}
