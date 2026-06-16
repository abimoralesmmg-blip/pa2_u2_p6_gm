package ec.edu.uce.application.service;

import java.time.LocalDate;
import java.util.List;

import ec.edu.uce.domain.model.Estudiante;
import ec.edu.uce.domain.repository.EstudianteRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional; 

@ApplicationScoped

public class EstudianteService {

    @Inject 
    private EstudianteRepository estudianteRepository;

    @Transactional
    public void guardar(Estudiante estudiante) {
        this.estudianteRepository.crear(estudiante);
    }
    
    public void actualizar(Estudiante estudiante) {
        this.estudianteRepository.actualizar(estudiante);
    }
    
    public void eliminar(Integer id) {
        this.estudianteRepository.eliminar(id);
    }
    
    public Estudiante buscar(Integer id) {
        return this.estudianteRepository.seleccionarPorId(id);
    }

    public List<Estudiante> buscarTodos() {
        return this.estudianteRepository.seleccionarTodos();
    }

    public List<Estudiante> consultarPorNombre(String nombre) {
        return this.estudianteRepository.seleccionarPorNombre(nombre);
    }

    public Estudiante seleccionaPorCedula(String cedula) {
        return this.estudianteRepository.seleccionarPorCedula(cedula);
    }
    
    // namedquery
    public List <Estudiante> consultarPorGenero(String genero) {
        return this.estudianteRepository.seleccionarPorGenero(genero);
    }

     public List <Estudiante> consultarPorGeneroTyped(String genero) {
        return this.estudianteRepository.seleccionarPorGeneroTyped(genero);
    }

    public List <Estudiante> consultarPorApellido (String apellido){
        return this.estudianteRepository.seleccionarPorApellido(apellido);
    }

    public List<Estudiante> consultarPorRangoFecha(LocalDate fechaInicio, LocalDate fechaFinal) {
        return this.estudianteRepository.seleccionarPorRangoFechas(fechaInicio, fechaFinal);
    }

    public Long consultarCantidadEstudiante(){
        return this.estudianteRepository.contarEstudiantes();
    }

    public List <Estudiante> consultarPorNative(){
        return this.estudianteRepository.seleccionarTodosNative();
    }

    //criteria

    public List <Estudiante> buscarTodosCriteria(){
        return this.estudianteRepository.seleccionarTodosCriteria();
    }

    public List <Estudiante> buscarPorNombreCriteria(String nombre){
        return this.estudianteRepository.seleccionarPorNombreCriteria(nombre);
    }

    public List<Estudiante> buscarDinamicoCriteria(String nombre, String apellido){
        return this.estudianteRepository.seleccionarDinamicoCriteria(nombre, apellido);

    }
}