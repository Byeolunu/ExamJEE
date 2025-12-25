package nutar.exam;

import nutar.exam.dao.entities.Action;
import nutar.exam.dao.entities.Don;
import nutar.exam.dao.enums.Etat;
import nutar.exam.dao.enums.Type;
import nutar.exam.dao.repositories.ActionRepository;
import nutar.exam.dao.repositories.DonRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.sql.Date;
import java.util.List;

@SpringBootApplication
public class ExamApplication {

    public static void main(String[] args) {
        SpringApplication.run(ExamApplication.class, args);
    }

    @Bean
    CommandLineRunner start(ActionRepository action,
                            DonRepository don) {
        return args -> {
            Action action1 = new Action();
            action1.setEtat(Etat.Ouverte);
            action1.setDescription("Help children in GAZA");
            action1.setMontantObj(20000L);
            action1.setTitre("Dons for GAZA CHILDREN");
            action1.setDateCreation(new Date(System.currentTimeMillis()));
            action.save(action1);


            Don don1 = new Don();
            don1.setAction(action1);
            don1.setType(Type.Argent);
            don1.setTitre("Pour GAZA");
            don1.setMontant(1000L);
            don.save(don1);

            Don don2 = new Don();
            don2.setAction(action1);
            don2.setType(Type.Bien);
            don2.setTitre("Pour GAZA children");
            don2.setMontant(1500L);
            don.save(don2);

            Action action2 = new Action();
            action2.setTitre("construction d'un puit");
            action2.setDescription("projet d'accès à l'eau potable");
            action2.setMontantObj(50000L);
            action2.setEtat(Etat.Ouverte);
            action2.setDateCreation(new java.sql.Date(System.currentTimeMillis()));
            action.save(action2);

            Action action3 = new Action();
            action3.setTitre("soutien Scolaire");
            action3.setDescription("achat de fournitures");
            action3.setMontantObj(10000L);
            action3.setEtat(Etat.Preparation);
            action3.setDateCreation(new java.sql.Date(System.currentTimeMillis()));
            action.save(action3);

            Don d1 = new Don();
            d1.setTitre("don Anonyme");
            d1.setMontant(5000L);
            d1.setType(Type.Argent);
            d1.setAction(action2);
            don.save(d1);

            Don d2 = new Don();
            d2.setTitre("don Entreprise X");
            d2.setMontant(15000L);
            d2.setType(Type.Argent);
            d2.setAction(action2);
            don.save(d2);


        };
    }
}
