package mx.edu.itspa.registrolaboratorio.services;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import mx.edu.itspa.registrolaboratorio.models.Curso;
import mx.edu.itspa.registrolaboratorio.repositories.ICursoRepository;

/**
 * Servicio que contiene la lógica de negocio para la entidad Curso
 * Actúa como intermediario entre el Controlador y el Repositorio
 */
@Service
public class CursoService implements ICursoService {
    
    /** Inyección del repositorio para operaciones de persistencia */
    @Autowired
    private ICursoRepository cursoRepository;

    /**
     * Obtiene todos los cursos registrados en el sistema
     * @return Lista completa de cursos
     */
    @Override
    public List<Curso> todos() {
        return cursoRepository.findAll();
    }

    /**
     * Busca un curso por su identificador único
     * @param id Identificador del curso a buscar
     * @return Curso encontrado
     * @throws NoSuchElementException si no existe el curso
     */
    @Override
    public Curso obtenerPorId(Long id) {
        return cursoRepository.findById(id).get(); // .get() lanza excepción si no existe
    }

    /**
     * Crea un nuevo curso en el sistema
     * @param curso Objeto curso a persistir
     * @return Curso guardado con ID generado
     */
    @Override
    public Curso nuevo(Curso curso) {
       return cursoRepository.save(curso);
    }

    /**
     * Actualiza la información de un curso existente
     * @param curso Objeto curso con los datos actualizados
     * @return Curso actualizado
     */
    @Override
    public Curso actualizar(Curso curso) {
        return cursoRepository.save(curso); // Save funciona para crear y actualizar
    }

    /**
     * Elimina un curso del sistema
     * @param curso Objeto curso a eliminar
     */
    @Override
    public void eliminar(Curso curso) {
        cursoRepository.delete(curso);
    }
}