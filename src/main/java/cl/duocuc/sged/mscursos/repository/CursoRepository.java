package cl.duocuc.sged.mscursos.repository;

import cl.duocuc.sged.mscursos.entity.Curso;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CursoRepository extends JpaRepository<Curso, Long> {
    List<Curso> findByActivoTrue();
    List<Curso> findByAnio(Integer anio);
    Optional<Curso> findByNombre(String nombre);
    boolean existsByNombreAndAnio(String nombre, Integer anio);
}
