package com.taller.gestionaprendizaje.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.LinkedHashSet;
import java.util.Set;

@Entity
@Table(
        name = "materials",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "unique_material_name",
                        columnNames = {"name"}
                )
        }
)
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
public class Material extends BaseEntity {

    @NotBlank(message = "Material name is required")
    @Size(min = 2, max = 100, message = "Name must be between 2 and 100 characters")
    @Column(nullable = false, length = 100)
    private String name;

    @Size(max = 50, message = "Category name is too long")
    @Column(length = 50)
    private String category;

    @Builder.Default
    @ManyToMany(mappedBy = "materials")
    private Set<LessonPlan> lessonPlans = new LinkedHashSet<>();
}
