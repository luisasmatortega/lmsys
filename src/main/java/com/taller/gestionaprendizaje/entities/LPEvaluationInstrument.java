package com.taller.gestionaprendizaje.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(
        name = "lesson_plan_evaluation_instruments",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "unique_lesson_plan_evaluation_instrument",
                        columnNames = {"lesson_plan_id", "evaluation_instrument_id"}
                )
        }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LPEvaluationInstrument extends BaseEntity{

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "lesson_plan_id", nullable = false)
    private LessonPlan lessonPlan;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "evaluation_instrument_id", nullable = false)
    private EvaluationInstrument evaluationInstrument;

    @Column(name = "is_selected", nullable = false)
    private Boolean selected = false;

}
