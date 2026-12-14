package ma.ensa.AgileFlow.entity;

import ma.ensa.AgileFlow.enums.RoleProjet;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import java.time.*;
import java.util.*;

@Entity
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
@Table(name = "membre_projet",
        uniqueConstraints = @UniqueConstraint(columnNames = {"utilisateur_id", "projet_id"}))
public class MembreProjet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private RoleProjet role;

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDate dateAjout;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "utilisateur_id")
    @ToString.Exclude
    private Utilisateur utilisateur;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "projet_id")
    @ToString.Exclude
    private Projet projet;

    @OneToMany(mappedBy = "developpeur")
    @Builder.Default
    @ToString.Exclude
    private List<AffectationTask> affectations = new ArrayList<>();
}