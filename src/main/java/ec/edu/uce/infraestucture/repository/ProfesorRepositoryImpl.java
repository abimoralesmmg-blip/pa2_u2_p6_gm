package ec.edu.uce.infraestucture.repository;



import java.time.LocalDate;
import java.util.List;

import ec.edu.uce.domain.model.Profesor;
import ec.edu.uce.domain.repository.ProfesorRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class ProfesorRepositoryImpl implements ProfesorRepository {

    @Inject
    private EntityManager em;
    
   

    @Override
    public void crear(Profesor profesor) {
        this.em.persist(profesor);
        
    }

     @Override
    public void actualizar(Profesor profesor) {
        this.em.merge(profesor);
        
    }

    @Override
    public void eliminar(Integer idProfesor) {
        this.em.remove(this.seleccionarPorId(idProfesor));
        
    }

    @Override
    public Profesor seleccionarPorId(Integer idProfesor) {
        
        return this.em.find (Profesor.class, idProfesor);
    }



    @Override
    public List<Profesor> seleccionarPorApellidoLike(String apellido) {
        TypedQuery <Profesor> miQuery= this.em.createQuery("SELECT p FROM Profesor p WHERE p.apellido LIKE :apellido1",Profesor.class);
        miQuery.setParameter("apellido1",apellido+"%");
        return miQuery.getResultList();
        }

    @Override
    public List<Profesor> seleccionarPorMateria(String materia) {
        TypedQuery <Profesor> miQuery= this.em.createQuery("SELECT p FROM Profesor p WHERE LOWER(p.materia)= LOWER(:materia1)", Profesor.class);
        miQuery.setParameter("materia1",materia);
        return miQuery.getResultList();
    }

    @Override
    public List<Profesor> seleccionarPorNacimientoDespuesDe (LocalDate fechaNacimiento) {
       TypedQuery <Profesor> miQuery = this.em.createQuery(" SELECT p FROM Profesor p WHERE p.fechaNacimiento > :fechaNacimiento1", Profesor.class);
       miQuery.setParameter("fechaNacimiento1",fechaNacimiento);
       return miQuery.getResultList();
    }

   @Override
    public List<Profesor> seleccionarPorGeneroYMateria(String genero, String materia) {
    // Le agregamos LOWER(p.materia) y LOWER(:materia1)
        TypedQuery<Profesor> miQuery = this.em.createQuery("SELECT p FROM Profesor p WHERE p.genero = :genero1 AND LOWER(p.materia) = LOWER(:materia1)", Profesor.class);
        miQuery.setParameter("genero1", genero);
        miQuery.setParameter("materia1", materia); // Pasas la materia normal
        return miQuery.getResultList();
    }

    @Override
    public List<Profesor> seleccionarPorPasatiempo(List<String> pasatiempos) {
        TypedQuery <Profesor> miQuery= this.em.createQuery("SELECT p FROM Profesor p WHERE p.pasatiempo IN :pasatiempos1",Profesor.class);
        miQuery.setParameter("pasatiempos1",pasatiempos);
        return miQuery.getResultList();
    }

    @Override
    public List<Profesor> seleccionarTodosOrdenados() {
        TypedQuery <Profesor> miQuery= this.em.createQuery("SELECT p FROM Profesor p ORDER BY p.apellido ASC, p.nombre ASC", Profesor.class);
      return miQuery.getResultList();
        
    }

    @Override
    public Long seleccionarContarPorGenero(String genero) {
      TypedQuery<Long> miQuery = this.em.createQuery("SELECT COUNT(p) FROM Profesor p WHERE p.genero = :generoParam", Long.class);
      miQuery.setParameter("generoParam", genero);
      return miQuery.getSingleResult(); 

    
    }

    @Override
  public List<Profesor> seleccionarPorRangoDeSueldo(Double sueldoMin, Double sueldoMax) {
      TypedQuery<Profesor> miQuery = this.em.createQuery("SELECT p FROM Profesor p WHERE p.sueldo BETWEEN :min AND :max", Profesor.class);
      miQuery.setParameter("min", sueldoMin);
      miQuery.setParameter("max", sueldoMax);
      return miQuery.getResultList();
  }

  @Override
  public List<Profesor> seleccionarSueldosMayoresAlPromedio() {
      TypedQuery<Profesor> miQuery = this.em.createQuery("SELECT p FROM Profesor p WHERE p.sueldo > (SELECT AVG(p2.sueldo) FROM Profesor p2)", Profesor.class);
      return miQuery.getResultList();
  }
    
  @Override
  public Double seleccionarSueldoMaximo() {
      TypedQuery<Double> miQuery = this.em.createQuery("SELECT MAX(p.sueldo) FROM Profesor p", Double.class);
      return miQuery.getSingleResult();
  }

    //native
    @Override
  public List<Profesor> seleccionarPorMateriaNative(String materia) {
      jakarta.persistence.Query myQuery = this.em.createNativeQuery(
          "SELECT * FROM profesor WHERE LOWER(prof_materia) = LOWER(:materiaParam)", Profesor.class);
      myQuery.setParameter("materiaParam", materia);
      return myQuery.getResultList();
  }

  @Override
  public List<Profesor> seleccionarPorNacimientoDespuesDeNative(LocalDate fechaNacimiento) {
      jakarta.persistence.Query myQuery = this.em.createNativeQuery(
          "SELECT * FROM profesor WHERE prof_fecha_nacimiento > :fechaParam", Profesor.class);
      myQuery.setParameter("fechaParam", fechaNacimiento);
      return myQuery.getResultList();
  }

  @Override
  public List<Profesor> seleccionarPorRangoDeSueldoNative(Double sueldoMin, Double sueldoMax) {
      jakarta.persistence.Query myQuery = this.em.createNativeQuery(
          "SELECT * FROM profesor WHERE prof_sueldo BETWEEN :min AND :max", Profesor.class);
      myQuery.setParameter("min", sueldoMin);
      myQuery.setParameter("max", sueldoMax);
      return myQuery.getResultList();
  }

 
  @Override
  public List<Profesor> seleccionarPorGeneroYMateriaNative(String genero, String materia) {
      jakarta.persistence.Query myQuery = this.em.createNativeQuery(
          "SELECT * FROM profesor WHERE prof_genero = :generoParam AND LOWER(prof_materia) = LOWER(:materiaParam)", Profesor.class);
      myQuery.setParameter("generoParam", genero);
      myQuery.setParameter("materiaParam", materia);
      return myQuery.getResultList();
  }

        

    
}
