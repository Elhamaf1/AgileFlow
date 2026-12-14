package ma.ensa.AgileFlow.entity;

import ma.ensa.AgileFlow.enums.StatutEpic;
import jakarta.persistence.*;
import lombok.*;
import java.util.*;

@Entity
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
@Table(name = "epic")
public class Epic {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String titre;

    @Column(length = 1000)
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @Builder.Default
    private StatutEpic statut = StatutEpic.TO_DO;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "product_backlog_id")
    @ToString.Exclude
    private ProductBacklog productBacklog;

    // supprimer une Epic ne supprime pas ses User Stories
    @OneToMany(mappedBy = "epic")
    @Builder.Default
    @ToString.Exclude
    private List<UserStory> userStories = new ArrayList<>();
}