package com.taller.gestionaprendizaje.entities;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.LinkedHashSet;
import java.util.Set;

@Entity
@Table(
        name = "evaluation_instruments",
        uniqueConstraints = {
        @UniqueConstraint(
                name = "unique_instrument_name",
                columnNames = {"name"}
        )
        }
)
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
public class EvaluationInstrument extends BaseEntity
{
    @Column(nullable = false)
    private String name;

    @Builder.Default
    @ManyToMany(mappedBy = "evaluationInstruments")
    private Set<LessonPlan> lessonPlans = new LinkedHashSet<>();
}
