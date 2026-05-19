package cl.duocuc.sged.mscursos.controller;

import cl.duocuc.sged.mscursos.entity.Curso;
import cl.duocuc.sged.mscursos.service.CursoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cursos")
@Tag(name = "Cursos", description = "Gestión de cursos del colegio")
@SecurityRequirement(name = "Bearer Authentication")
@CrossOrigin(origins = "*")
public class CursoController {

    @Autowired
    private CursoService cursoService;

    @PostMapping
    @Operation(summary = "Crear curso")
    public ResponseEntity<Curso> crear(@RequestBody CursoService.CursoRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(cursoService.crear(request));
    }

    @GetMapping
    @Operation(summary = "Listar cursos activos")
    public ResponseEntity<List<Curso>> listar() {
        return ResponseEntity.ok(cursoService.listar());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar curso por ID")
    public ResponseEntity<Curso> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(cursoService.buscarPorId(id));
    }

    @GetMapping("/anio/{anio}")
    @Operation(summary = "Listar cursos por año")
    public ResponseEntity<List<Curso>> listarPorAnio(@PathVariable Integer anio) {
        return ResponseEntity.ok(cursoService.listarPorAnio(anio));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar curso")
    public ResponseEntity<Curso> actualizar(@PathVariable Long id, @RequestBody CursoService.CursoRequest request) {
        return ResponseEntity.ok(cursoService.actualizar(id, request));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Desactivar curso")
    public ResponseEntity<Void> desactivar(@PathVariable Long id) {
        cursoService.desactivar(id);
        return ResponseEntity.noContent().build();
    }
}
