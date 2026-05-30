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

    //namedQuery

    public List <Profesor> buscarPorApellidoDiferenteNamed(){
        return this.profesorRepository.seleccionarPorApellidoDiferenteNamed();
    }

    public List <Profesor> buscarSinPasatiempo (){
        return this.profesorRepository.seleccionarSinPasatiempoNamed();
    }

    public List<Profesor> buscarMayorSueldoSinMateriaNamed(Double sueldo, String genero, String materia){
        return this.profesorRepository.seleccionarMayorSueldoSinMateriaNamed(sueldo, genero, materia);
    }

    public Double buscarNominaTotalNamed(){
        return this.profesorRepository.calcularNominaTotalNamed();
    }

}
