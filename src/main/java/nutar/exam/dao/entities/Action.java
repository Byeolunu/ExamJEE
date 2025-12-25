package nutar.exam.dao.entities;

import jakarta.persistence.*;
import lombok.*;
import nutar.exam.dao.enums.Etat;

import java.sql.Date;
import java.util.List;
@Data
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@Entity
public class Action {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    @Column(unique = true)
    private String titre;
    private String description;
    private Date dateCreation;
    private Long montantObj;
    @Enumerated
    private Etat etat;

    @ManyToOne
    private Organisation organisation;

    @OneToMany(mappedBy = "action",cascade = CascadeType.ALL)
    private List<Don> dons;


}
