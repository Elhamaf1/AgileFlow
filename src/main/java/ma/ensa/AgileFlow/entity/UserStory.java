package ma.ensa.AgileFlow.entity;

import ma.ensa.AgileFlow.enums.*;
import jakarta.persistence.*;
import lombok.*;
import java.util.*;

@Entity
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
@Table(name = "user_story")
public class UserStory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String titre;

    @Column(length = 2000)
    private String description;

    @Column(length = 2000)
    private String criteresAcceptation;

    @Enumerated(EnumType.STRING)
    private Priorite priorite;

    private Integer storyPoints;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @Builder.Default
    private StatutUserStory statut = StatutUserStory.TO_DO;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "product_backlog_id")
    @ToString.Exclude
    private ProductBacklog productBacklog;

    // optionnel : une US peut ne pas avoir d'Epic
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "epic_id")
    @ToString.Exclude
    private Epic epic;

    // null tant que l'US n'est pas sélectionnée pour un sprint
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "sprint_backlog_id")
    @ToString.Exclude
    private SprintBacklog sprintBacklog;

    @OneToMany(mappedBy = "userStory", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    @ToString.Exclude
    private List<Task> tasks = new ArrayList<>();
}