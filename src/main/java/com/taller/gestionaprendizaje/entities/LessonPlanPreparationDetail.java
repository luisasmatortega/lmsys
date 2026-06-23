package com.taller.gestionaprendizaje.entities;


import com.taller.gestionaprendizaje.enums.PreparationDetailType;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "lesson_plan_preparation_details")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class LessonPlanPreparationDetail extends BaseEntity
{
    @NotNull(message = "El tipo de detalle de preparación es obligatorio")
    @Enumerated(EnumType.STRING)
    @Column(name = "preparation_detail_type")
    private PreparationDetailType preparationDetailType;

    @NotBlank(message = "El contenido del detalle de preparación no puede estar vacío")
    @Column(columnDefinition = "TEXT")
    private String content;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "lesson_plan_id")
    private LessonPlan lessonPlan;


}
