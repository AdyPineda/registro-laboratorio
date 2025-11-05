package mx.edu.itspa.registrolaboratorio.controllers;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import mx.edu.itspa.registrolaboratorio.models.Curso;
import mx.edu.itspa.registrolaboratorio.models.Estudiante;
import mx.edu.itspa.registrolaboratorio.models.Licenciatura;
import mx.edu.itspa.registrolaboratorio.services.CursoService;
import mx.edu.itspa.registrolaboratorio.services.EstudianteService;
import mx.edu.itspa.registrolaboratorio.services.LicenciaturaService;

/**
 * Controlador principal que maneja todas las rutas de la aplicación
 * Gestiona las operaciones CRUD para Cursos, Estudiantes y Licenciaturas
 */
@Controller
public class HomeController {

    @Autowired
    private CursoService cursoService;

    @Autowired
    private EstudianteService estudianteService;

    @Autowired
    private LicenciaturaService licenciaturaService;

    /**
     * Página de inicio del sistema
     */
    @GetMapping("/home")
    public String init(Model model){
        List<Curso> cursos = cursoService.todos();
        model.addAttribute("cursos", cursos);
        model.addAttribute("pageTitle", "Registro de Laboratorio");
        return "index";
    }

    // ====================== SECCIÓN CURSOS ======================
    
    /**
     * Lista todos los cursos disponibles
     */
    @GetMapping("/cursos")
    public String goCursos(Model model){
        List<Curso> cursos = cursoService.todos();
        model.addAttribute("cursos", cursos);
        model.addAttribute("pageTitle", "Lista de Cursos");
        return "/cursos/index";
    }

    /**
     * Muestra formulario para crear nuevo curso
     * Incluye lista de licenciaturas para asignación
     */
    @GetMapping("/cursos/nuevo")
    public String nuevoCurso(Model model){
        List<Licenciatura> licenciaturas = licenciaturaService.todos();
        model.addAttribute("curso", new Curso());
        model.addAttribute("licenciaturas", licenciaturas);
        model.addAttribute("pageTitle", "Nuevo Curso");
        return "/cursos/form";
    }

    /**
     * Procesa el guardado de un curso (crear o actualizar)
     */
    @PostMapping("/cursos/guardar")
    public String guardarCurso(Model model, @ModelAttribute Curso curso){
        cursoService.nuevo(curso);
        return "redirect:/cursos";
    }

    /**
     * Muestra formulario para editar curso existente
     * @param id ID del curso a editar
     */
    @GetMapping("/cursos/actualizar")
    public String editarCursos(Model model, @RequestParam Long id){
        Curso curso = cursoService.obtenerPorId(id);
        List<Licenciatura> licenciaturas = licenciaturaService.todos();
        model.addAttribute("curso", curso);
        model.addAttribute("licenciaturas", licenciaturas);
        model.addAttribute("pageTitle", "Editar Curso");
        return "/cursos/form";
    }

    /**
     * Elimina un curso por ID
     */
    @GetMapping("/cursos/borrar")
    public String borrarCurso(@RequestParam Long id) {
        Curso curso = cursoService.obtenerPorId(id);
        cursoService.eliminar(curso);
        return "redirect:/cursos";
    }

    // ====================== SECCIÓN ESTUDIANTES ======================
    
    /**
     * Lista todos los estudiantes registrados
     */
    @GetMapping("/estudiantes")
    public String goEstudiantes(Model model){
        List<Estudiante> estudiantes = estudianteService.todos();
        model.addAttribute("estudiantes", estudiantes);
        model.addAttribute("pageTitle", "Lista de Estudiantes");
        return "/estudiantes/index";
    }

    /**
     * Muestra formulario para registrar nuevo estudiante
     */
    @GetMapping("/estudiantes/nuevo")
    public String nuevoEstudiante(Model model){
        model.addAttribute("estudiante", new Estudiante());
        model.addAttribute("pageTitle", "Nuevo Estudiante");
        return "/estudiantes/form";
    }

    /**
     * Procesa el guardado de un estudiante
     */
    @PostMapping("/estudiantes/guardar")
    public String guardarEstudiante(Model model, @ModelAttribute Estudiante estudiante){
        estudianteService.nuevo(estudiante);
        return "redirect:/estudiantes";
    }

    /**
     * Muestra formulario para editar estudiante existente
     * @param id ID del estudiante a editar
     */
    @GetMapping("/estudiantes/actualizar")
    public String editarEstudiante(Model model, @RequestParam Long id){
        Estudiante estudiante = estudianteService.obtenerPorId(id);
        model.addAttribute("estudiante", estudiante);
        model.addAttribute("pageTitle", "Editar Estudiante");
        return "/estudiantes/form";
    }

    /**
     * Elimina un estudiante por ID
     */
    @GetMapping("/estudiantes/borrar")
    public String borrarEstudiante(@RequestParam Long id) {
        Estudiante estudiante = estudianteService.obtenerPorId(id);
        estudianteService.eliminar(estudiante);
        return "redirect:/estudiantes";
    }

    // ====================== SECCIÓN LICENCIATURAS ======================
    
    /**
     * Lista todas las licenciaturas disponibles
     */
    @GetMapping("/licenciatura")
    public String goLicenciaturas(Model model){
        List<Licenciatura> licenciaturas = licenciaturaService.todos();
        model.addAttribute("licenciaturas", licenciaturas);
        model.addAttribute("pageTitle", "Lista de Licenciaturas");
        return "/licenciatura/index";
    }

    /**
     * Muestra formulario para crear nueva licenciatura
     */
    @GetMapping("/licenciatura/nuevo")
    public String nuevaLicenciatura(Model model){
        model.addAttribute("licenciatura", new Licenciatura());
        model.addAttribute("pageTitle", "Nueva Licenciatura");
        return "/licenciatura/form";
    }

    /**
     * Procesa el guardado de una licenciatura
     */
    @PostMapping("/licenciatura/guardar")
    public String guardarLicenciatura(Model model, @ModelAttribute Licenciatura licenciatura){
        licenciaturaService.nuevo(licenciatura);
        return "redirect:/licenciatura";
    }

    /**
     * Muestra formulario para editar licenciatura existente
     * @param id ID de la licenciatura a editar
     */
    @GetMapping("/licenciatura/actualizar")
    public String editarLicenciatura(Model model, @RequestParam Long id){
        Licenciatura licenciatura = licenciaturaService.obtenerPorId(id);
        model.addAttribute("licenciatura", licenciatura);
        model.addAttribute("pageTitle", "Editar Licenciatura");
        return "/licenciatura/form";
    }

    /**
     * Elimina una licenciatura solo si no tiene cursos asociados
     * @param id ID de la licenciatura a eliminar
     * @return Redirecciona con parámetro de error si tiene cursos
     */
    @GetMapping("/licenciatura/borrar")
    public String borrarLicenciatura(@RequestParam Long id) {
        Licenciatura licenciatura = licenciaturaService.obtenerPorId(id);
        // Validar que no tenga cursos antes de eliminar
        if (licenciatura.getCursos() != null && !licenciatura.getCursos().isEmpty()) {
            return "redirect:/licenciatura?error=tiene_cursos";
        }
        licenciaturaService.eliminar(licenciatura);
        return "redirect:/licenciatura";
    }
}