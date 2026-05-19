package cl.duocuc.sged.mscursos.service;

import cl.duocuc.sged.mscursos.entity.Asistencia;
import cl.duocuc.sged.mscursos.repository.AsistenciaRepository;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class AsistenciaService {

    @Autowired
    private AsistenciaRepository asistenciaRepository;

    @Data
    public static class AsistenciaRequest {
        private Long estudianteId;
        private Long cursoId;
        private LocalDate fecha;
        private Asistencia.EstadoAsistencia estado;
        private String justificacion;
    }

    @Data
    public static class ResumenAsistencia {
        private Long estudianteId;
        private Long presencias;
        private Long ausencias;
        private Double porcentajeAsistencia;

        public ResumenAsistencia(Long estudianteId, Long presencias, Long ausencias) {
            this.estudianteId = estudianteId;
            this.presencias = presencias;
            this.ausencias = ausencias;
            long total = presencias + ausencias;
            this.porcentajeAsistencia = total > 0
                ? Math.round((presencias * 100.0 / total) * 10.0) / 10.0
                : 0.0;
        }
    }

    public Asistencia registrar(AsistenciaRequest req) {
        Asistencia asistencia = Asistencia.builder()
                .estudianteId(req.getEstudianteId())
                .cursoId(req.getCursoId())
                .fecha(req.getFecha())
                .estado(req.getEstado())
                .justificacion(req.getJustificacion())
                .build();
        return asistenciaRepository.save(asistencia);
    }

    public List<Asistencia> listarPorCursoYFecha(Long cursoId, LocalDate fecha) {
        return asistenciaRepository.findByCursoIdAndFecha(cursoId, fecha);
    }

    public List<Asistencia> listarPorEstudiante(Long estudianteId) {
        return asistenciaRepository.findByEstudianteId(estudianteId);
    }

    public ResumenAsistencia resumenPorEstudiante(Long estudianteId) {
        Long presencias = asistenciaRepository.contarPresencias(estudianteId);
        Long ausencias = asistenciaRepository.contarAusencias(estudianteId);
        return new ResumenAsistencia(estudianteId, presencias, ausencias);
    }
}
