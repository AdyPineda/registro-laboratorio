package mx.edu.itspa.registrolaboratorio.models;

import java.util.Set;
import com.fasterxml.jackson.annotation.JsonView;
import jakarta.persistence.*;
import mx.edu.itspa.registrolaboratorio.commons.Views;

/**
 * Entidad que representa una Licenciatura en el sistema
 * Mapea la tabla 'licenciatura' en la base de datos
 */
@Entity
@Table(name = "licenciatura")
public class Licenciatura {
    
    // ==================== ATRIBUTOS PRINCIPALES ====================
    
    /** Identificador único de la licenciatura (clave primaria) */
    @JsonView(Views.Public.class)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Nombre oficial de la licenciatura */
    @JsonView(Views.Public.class)
    private String nombre;

    /** Área de especialización o enfoque de la licenciatura */
    @JsonView(Views.Public.class)
    private String especialidad;

    // ==================== RELACIONES JPA ====================
    
    /** Cursos que pertenecen a esta licenciatura (Relación One-to-Many) */
    @JsonView(Views.Private.class)  // No se muestra en vistas públicas
    @OneToMany(mappedBy = "licenciatura")
    private Set<Curso> cursos;

    // ==================== CONSTRUCTORES ====================
    
    /** Constructor por defecto requerido por JPA */
    public Licenciatura() {
    }

    /** Constructor básico para creación rápida */
    public Licenciatura(Long id, String nombre, String especialidad) {
        this.id = id;
        this.nombre = nombre;
        this.especialidad = especialidad;
    }

    /** Constructor completo con cursos asociados */
    public Licenciatura(Long id, String nombre, String especialidad, Set<Curso> cursos) {
        this.id = id;
        this.nombre = nombre;
        this.especialidad = especialidad;
        this.cursos = cursos;
    }

    // ==================== GETTERS Y SETTERS ====================
    
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public Set<Curso> getCursos() {
        return cursos;
    }

    public void setCursos(Set<Curso> cursos) {
        this.cursos = cursos;
    }
}