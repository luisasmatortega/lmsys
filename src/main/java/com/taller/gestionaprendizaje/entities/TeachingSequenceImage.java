package com.taller.gestionaprendizaje.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "teaching_sequence_images")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class TeachingSequenceImage extends BaseEntity{

    @NotBlank(message = "La ruta del archivo es obligatoria")
    @Column(name = "file_path", nullable = false)
    private String filePath;

    @Column(columnDefinition = "TEXT")
    private String caption;

    @Min(value = 0)
    @Column(name = "sort_order")
    private Short sortOrder;

    @NotNull(message = "La imagen debe estar vinculada a una parte de la secuencia")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "part_id")
    private TeachingSequencePart teachingSequencePart;
}
