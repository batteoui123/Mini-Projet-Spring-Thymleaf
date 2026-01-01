package labs.pm.school.entities;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "dossiers_administratifs")
public class DossierAdministratif {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String numeroInscription;
    private LocalDate dateCreation;

    @OneToOne
    @JoinColumn(name = "eleve_id", unique = true)
    private Eleve eleve;


}
