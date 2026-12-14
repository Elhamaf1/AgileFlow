package ma.ensa.AgileFlow.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import java.time.*;

@Entity
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
@Table(name = "affectation_task")
public class AffectationTask {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDate dateAffectation;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "task_id")
    @ToString.Exclude
    private Task task;

    // le développeur affecté (un MembreProjet avec le rôle DEVELOPPEUR)
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "developpeur_id")
    @ToString.Exclude
    private MembreProjet developpeur;
}