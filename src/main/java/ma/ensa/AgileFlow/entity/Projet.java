package ma.ensa.AgileFlow.entity;

import jakarta.persistence.*;
import lombok.*;
import ma.ensa.AgileFlow.enums.StatutProjet;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "projets")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Projet {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 150)
    private String nom;

    @Column(length = 1000)
    private String description;

    @Column(nullable = false)
    private LocalDateTime dateCreation = LocalDateTime.now();

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatutProjet statut = StatutProjet.ACTIF;

    // Un projet peut avoir plusieurs membres
    @OneToMany(mappedBy = "projet",
            cascade = CascadeType.ALL,
            orphanRemoval = true)
    private List<MembreProjet> membres = new ArrayList<>();
}
