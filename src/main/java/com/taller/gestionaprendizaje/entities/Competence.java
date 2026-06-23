package com.taller.gestionaprendizaje.entities;

import com.taller.gestionaprendizaje.enums.CompetenceType;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

@Entity
@Table(
        name = "competences",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "unique_competence_description",
                        columnNames = {"competence_description"}
                )
        }
)
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
public class Competence extends BaseEntity{

    @NotBlank(message = "La descripción de la competencia es obligatoria")
    @Column(name = "competence_description", nullable = false, columnDefinition = "TEXT")
    private String competenceDescription;

    @NotNull(message = "El tipo de competencia (DEL_AREA o TRANSVERSAL) es obligatorio")
    @Enumerated(EnumType.STRING)
    @Column(name = "competence_type")
    private CompetenceType competenceType;

    @Column(columnDefinition = "TEXT")
    private String evidence;

    @Builder.Default
    @OneToMany(mappedBy = "competence", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<Skill> skills = new LinkedHashSet<>();

    @Builder.Default
    @OneToMany(mappedBy = "competence")
    private Set<LessonPlanCompetence> lessonPlanCompetences = new LinkedHashSet<>();

    public void addSkill(Skill skill){
        if(skill != null && this.skills.add(skill)){
            skill.setCompetence(this);
        }
    }

    public void removeSkill(Skill skill){
        if(skill != null && this.skills.remove(skill)){
            skill.setCompetence(null);
        }
    }

    public void addLessonPlanCompetence(LessonPlanCompetence lessonPlanCompetence){
        if(lessonPlanCompetence != null && this.lessonPlanCompetences.add(lessonPlanCompetence)){
            lessonPlanCompetence.setCompetence(this);
        }
    }

    public void removeLessonPlanCompetence(LessonPlanCompetence lessonPlanCompetence){
        if(lessonPlanCompetence != null && this.lessonPlanCompetences.remove(lessonPlanCompetence)){
            lessonPlanCompetence.setCompetence(null);
        }
    }
}
