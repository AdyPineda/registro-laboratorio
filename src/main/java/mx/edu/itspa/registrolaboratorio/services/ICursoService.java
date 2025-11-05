package mx.edu.itspa.registrolaboratorio.services;

import java.util.List;
import mx.edu.itspa.registrolaboratorio.models.Curso;

public interface ICursoService {
    List<Curso> todos();
    Curso obtenerPorId(Long id);
    Curso nuevo(Curso curso);
    Curso actualizar(Curso curso);
    void eliminar(Curso curso);
}
