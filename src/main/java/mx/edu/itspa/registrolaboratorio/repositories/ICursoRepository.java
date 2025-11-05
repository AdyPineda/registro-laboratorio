package mx.edu.itspa.registrolaboratorio.repositories;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import mx.edu.itspa.registrolaboratorio.models.Curso;

/**
 * Repositorio para operaciones de base de datos con la entidad Curso
 * Extiende JpaRepository para obtener operaciones CRUD básicas automáticamente
 */
@Repository
public interface ICursoRepository extends JpaRepository<Curso, Long> {
    /**
     * Consulta personalizada para obtener un curso por ID sin cargar relaciones
     * Usa constructor específico para evitar el problema de Lazy Loading
     * 
     * @param id Identificador del curso a buscar
     * @return Optional con el curso si existe, sin relaciones cargadas
     */
    @Query("SELECT NEW mx.edu.itspa.registrolaboratorio.models.Curso" +
           "(c.id, c.nombre, c.creditos, c.unidades) " +
           "FROM Curso c WHERE c.id = :id")
    public Optional<Curso> encuentraPorId(@Param("id") Long id);
}