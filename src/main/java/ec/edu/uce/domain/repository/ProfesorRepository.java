package ec.edu.uce.domain.repository;

import java.time.LocalDate;
import java.util.List;

import ec.edu.uce.domain.model.Profesor;

public interface ProfesorRepository {

    public void crear(Profesor profesor);
    public Profesor seleccionarPorId(Integer idProfesor);
    public void actualizar(Profesor profesor);
    public void eliminar(Integer idProfesor);

    public List<Profesor> seleccionarPorApellidoLike(String apellido);
    public List<Profesor> seleccionarPorMateria(String materia);
    public List<Profesor> seleccionarPorNacimientoDespuesDe (LocalDate fechaNacimiento);
    public List <Profesor> seleccionarPorGeneroYMateria(String genero, String materia);
    public List <Profesor> seleccionarPorPasatiempo(List <String> pasatiempos);
    public List <Profesor> seleccionarTodosOrdenados();
    public Long seleccionarContarPorGenero(String genero);
    public List<Profesor> seleccionarPorRangoDeSueldo(Double sueldoMin, Double sueldoMax);
    public List<Profesor> seleccionarSueldosMayoresAlPromedio();
    public Double seleccionarSueldoMaximo();

    // nativeQuery 
public List<Profesor> seleccionarPorMateriaNative(String materia);
public List<Profesor> seleccionarPorNacimientoDespuesDeNative(LocalDate fechaNacimiento);
public List<Profesor> seleccionarPorRangoDeSueldoNative(Double sueldoMin, Double sueldoMax);
public List<Profesor> seleccionarPorGeneroYMateriaNative(String genero, String materia); 
}
