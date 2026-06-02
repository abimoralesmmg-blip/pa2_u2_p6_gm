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

    //criteria 
    public List <Profesor> seleccionarPorGeneroExcluido (String genero);
    public List <Profesor> seleccionarSueldoMayorOIgual( Double sueldoLimite);
    public List <Profesor> seleccionarPorMateriaYSueldoMenorOIgual(String materia, Double sueldoMax);
    public List<Profesor> seleccionarPorApellidoParcial(String apellidoParcial);
    public List <Profesor> seleccionarRangoDeSueldo(Double min, Double max);
    public List <Profesor> seleccionarPorMateriaOPasatiempo(String materia, String pasatiempo);
    public List <Profesor> seleccionar2Materias(List<String> materias);
    public List <Profesor> seleccionarPasatiemporNull();
    public Long ContarProfes();
    public Double seleccionarSumaSueldoPorGenero(String genero);
    public Double seleccionarPromedioSueldo();
    public Double seleccionarMaximoSueldo();

    //dinamicos
    public  List<Profesor> seleccionarPorTipoFiltro(String valor, int tipoFiltro);
    public List<Profesor> seleccionarPorMateriaCondicionalCriteria(String materiaVerificacion, String valorBuscado);
    public List<Profesor> seleccionarPorSueldoCondicionalCriteria(Double sueldoControl, String filtroEspecial);
    
}
