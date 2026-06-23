package com.taller.gestionaprendizaje.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

@Entity
@Table(
        name = "lesson_plans",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "unique_lesson_plan_schedule",
                        columnNames = {
                                "school_context_id",
                                "year_group",
                                "class_form",
                                "unit",
                                "lesson_number",
                                "lesson_plan_date"
                        }
                )
        }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class LessonPlan extends BaseEntity{

    @NotNull(message = "El ciclo es obligatorio")
    @Min(value = 1, message = "El ciclo mínimo es 1")
    @Max(value = 8, message = "El ciclo máximo es 8")
    @Column(name = "lesson_plan_cycle")
    private Short lessonPlanCycle;

    @NotNull(message = "El grado es obligatorio")
    @Column(name = "year_group")
    private Short yearGroup;

    @NotBlank(message = "La sección es obligatoria")
    @Column(name = "class_form")
    private String classForm;

    @NotNull(message = "El número de unidad es obligatorio")
    @Min(value = 1)
    @Max(value = 8)
    private Short unit;

    @NotNull(message = "El número de sesión es obligatorio")
    @Min(value = 1)
    @Max(value = 8)
    @Column(name = "lesson_number")
    private Short lessonNumber;

    @NotNull(message = "La duración en horas es obligatoria")
    @Min(value = 1, message = "La sesión debe durar al menos 1 hora")
    @Max(value = 10, message = "La sesión no puede durar más de 10 horas")
    private Short hours;

    @NotNull(message = "La fecha de la sesión es obligatoria")
    @Column(name = "lesson_plan_date", nullable = false)
    private LocalDate lessonPlanDate;

    @NotNull(message = "El contexto escolar es obligatorio")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "school_context_id")
    private SchoolContext schoolContext;

    @OneToMany(mappedBy = "lessonPlan", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<Approach> approaches = new LinkedHashSet<>();

    @OneToMany(mappedBy = "lessonPlan", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<LearningObjective> learningObjectives = new LinkedHashSet<>();

    @OneToMany(mappedBy = "lessonPlan", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<LessonPlanCompetence> lessonPlanCompetences = new LinkedHashSet<>();

    @OneToMany(mappedBy = "lessonPlan", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("sortOrder ASC")
    private Set<TeachingSequencePart> teachingSequenceParts = new LinkedHashSet<>();

    @OneToMany(mappedBy = "lessonPlan", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<LessonPlanPreparationDetail> lessonPlanPreparationDetails = new LinkedHashSet<>();

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "lesson_plan_evaluation_instruments",
            joinColumns = @JoinColumn(name = "lesson_plan_id"),
            inverseJoinColumns = @JoinColumn(name = "evaluation_instrument_id")
    )
    private Set<EvaluationInstrument> evaluationInstruments = new LinkedHashSet<>();

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "lesson_plan_materials",
            joinColumns = @JoinColumn(name = "lesson_plan_id"),
            inverseJoinColumns = @JoinColumn(name = "material_id")
    )
    private Set<Material> materials = new LinkedHashSet<>();


    @OneToMany(mappedBy = "lessonPlan", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<PedagogicalObservation> pedagogicalObservations = new LinkedHashSet<>();


    // --- RELATIONSHIP HELPERS ---

    // 1. Objetivos de Aprendizaje
    public void addLearningObjective(LearningObjective objective) {
        if (objective != null && this.learningObjectives.add(objective)) {
            objective.setLessonPlan(this);
        }
    }

    // 2. Competencias de la Sesión
    public void addLessonPlanCompetence(LessonPlanCompetence competence) {
        if (competence != null && this.lessonPlanCompetences.add(competence)) {
            competence.setLessonPlan(this);
        }
    }

    // 3. Secuencia Didáctica (Inicio, Desarrollo, Cierre)
    public void addTeachingSequencePart(TeachingSequencePart part) {
        if (part != null && this.teachingSequenceParts.add(part)) {
            part.setLessonPlan(this);
        }
    }

    // 4. Materiales (Many-to-Many bidireccional)
    public void addMaterial(Material material) {
        if (material != null && this.materials.add(material)) {
            material.getLessonPlans().add(this);
        }
    }

    public void removeMaterial(Material material) {
        if (material != null && this.materials.remove(material)) {
            material.getLessonPlans().remove(this);
        }
    }

    // 4. Insturmnetos de evaluación (Many-to-Many bidireccional)
    public void addEvaluationInstrument(EvaluationInstrument evaluationInstrument) {
        if (evaluationInstrument != null && this.evaluationInstruments.add(evaluationInstrument)) {
            evaluationInstrument.getLessonPlans().add(this);
        }
    }

    public void removeEvaluationInstrument(EvaluationInstrument evaluationInstrument) {
        if (evaluationInstrument != null && this.evaluationInstruments.remove(evaluationInstrument)) {
            evaluationInstrument.getLessonPlans().remove(this);
        }
    }
}
