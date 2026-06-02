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

    //criteria
    public List<Profesor> buscarPorGeneroExcluido(String genero){
        return this.profesorRepository.seleccionarPorGeneroExcluido(genero);
    }

    public List<Profesor> buscarPorSueldoMayorOIgual (Double sueldoLimite){
        return this.profesorRepository.seleccionarSueldoMayorOIgual(sueldoLimite);
    }

    public List <Profesor> buscarPorMateriaYSueldoMenorOIgual(String materia, Double sueldoMax){
        return this.profesorRepository.seleccionarPorMateriaYSueldoMenorOIgual(materia, sueldoMax);
    }

    public List <Profesor> buscarApellidoParcial(String apellidoParcial){
        return this.profesorRepository.seleccionarPorApellidoParcial(apellidoParcial);

    }

    public List<Profesor> buscarPorRangoDeSueldoCriteria(Double min, Double max){
        return this.profesorRepository.seleccionarPorRangoDeSueldo(min, max);
    }

    public List<Profesor> buscarPorMateriaOPasatiempo(String materia, String pasatiempo){
        return this.profesorRepository.seleccionarPorMateriaOPasatiempo(materia, pasatiempo);
    }

    public List <Profesor> buscarProfesoresDeLaLista(List <String> materias){
        return this.profesorRepository.seleccionar2Materias(materias);
    }

    public List <Profesor> buscarPasatiempoNull(){
        return this.profesorRepository.seleccionarPasatiemporNull();
    }

    public Long ContarProfes(){
        return this.profesorRepository.ContarProfes();
    }

    public Double buscarSumaSueldoPorGenero (){
        return this.profesorRepository.seleccionarSumaSueldoPorGenero("M");
    }

    public Double buscarPromedioSueldo(){
        return this.profesorRepository.seleccionarPromedioSueldo();
    }

    public Double buscarMaximoSueldo (){
        return this.profesorRepository.seleccionarMaximoSueldo();
    }

    // dinamico
    public List <Profesor> buscarPorTipoFiltro(String valor, int tipo){
        return this.profesorRepository.seleccionarPorTipoFiltro(valor, tipo);
    }

     public List <Profesor> buscarPorMateriaCondicionalCriteria(String materiaVerificacion, String valorBuscado){
        return this.profesorRepository.seleccionarPorMateriaCondicionalCriteria(materiaVerificacion, valorBuscado);
    }

     public List <Profesor> buscarPorSueldoCondicionalCriteria(Double sueldoControl, String filtroEspecial){
        return this.profesorRepository.seleccionarPorSueldoCondicionalCriteria(sueldoControl,filtroEspecial);
    }

}
