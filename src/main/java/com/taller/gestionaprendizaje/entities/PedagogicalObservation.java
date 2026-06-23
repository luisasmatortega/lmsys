package com.taller.gestionaprendizaje.entities;

import com.taller.gestionaprendizaje.enums.ObservationType;
import jakarta.persistence.*;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "pedagogical_observations")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class PedagogicalObservation extends BaseEntity {

    @NotNull(message = "The observation type is required")
    @Enumerated(EnumType.STRING)
    @Column(name = "observation_type", nullable = false)
    private ObservationType observationType;

    @NotBlank(message = "The label cannot be empty")
    @Size(max = 255, message = "The label is too long")
    @Column(nullable = false)
    private String label;

    @Column(columnDefinition = "TEXT")
    private String content;

    @NotNull(message = "La observación debe estar vinculada a una sesión de clase")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "lesson_plan_id")
    LessonPlan lessonPlan;
}
