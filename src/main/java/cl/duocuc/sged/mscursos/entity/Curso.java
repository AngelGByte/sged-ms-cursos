package cl.duocuc.sged.mscursos.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Entity
@Table(name = "cursos")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Curso {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(nullable = false, unique = true)
    private String nombre; // "1°A", "2°B", etc.

    @NotBlank
    @Column(nullable = false)
    private String nivel; // "1°", "2°", etc.

    @NotBlank
    @Column(nullable = false)
    private String letra; // "A", "B", "C"

    @NotNull
    @Column(nullable = false)
    private Long docenteJefeId;

    @NotNull
    @Column(nullable = false)
    private Integer anio;

    @Column(nullable = false)
    @Builder.Default
    private Boolean activo = true;
}
