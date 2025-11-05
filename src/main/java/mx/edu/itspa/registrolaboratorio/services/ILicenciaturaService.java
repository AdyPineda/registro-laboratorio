package mx.edu.itspa.registrolaboratorio.services;

import java.util.List;
import mx.edu.itspa.registrolaboratorio.models.Licenciatura;

public interface ILicenciaturaService {
    List<Licenciatura> todos();
    Licenciatura obtenerPorId(Long id);
    Licenciatura nuevo(Licenciatura licenciatura);
    Licenciatura actualizar(Licenciatura licenciatura);
    void eliminar(Licenciatura licenciatura);
}