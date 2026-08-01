package com.taller.gestionaprendizaje.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(
        name = "lesson_plan_materials",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "unique_lesson_plan_material",
                        columnNames = {"lesson_plan_id", "material_id"}
                )
        }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LPMaterial extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "lesson_plan_id", nullable = false)
    private LessonPlan lessonPlan;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "material_id", nullable = false)
    private Material material;

    @Column(name = "is_selected", nullable = false)
    private Boolean selected = false;

    @Column(name = "quantity")
    private Short quantity;

    @Column(name = "notes")
    private String notes;
}
