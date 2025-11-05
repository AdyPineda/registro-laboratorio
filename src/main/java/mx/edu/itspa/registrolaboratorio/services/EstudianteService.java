package mx.edu.itspa.registrolaboratorio.services;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import mx.edu.itspa.registrolaboratorio.models.Estudiante;
import mx.edu.itspa.registrolaboratorio.repositories.IEstudianteRepository;

/**
 * Servicio que maneja la lógica de negocio para la entidad Estudiante
 * Implementa las operaciones CRUD y actúa como intermediario
 */
@Service
public class EstudianteService implements IEstudianteService {
    
    /** Repositorio inyectado para operaciones de persistencia de estudiantes */
    @Autowired
    private IEstudianteRepository estudianteRepository;

    /**
     * Recupera todos los estudiantes registrados en el sistema
     * @return Lista completa de estudiantes
     */
    @Override
    public List<Estudiante> todos() {
        return estudianteRepository.encuentraTodos(); // Usa método personalizado del repositorio
    }

    /**
     * Busca un estudiante específico por su ID
     * @param id Identificador único del estudiante
     * @return Estudiante encontrado
     * @throws java.util.NoSuchElementException si no existe el estudiante
     */
    @Override
    public Estudiante obtenerPorId(Long id) {
        return estudianteRepository.findById(id).get(); // .get() lanza excepción si no existe
    }

    /**
     * Registra un nuevo estudiante en el sistema
     * @param estudiante Objeto estudiante a persistir
     * @return Estudiante guardado con ID generado
     */
    @Override
    public Estudiante nuevo(Estudiante estudiante) {
       return estudianteRepository.save(estudiante);
    }

    /**
     * Actualiza la información de un estudiante existente
     * @param estudiante Objeto estudiante con datos actualizados
     * @return Estudiante modificado
     */
    @Override
    public Estudiante actualizar(Estudiante estudiante) {
        return estudianteRepository.save(estudiante); // Save funciona para crear y actualizar
    }

    /**
     * Elimina un estudiante del sistema
     * @param estudiante Objeto estudiante a eliminar
     */
    @Override
    public void eliminar(Estudiante estudiante) {
        estudianteRepository.delete(estudiante);
    }
}