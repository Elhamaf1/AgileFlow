package ma.ensa.AgileFlow.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import java.time.*;
import java.util.*;

@Entity
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
@Table(name = "sprint_backlog")
public class SprintBacklog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDate dateCreation;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "sprint_id", unique = true)
    @ToString.Exclude
    private Sprint sprint;

    // pas de cascade REMOVE : retirer une US du sprint la renvoie au Product Backlog
    @OneToMany(mappedBy = "sprintBacklog")
    @Builder.Default
    @ToString.Exclude
    private List<UserStory> userStories = new ArrayList<>();
}