package cl.duocuc.sged.mscursos.service;

import cl.duocuc.sged.mscursos.entity.Curso;
import cl.duocuc.sged.mscursos.repository.CursoRepository;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CursoService {

    @Autowired
    private CursoRepository cursoRepository;

    @Data
    public static class CursoRequest {
        private String nombre;
        private String nivel;
        private String letra;
        private Long docenteJefeId;
        private Integer anio;
    }

    public Curso crear(CursoRequest req) {
        if (cursoRepository.existsByNombreAndAnio(req.getNombre(), req.getAnio())) {
            throw new RuntimeException("Ya existe el curso " + req.getNombre() + " para el año " + req.getAnio());
        }
        Curso curso = Curso.builder()
                .nombre(req.getNombre())
                .nivel(req.getNivel())
                .letra(req.getLetra())
                .docenteJefeId(req.getDocenteJefeId())
                .anio(req.getAnio())
                .activo(true)
                .build();
        return cursoRepository.save(curso);
    }

    public List<Curso> listar() {
        return cursoRepository.findByActivoTrue();
    }

    public Curso buscarPorId(Long id) {
        return cursoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Curso no encontrado: " + id));
    }

    public List<Curso> listarPorAnio(Integer anio) {
        return cursoRepository.findByAnio(anio);
    }

    public Curso actualizar(Long id, CursoRequest req) {
        Curso curso = buscarPorId(id);
        curso.setNombre(req.getNombre());
        curso.setNivel(req.getNivel());
        curso.setLetra(req.getLetra());
        curso.setDocenteJefeId(req.getDocenteJefeId());
        return cursoRepository.save(curso);
    }

    public void desactivar(Long id) {
        Curso curso = buscarPorId(id);
        curso.setActivo(false);
        cursoRepository.save(curso);
    }
}
