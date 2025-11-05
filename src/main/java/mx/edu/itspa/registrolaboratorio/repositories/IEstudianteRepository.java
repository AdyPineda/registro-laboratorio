package mx.edu.itspa.registrolaboratorio.repositories;

import java.util.List;
//import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
//import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import mx.edu.itspa.registrolaboratorio.models.Estudiante;

/**
 * Repositorio para operaciones de base de datos con la entidad Estudiante
 * Extiende JpaRepository para operaciones CRUD automáticas
 */
@Repository
public interface IEstudianteRepository extends JpaRepository<Estudiante, Long> {
    /**
     * Consulta personalizada equivalente a findAll()
     * Devuelve todos los estudiantes registrados en el sistema
     * 
     * @return Lista completa de estudiantes
     */
    @Query("SELECT (e) FROM Estudiante e")
    public List<Estudiante> encuentraTodos();
}