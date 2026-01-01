package labs.pm.school.entities;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;


@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(
        name = "cours"
)
public class Cours {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String code;

    @Column(nullable = false)
    private String intitule;


    @ManyToMany(mappedBy = "cours")
    private List<Eleve> eleves;

    @ManyToOne
    @JoinColumn(name="filiere_id")
    private Filiere filiere;


}
