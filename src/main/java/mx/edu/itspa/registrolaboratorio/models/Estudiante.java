package mx.edu.itspa.registrolaboratorio.models;
import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.*;

/**
 * Entidad que representa un Estudiante en el sistema
 * Mapea la tabla 'estudiante' en la base de datos
 */
@Entity
@Table(name="estudiante")
public class Estudiante {
    
    // ==================== ATRIBUTOS PRINCIPALES ====================
    
    /** Identificador único del estudiante (clave primaria) */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Nombre completo del estudiante */
    private String nombre;

    /** Semestre actual en el que se encuentra el estudiante (1-12) */
    private Integer semestre;

    /** Correo electrónico institucional del estudiante */
    private String email;

    // ==================== RELACIONES JPA ====================
    
    /** Cursos en los que está inscrito el estudiante (Relación Many-to-Many) */
    @ManyToMany
    @JoinTable(
        name = "cursos_estudiantes",           // Tabla intermedia
        joinColumns = @JoinColumn(name = "estudiante_id"),        // Clave foránea de Estudiante
        inverseJoinColumns = @JoinColumn(name = "curso_id")       // Clave foránea de Curso
    )
    private Set<Curso> cursos = new HashSet<>();

    // ==================== CONSTRUCTORES ====================
    
    /** Constructor por defecto requerido por JPA */
    public Estudiante() {}

    /** Constructor básico para creación rápida */
    public Estudiante(Long id, String nombre, Integer semestre, String email) {
        this.id = id;
        this.nombre = nombre;
        this.semestre = semestre;
        this.email = email;
    }

    /** Constructor completo con cursos inscritos */
    public Estudiante(Long id, String nombre, Integer semestre, String email, Set<Curso> cursos) {
        this.id = id;
        this.nombre = nombre;
        this.semestre = semestre;
        this.email = email;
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
    public Integer getSemestre() {
        return semestre;
    }
    public void setSemestre(Integer semestre) {
        this.semestre = semestre;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public Set<Curso> getCursos() {
        return cursos;
    }
    public void setCursos(Set<Curso> cursos) {
        this.cursos = cursos;
    }
}