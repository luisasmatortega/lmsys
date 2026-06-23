package com.taller.gestionaprendizaje.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.LinkedHashSet;
import java.util.Set;

@Entity
@Table(
        name = "school_contexts",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "unique_school_teacher_context",
                        columnNames = {"ugel", "educational_institution", "teacher"}
                )
        }
)
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
public class SchoolContext extends BaseEntity{
    @NotNull(message = "El número de UGEL es obligatorio")
    @Min(value = 1, message = "La UGEL debe ser como mínimo 1")
    @Max(value = 8, message = "La UGEL no puede ser mayor a 8")
    @Column(nullable = false)
    private Short ugel;

    @NotBlank(message = "El nombre de la Institución Educativa es obligatorio")
    @Size(max = 255, message = "El nombre de la institución es demasiado largo")
    @Column(name = "educational_institution", nullable = false)
    private String educationalInstitution;

    @NotBlank(message = "El nombre del director/a es obligatorio")
    @Size(max = 255, message = "El nombre del director es demasiado largo")
    @Column(nullable = false)
    private String headteacher;

    @NotBlank(message = "El nombre del docente es obligatorio")
    @Size(max = 255, message = "El nombre del docente es demasiado largo")
    @Column(nullable = false)
    private String teacher;

    @Builder.Default
    @OneToMany(mappedBy = "schoolContext")
    private Set<LessonPlan> lessonPlans = new LinkedHashSet<>();

    public void addLessonPlan(LessonPlan lessonPlan){
        if(lessonPlan != null && this.lessonPlans.add(lessonPlan)){
            lessonPlan.setSchoolContext(this);
        }
    }
    public void removeLessonPlan(LessonPlan lessonPlan){
        if (lessonPlan != null && this.lessonPlans.remove(lessonPlan)){
            lessonPlan.setSchoolContext(null);
        }
    }
}
