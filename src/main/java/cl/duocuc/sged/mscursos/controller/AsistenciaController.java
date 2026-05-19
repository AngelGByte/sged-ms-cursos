package cl.duocuc.sged.mscursos.controller;

import cl.duocuc.sged.mscursos.entity.Asistencia;
import cl.duocuc.sged.mscursos.service.AsistenciaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/asistencias")
@Tag(name = "Asistencia", description = "Registro de asistencia diaria por curso")
@SecurityRequirement(name = "Bearer Authentication")
@CrossOrigin(origins = "*")
public class AsistenciaController {

    @Autowired
    private AsistenciaService asistenciaService;

    @PostMapping
    @Operation(summary = "Registrar asistencia")
    public ResponseEntity<Asistencia> registrar(@RequestBody AsistenciaService.AsistenciaRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(asistenciaService.registrar(request));
    }

    @GetMapping("/curso/{cursoId}/fecha/{fecha}")
    @Operation(summary = "Listar asistencia de curso por fecha")
    public ResponseEntity<List<Asistencia>> listarPorCursoYFecha(
            @PathVariable Long cursoId,
            @PathVariable String fecha) {
        return ResponseEntity.ok(asistenciaService.listarPorCursoYFecha(cursoId, LocalDate.parse(fecha)));
    }

    @GetMapping("/estudiante/{estudianteId}")
    @Operation(summary = "Listar asistencia de un estudiante")
    public ResponseEntity<List<Asistencia>> listarPorEstudiante(@PathVariable Long estudianteId) {
        return ResponseEntity.ok(asistenciaService.listarPorEstudiante(estudianteId));
    }

    @GetMapping("/resumen/{estudianteId}")
    @Operation(summary = "Resumen de asistencia del estudiante")
    public ResponseEntity<AsistenciaService.ResumenAsistencia> resumen(@PathVariable Long estudianteId) {
        return ResponseEntity.ok(asistenciaService.resumenPorEstudiante(estudianteId));
    }
}
