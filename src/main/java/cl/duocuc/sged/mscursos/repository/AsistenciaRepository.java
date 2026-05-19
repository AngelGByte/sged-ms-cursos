package cl.duocuc.sged.mscursos.repository;

import cl.duocuc.sged.mscursos.entity.Asistencia;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface AsistenciaRepository extends JpaRepository<Asistencia, Long> {

    List<Asistencia> findByEstudianteId(Long estudianteId);

    List<Asistencia> findByCursoIdAndFecha(Long cursoId, LocalDate fecha);

    List<Asistencia> findByEstudianteIdAndCursoId(Long estudianteId, Long cursoId);

    @Query("SELECT COUNT(a) FROM Asistencia a WHERE a.estudianteId = :estudianteId AND a.estado = 'PRESENTE'")
    Long contarPresencias(Long estudianteId);

    @Query("SELECT COUNT(a) FROM Asistencia a WHERE a.estudianteId = :estudianteId AND a.estado = 'AUSENTE'")
    Long contarAusencias(Long estudianteId);
}
