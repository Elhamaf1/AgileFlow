package ma.ensa.AgileFlow.entity;

import ma.ensa.AgileFlow.enums.StatutSprint;
import jakarta.persistence.*;
import lombok.*;
import java.time.*;

@Entity
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
@Table(name = "sprint")
public class Sprint {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nom;

    private String objectif;

    private LocalDate dateDebut;

    private LocalDate dateFin;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @Builder.Default
    private StatutSprint statut = StatutSprint.PLANIFIE;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "projet_id")
    @ToString.Exclude
    private Projet projet;

    @OneToOne(mappedBy = "sprint", cascade = CascadeType.ALL, orphanRemoval = true)
    @ToString.Exclude
    private SprintBacklog sprintBacklog;
}