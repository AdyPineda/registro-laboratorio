package mx.edu.itspa.registrolaboratorio.services;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import mx.edu.itspa.registrolaboratorio.models.Licenciatura;
import mx.edu.itspa.registrolaboratorio.repositories.ILicenciaturaRepository;

/**
 * Servicio que maneja la lógica de negocio para la entidad Licenciatura
 * Implementa operaciones CRUD y sirve como capa intermedia entre controlador y repositorio
 */
@Service
public class LicenciaturaService implements ILicenciaturaService {
    
    /** Repositorio inyectado para operaciones de persistencia de licenciaturas */
    @Autowired
    private ILicenciaturaRepository licenciaturaRepository;

    /**
     * Obtiene todas las licenciaturas registradas en el sistema
     * @return Lista completa de licenciaturas
     */
    @Override
    public List<Licenciatura> todos() {
        return licenciaturaRepository.findAll(); // Usa el método por defecto de JpaRepository
    }

    /**
     * Busca una licenciatura específica por su ID
     * @param id Identificador único de la licenciatura
     * @return Licenciatura encontrada
     * @throws java.util.NoSuchElementException si no existe la licenciatura
     */
    @Override
    public Licenciatura obtenerPorId(Long id) {
        return licenciaturaRepository.findById(id).get(); // .get() lanza excepción si no existe
    }

    /**
     * Registra una nueva licenciatura en el sistema
     * @param licenciatura Objeto licenciatura a persistir
     * @return Licenciatura guardada con ID generado
     */
    @Override
    public Licenciatura nuevo(Licenciatura licenciatura) {
        return licenciaturaRepository.save(licenciatura);
    }

    /**
     * Actualiza la información de una licenciatura existente
     * @param licenciatura Objeto licenciatura con datos actualizados
     * @return Licenciatura modificada
     */
    @Override
    public Licenciatura actualizar(Licenciatura licenciatura) {
        return licenciaturaRepository.save(licenciatura); // Save funciona para crear y actualizar
    }

    /**
     * Elimina una licenciatura del sistema
     * IMPORTANTE: Validar que no tenga cursos asociados antes de llamar este método
     * @param licenciatura Objeto licenciatura a eliminar
     */
    @Override
    public void eliminar(Licenciatura licenciatura) {
        licenciaturaRepository.delete(licenciatura);
    }
}