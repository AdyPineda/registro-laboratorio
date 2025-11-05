package mx.edu.itspa.registrolaboratorio.models;
import java.util.HashSet;
import java.util.Set;

import com.fasterxml.jackson.annotation.JsonView;

import jakarta.persistence.*;
import mx.edu.itspa.registrolaboratorio.commons.Views;

/**
 * Entidad que representa un Curso en el sistema
 * Mapea la tabla 'cursos' en la base de datos
 */
@Entity
@Table(name="cursos")
public class Curso {
    
    // ==================== ATRIBUTOS PRINCIPALES ====================
    
    /** Identificador único del curso (clave primaria) */
    @JsonView(Views.Public.class)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id")
    private Long id;

    /** Nombre descriptivo del curso */
    @JsonView(Views.Public.class)
    @Column(name="nombre")
    private String nombre;

    /** Número de créditos académicos del curso */
    @JsonView(Views.Public.class)
    @Column(name="creditos")
    private Integer creditos;

    /** Número de unidades temáticas del curso */
    @JsonView(Views.Public.class)
    @Column(name="unidades")
    private Integer unidades;

    // ==================== RELACIONES JPA ====================
    
    /** Licenciatura a la que pertenece este curso (Relación Many-to-One) */
    @JsonView(Views.Public.class)
    @ManyToOne
    @JoinColumn(name="licenciatura_id")
    private Licenciatura licenciatura;

    /** Estudiantes inscritos en este curso (Relación Many-to-Many) */
    @JsonView(Views.Private.class)  // No se muestra en vistas públicas
    @ManyToMany(mappedBy = "cursos")
    private Set<Estudiante> estudiantes = new HashSet<>();

    // ==================== CONSTRUCTORES ====================
    
    /** Constructor por defecto requerido por JPA */
    public Curso() {}
    
    /** Constructor básico para creación rápida */
    public Curso(Long id, String nombre, Integer creditos, Integer unidades) {
        this.id = id;
        this.nombre = nombre;
        this.creditos = creditos;
        this.unidades = unidades;
    }

    /** Constructor con licenciatura asociada */
    public Curso(Long id, String nombre, Integer creditos, Integer unidades, Licenciatura licenciatura) {
        this.id = id;
        this.nombre = nombre;
        this.creditos = creditos;
        this.unidades = unidades;
        this.licenciatura = licenciatura;
    }
    
    /** Constructor completo con todos los atributos */
    public Curso(Long id, String nombre, Integer creditos, Integer unidades, Licenciatura licenciatura,
            Set<Estudiante> estudiantes) {
        this.id = id;
        this.nombre = nombre;
        this.creditos = creditos;
        this.unidades = unidades;
        this.licenciatura = licenciatura;
        this.estudiantes = estudiantes;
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
    public Integer getCreditos() {
        return creditos;
    }
    public void setCreditos(Integer creditos) {
        this.creditos = creditos;
    }
    public Integer getUnidades() {
        return unidades;
    }
    public void setUnidades(Integer unidades) {
        this.unidades = unidades;
    }
    public Licenciatura getLicenciatura() {
        return licenciatura;
    }
    public void setLicenciatura(Licenciatura licenciatura) {
        this.licenciatura = licenciatura;
    }
    public Set<Estudiante> getEstudiantes() {
        return estudiantes;
    }
    public void setEstudiantes(Set<Estudiante> estudiantes) {
        this.estudiantes = estudiantes;
    }
}