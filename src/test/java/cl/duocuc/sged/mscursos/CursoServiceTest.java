package cl.duocuc.sged.mscursos;

import cl.duocuc.sged.mscursos.entity.Curso;
import cl.duocuc.sged.mscursos.repository.CursoRepository;
import cl.duocuc.sged.mscursos.service.CursoService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CursoServiceTest {

    @Mock
    private CursoRepository cursoRepository;

    @InjectMocks
    private CursoService cursoService;

    private Curso cursoMock;
    private CursoService.CursoRequest requestMock;

    @BeforeEach
    void setUp() {
        cursoMock = Curso.builder()
                .id(1L).nombre("1°A").nivel("1°").letra("A")
                .docenteJefeId(5L).anio(2024).activo(true).build();

        requestMock = new CursoService.CursoRequest();
        requestMock.setNombre("1°A");
        requestMock.setNivel("1°");
        requestMock.setLetra("A");
        requestMock.setDocenteJefeId(5L);
        requestMock.setAnio(2024);
    }

    @Test
    void crear_deberiaGuardarCurso() {
        when(cursoRepository.existsByNombreAndAnio("1°A", 2024)).thenReturn(false);
        when(cursoRepository.save(any(Curso.class))).thenReturn(cursoMock);

        Curso resultado = cursoService.crear(requestMock);

        assertNotNull(resultado);
        assertEquals("1°A", resultado.getNombre());
        verify(cursoRepository).save(any(Curso.class));
    }

    @Test
    void crear_deberiaLanzarExcepcion_siYaExiste() {
        when(cursoRepository.existsByNombreAndAnio("1°A", 2024)).thenReturn(true);

        assertThrows(RuntimeException.class, () -> cursoService.crear(requestMock));
        verify(cursoRepository, never()).save(any());
    }

    @Test
    void listar_deberiaRetornarCursosActivos() {
        when(cursoRepository.findByActivoTrue()).thenReturn(List.of(cursoMock));

        List<Curso> resultado = cursoService.listar();

        assertEquals(1, resultado.size());
        assertTrue(resultado.get(0).getActivo());
    }

    @Test
    void buscarPorId_deberiaRetornarCurso() {
        when(cursoRepository.findById(1L)).thenReturn(Optional.of(cursoMock));

        Curso resultado = cursoService.buscarPorId(1L);

        assertNotNull(resultado);
        assertEquals("1°A", resultado.getNombre());
    }

    @Test
    void desactivar_deberiaPonerActivoEnFalse() {
        when(cursoRepository.findById(1L)).thenReturn(Optional.of(cursoMock));
        when(cursoRepository.save(any())).thenReturn(cursoMock);

        cursoService.desactivar(1L);

        assertFalse(cursoMock.getActivo());
        verify(cursoRepository).save(cursoMock);
    }
}
