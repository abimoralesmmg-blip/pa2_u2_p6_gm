package ec.edu.uce.application.service;

import java.time.LocalDate;
import java.util.List;

import ec.edu.uce.domain.model.Profesor;
import ec.edu.uce.domain.repository.ProfesorRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class ProfesorService {

    @Inject
    private ProfesorRepository profesorRepository;

    public void guardar (Profesor profesor){
        this.profesorRepository.crear(profesor);
    }

    public void actualizar (Profesor profesor){
        this.profesorRepository.actualizar(profesor);
    }

    public void eliminar (Integer id){
        this.profesorRepository.eliminar(id);
    }

    public Profesor buscar (Integer id){
        return this.profesorRepository.seleccionarPorId(id);
    }


    public List<Profesor> buscarApellidoPorLike (String apellido){
        return this.profesorRepository.seleccionarPorApellidoLike(apellido);
    }

    public List <Profesor> buscarPorMateria(String materia){
        return this.profesorRepository.seleccionarPorMateria(materia);
    }

    public List <Profesor> buscarPorNacimientoDespuesDe(LocalDate fechaNacimiento){
        return this.profesorRepository.seleccionarPorNacimientoDespuesDe(fechaNacimiento);
    }

    public List <Profesor> buscarPorGeneroYMateria(String genero, String materia){
        return this.profesorRepository.seleccionarPorGeneroYMateria(genero, materia);
    }

    public List <Profesor> buscarPorPasatiempo(List<String> pasatiempos){
        return this.profesorRepository.seleccionarPorPasatiempo(pasatiempos);
    }

    public List <Profesor> buscarTodosOrdenados(){
        return this.profesorRepository.seleccionarTodosOrdenados();
    }

    public Long contarPorGenero(String genero){
        return this.profesorRepository.seleccionarContarPorGenero(genero);
    }

    public List <Profesor> buscarPorRangoDeSueldo(Double sueldoMin, Double sueldoMax){
        return this.profesorRepository.seleccionarPorRangoDeSueldo(sueldoMin, sueldoMax);
    }

    public List <Profesor> buscarSueldosMayoresAlPromedio(){
        return this.profesorRepository.seleccionarSueldosMayoresAlPromedio();
    }

    public Double buscarSueldoMaximo(){
        return this.profesorRepository.seleccionarSueldoMaximo();
    }

    public List<Profesor> buscarPorMateriaNative(String materia) {
        return this.profesorRepository.seleccionarPorMateriaNative(materia);
    }

    public List<Profesor> buscarPorNacimientoDespuesDeNative(LocalDate fecha) {
        return this.profesorRepository.seleccionarPorNacimientoDespuesDeNative(fecha);
    }

    public List<Profesor> buscarPorRangoDeSueldoNative(Double min, Double max) {
        return this.profesorRepository.seleccionarPorRangoDeSueldoNative(min, max);
    }

    public List<Profesor> buscarPorGeneroYMateriaNative(String genero, String materia) {
        return this.profesorRepository.seleccionarPorGeneroYMateriaNative(genero, materia);
    }

}
