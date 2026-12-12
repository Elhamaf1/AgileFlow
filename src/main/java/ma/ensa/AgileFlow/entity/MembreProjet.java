package ma.ensa.AgileFlow.entity;

import jakarta.persistence.*;
import lombok.*;
import ma.ensa.AgileFlow.enums.RoleProjet;
import java.time.LocalDateTime;

@Entity
@Table(name = "membres_projet", uniqueConstraints = {
                @UniqueConstraint(
                        columnNames = {"utilisateur_id", "projet_id"}
                )})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MembreProjet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private RoleProjet role;

    @Column(nullable = false)
    private LocalDateTime dateAjout = LocalDateTime.now();

    // Plusieurs participations peuvent concerner un utilisateur
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "utilisateur_id", nullable = false)
    private Utilisateur utilisateur;

    // Plusieurs participations peuvent concerner un projet
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "projet_id", nullable = false)
    private Projet projet;
}
