package nutar.exam.dao.entities;

import jakarta.persistence.*;
import lombok.*;
import nutar.exam.dao.enums.Evaluation;

import java.util.List;
@Data
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@Entity
public class Donateur {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private String nom;
    private String prenom;
    private String adresse;
    private String email;

    @Enumerated
    private Evaluation evaluation;

    @OneToMany(mappedBy = "donateur")
    private List<Don> dons;
}
