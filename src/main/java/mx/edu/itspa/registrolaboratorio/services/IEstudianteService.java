package mx.edu.itspa.registrolaboratorio.services;

import java.util.List;
import mx.edu.itspa.registrolaboratorio.models.Estudiante;

public interface IEstudianteService {
    List<Estudiante> todos();
    Estudiante obtenerPorId(Long id);
    Estudiante nuevo(Estudiante curso);
    Estudiante actualizar(Estudiante curso);
    void eliminar(Estudiante curso);
}
