package mx.edu.itspa.registrolaboratorio.restcontrollers;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import com.fasterxml.jackson.annotation.JsonView;
import mx.edu.itspa.registrolaboratorio.commons.Views;
import mx.edu.itspa.registrolaboratorio.models.Curso;
import mx.edu.itspa.registrolaboratorio.models.Licenciatura;
import mx.edu.itspa.registrolaboratorio.services.ICursoService;
import mx.edu.itspa.registrolaboratorio.services.ILicenciaturaService;

/**
 * Controlador REST para operaciones API de Cursos
 */
@CrossOrigin(methods = { org.springframework.web.bind.annotation.RequestMethod.GET,
        org.springframework.web.bind.annotation.RequestMethod.POST,
        org.springframework.web.bind.annotation.RequestMethod.PUT })
@RestController
public class CursoRestController {
    
    @Autowired
    private ICursoService cursoService;

    @Autowired
    private ILicenciaturaService licenciaturaService;

    /** Obtiene todos los cursos (vista pública) */
    @GetMapping("/api/cursos/all")
    @JsonView(Views.Public.class)
    public List<Curso> obtenerCursos() {
        return cursoService.todos();
    }

    /** Obtiene un curso por ID (vista pública) */
    @GetMapping("/api/cursos/{id}")
    @JsonView(Views.Public.class)
    public Curso obtenerPorId(@PathVariable Long id) {
        return cursoService.obtenerPorId(id);
    }

    /** Crea un nuevo curso */
    @PostMapping("/api/cursos/save")
    @JsonView(Views.Public.class)
    public Curso guardarCurso(@RequestBody Curso curso) {
        // Carga la licenciatura completa antes de guardar
        Licenciatura licenciatura = licenciaturaService.obtenerPorId(curso.getLicenciatura().getId());
        curso.setLicenciatura(licenciatura);
        return cursoService.nuevo(curso);
    }
    
    /** Actualiza un curso existente */
    @PutMapping("api/cursos/update")
    @JsonView(Views.Public.class)
    public Curso actualizarCurso(@RequestBody Curso curso) {
        // Carga la licenciatura completa antes de actualizar
        Licenciatura licenciatura = licenciaturaService.obtenerPorId(curso.getLicenciatura().getId());
        curso.setLicenciatura(licenciatura);
        return cursoService.actualizar(curso);
    }
}