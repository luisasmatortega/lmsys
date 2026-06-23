package com.taller.gestionaprendizaje.entities;

import com.taller.gestionaprendizaje.enums.TeachingSequencePartType;
import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.LinkedHashSet;
import java.util.Set;

@Entity
@Table(
        name = "teaching_sequence_parts",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "unique_sequence_part_per_lesson_plan",
                        columnNames = {"lesson_plan_id", "teaching_sequence_part_type"}
                )
        }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class TeachingSequencePart extends BaseEntity{
    @NotNull(message = "Part type is required (INICIO, DESARROLLO, CIERRE)")
    @Enumerated(EnumType.STRING)
    @Column(name = "teaching_sequence_part_type", nullable = false)
    private TeachingSequencePartType teachingSequencePartType;

    @Min(value = 1)
    @Column(name = "sort_order")
    private Short sortOrder;

    @NotNull(message = "Duration is required")
    @Min(value = 1)
    @Max(value = 90)
    @Column(name = "duration_minutes")
    private Short durationMinutes;

    @Column(name = "teaching_sequence_content", columnDefinition = "TEXT")
    private String teachingSequenceContent;

    @NotNull(message = "Part must be linked to a Lesson Plan")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "lesson_plan_id")
    private LessonPlan lessonPlan;

    @Builder.Default
    @OneToMany(mappedBy = "teachingSequencePart", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("sort_order ASC")
    private Set<TeachingSequenceImage> teachingSequenceImages = new LinkedHashSet<>();

    // Helper methods for relationship with images
    public void addImage(TeachingSequenceImage image) {
        if (image != null && this.teachingSequenceImages.add(image)) {
            image.setTeachingSequencePart(this);
        }
    }

    public void removeImage(TeachingSequenceImage image) {
        if (image != null && this.teachingSequenceImages.remove(image)) {
            image.setTeachingSequencePart(null);
        }
    }
}
