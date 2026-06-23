package com.taller.gestionaprendizaje.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.LinkedHashSet;
import java.util.Set;

@Entity
@Table(name = "approaches")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
public class Approach extends BaseEntity{
    @NotBlank(message = "La descripción del enfoque es obligatoria")
    @Column(nullable = false, columnDefinition = "TEXT")
    private String description;

    @NotBlank(message = "Los valores del enfoque son obligatorios")
    @Column(name = "approach_values", nullable = false, columnDefinition = "TEXT")
    private String approachValues;

    @NotBlank(message = "El comportamiento observable es obligatorio")
    @Column(name = "observable_behaviour", nullable = false, columnDefinition = "TEXT")
    private String observableBehaviour;

//    @Builder.Default
//    @OneToMany(mappedBy = "approach")
//    private Set<LessonPlan> lessonPlans = new LinkedHashSet<>();
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "lesson_plan_id")
    private LessonPlan lessonPlan;
}
