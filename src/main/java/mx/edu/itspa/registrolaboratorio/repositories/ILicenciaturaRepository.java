package mx.edu.itspa.registrolaboratorio.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import mx.edu.itspa.registrolaboratorio.models.Licenciatura;

/**
 * Repositorio para operaciones de base de datos con la entidad Licenciatura
 * Utiliza los métodos CRUD automáticos proporcionados por JpaRepository
 */
@Repository
public interface ILicenciaturaRepository extends JpaRepository<Licenciatura, Long> {
}