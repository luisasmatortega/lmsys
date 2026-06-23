package com.taller.gestionaprendizaje.entities;

import com.taller.gestionaprendizaje.enums.CompetenceDetailType;
import com.taller.gestionaprendizaje.enums.CompetenceType;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;


@Entity
@Table(name = "competence_instance_details")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class CompetenceInstanceDetail extends BaseEntity{
    @NotNull(message = "El tipo de detalle (Desempeño/Criterio) es obligatorio")
    @Enumerated(EnumType.STRING)
    @Column(name = "competence_detail_type")
    private CompetenceDetailType competenceDetailType;

    @NotBlank(message = "La descripción no puede estar vacía")
    @Column(columnDefinition = "TEXT", nullable = false)
    private String description;


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "lp_competence_id")
    private LessonPlanCompetence lessonPlanCompetence;
}
