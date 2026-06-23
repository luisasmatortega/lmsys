package com.taller.gestionaprendizaje.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.util.LinkedHashSet;
import java.util.Set;

@Entity
@Table(
        name = "lesson_plan_competences",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "unique_competence_per_lesson_plan",
                        columnNames = {"lesson_plan_id", "competence_id"}
                )
        }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class  LessonPlanCompetence extends BaseEntity
{
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "lesson_plan_id")
    private LessonPlan lessonPlan;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "competence_id")
    private Competence competence;

    @OneToMany(mappedBy = "lessonPlanCompetence", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<CompetenceInstanceDetail> competenceInstanceDetails = new LinkedHashSet<>();

    @Column(name = "custom_evidence", columnDefinition = "TEXT")
    private String customEvidence;

    private Boolean isDeveloped;


    public void addDetail(CompetenceInstanceDetail detail) {
        if (detail != null && this.competenceInstanceDetails.add(detail)) {
            detail.setLessonPlanCompetence(this);
        }
    }

    public void removeDetail(CompetenceInstanceDetail detail) {
        if (detail != null && this.competenceInstanceDetails.remove(detail)) {
            detail.setLessonPlanCompetence(null);
        }
    }
}
