package nutar.exam.dao.entities;

import jakarta.persistence.*;
import lombok.*;
import nutar.exam.dao.enums.Type;
@Data
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@Entity
public class Don {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id ;
    private String titre ;
    private Long montant ;
    @Enumerated
    private Type type ;

    @ManyToOne
    private Action action ;

    @ManyToOne
    private Donateur donateur ;
}
