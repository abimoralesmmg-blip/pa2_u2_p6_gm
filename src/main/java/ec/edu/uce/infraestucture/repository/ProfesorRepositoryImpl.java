package ec.edu.uce.infraestucture.repository;



import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import ec.edu.uce.domain.model.Profesor;
import ec.edu.uce.domain.repository.ProfesorRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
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


  // criteria
  @Override
  public List<Profesor> seleccionarPorGeneroExcluido(String genero) {

    CriteriaBuilder cb= this.em.getCriteriaBuilder();
    CriteriaQuery <Profesor> myQuery= cb.createQuery(Profesor.class);
    Root <Profesor> root = myQuery.from(Profesor.class);

    Predicate p1 = cb.notEqual(root.get("genero"),genero);
    myQuery.select(root).where(p1);
    TypedQuery <Profesor> query= this.em.createQuery(myQuery);
    return query.getResultList();

  }

  @Override
  public List<Profesor> seleccionarSueldoMayorOIgual(Double sueldoLimite) {

    CriteriaBuilder cb= this.em.getCriteriaBuilder();
    CriteriaQuery <Profesor> myQuery = cb.createQuery(Profesor.class);
    Root <Profesor> root = myQuery.from(Profesor.class);

    Predicate p1 = cb.greaterThanOrEqualTo(root.get("sueldo").as(Double.class), sueldoLimite);
    myQuery.select(root).where(p1);
    TypedQuery<Profesor> query= this.em.createQuery(myQuery);
    return query.getResultList();
  }

  @Override
  public List<Profesor> seleccionarPorMateriaYSueldoMenorOIgual(String materia, Double sueldoMax) {
    CriteriaBuilder cb= this.em.getCriteriaBuilder();
    CriteriaQuery <Profesor> myQuery= cb.createQuery(Profesor.class);
    Root <Profesor> root = myQuery.from(Profesor.class);

    Predicate p1 = cb.equal(cb.lower(root.get("materia")),materia);
    Predicate p2 = cb.lessThanOrEqualTo(root.get("sueldo").as(Double.class),sueldoMax);

    Predicate fi = cb.and(p1,p2);
    myQuery.select(root).where(fi);
    TypedQuery <Profesor> query = this.em.createQuery(myQuery);
    return query.getResultList();
  }

  @Override
  public List<Profesor> seleccionarPorApellidoParcial(String apellidoParcial) {
    CriteriaBuilder cb = this.em.getCriteriaBuilder();
    CriteriaQuery <Profesor> myQuery = cb.createQuery(Profesor.class);
    Root <Profesor> root = myQuery.from(Profesor.class);

    Predicate p1 = cb.like(cb.lower(root.get("apellido")), apellidoParcial.toLowerCase() +"%");
    myQuery.select(root).where(p1);
    TypedQuery <Profesor> query = this.em.createQuery(myQuery);
    return query.getResultList();
  }

  @Override
  public List<Profesor> seleccionarRangoDeSueldo(Double min, Double max) {
    CriteriaBuilder cb = this.em.getCriteriaBuilder();
    CriteriaQuery <Profesor> mQuery = cb.createQuery(Profesor.class);
    Root <Profesor> root = mQuery.from(Profesor.class);

    Predicate p1 = cb.between(root.get("sueldo"), min, max);
    mQuery.select(root).where(p1);
    TypedQuery <Profesor> query = this.em.createQuery(mQuery);
    return query.getResultList();
  }

  @Override
  public List<Profesor> seleccionarPorMateriaOPasatiempo(String materia, String pasatiempo) {
    CriteriaBuilder cb = this.em.getCriteriaBuilder();
    CriteriaQuery <Profesor> mQuery= cb.createQuery(Profesor.class);
    Root<Profesor> root = mQuery.from(Profesor.class);

    Predicate p1 = cb.equal(root.get("materia"),materia);
    Predicate p2 = cb.equal(root.get("pasatiempo"),pasatiempo);
    Predicate fi = cb.or(p1,p2);

    mQuery.select(root).where(fi);
    TypedQuery<Profesor> query= this.em.createQuery(mQuery);
    return query.getResultList();
  }

  @Override
  public List<Profesor> seleccionar2Materias(List<String> materias) {
    CriteriaBuilder cb = this.em.getCriteriaBuilder();
    CriteriaQuery <Profesor> myQuery = cb.createQuery(Profesor.class);
    Root <Profesor> root = myQuery.from(Profesor.class);

    Predicate p1= root.get("materia").in(materias);
    myQuery.select(root).where(p1);
    TypedQuery <Profesor> query = this.em.createQuery(myQuery);
    return query.getResultList();
  }

  @Override
  public List<Profesor> seleccionarPasatiemporNull() {
     CriteriaBuilder cb = this.em.getCriteriaBuilder();
    CriteriaQuery <Profesor> myQuery = cb.createQuery(Profesor.class);
    Root <Profesor> root = myQuery.from(Profesor.class);

    Predicate p1 = cb.isNull(root.get("pasatiempo"));
    myQuery.select(root).where(p1);
    TypedQuery <Profesor> query = this.em.createQuery(myQuery);
    return query.getResultList();
  }

  @Override
  public Long ContarProfes() {
    CriteriaBuilder cb = this.em.getCriteriaBuilder();
    CriteriaQuery <Long> myQuery = cb.createQuery(Long.class);
    Root <Profesor> root= myQuery.from(Profesor.class);

    myQuery.select(cb.count(root));
    TypedQuery<Long> query = this.em.createQuery(myQuery);
    return query.getSingleResult();

  }

  @Override
  public Double seleccionarSumaSueldoPorGenero(String genero) {
    CriteriaBuilder cb = this.em.getCriteriaBuilder();
    CriteriaQuery <Double> myQuery = cb.createQuery(Double.class);
    Root <Profesor> root = myQuery.from(Profesor.class);

    myQuery.select(cb.sum(root.get("sueldo"))).where(cb.notEqual(root.get("genero"),genero));
    TypedQuery <Double> query = this.em.createQuery(myQuery);
    return query.getSingleResult();
  }

  @Override
  public Double seleccionarPromedioSueldo() {
    CriteriaBuilder cb = this.em.getCriteriaBuilder();
    CriteriaQuery <Double> myQuery = cb.createQuery(Double.class);
    Root <Profesor> root = myQuery.from(Profesor.class);

    myQuery.select(cb.avg(root.get("sueldo")));
    TypedQuery <Double> query = this.em.createQuery(myQuery);
    return query.getSingleResult();
  }

  @Override
  public Double seleccionarMaximoSueldo() {
    CriteriaBuilder cb = this.em.getCriteriaBuilder();
    CriteriaQuery <Double> myQuery = cb.createQuery(Double.class);
    Root <Profesor> root = myQuery.from(Profesor.class);

    myQuery.select(cb.max(root.get("sueldo")));
    TypedQuery< Double> query = this.em.createQuery(myQuery);
    return query.getSingleResult();

  }


  //dinamico
  @Override
  public List<Profesor> seleccionarPorTipoFiltro(String valor, int tipoFiltro) {
    CriteriaBuilder cb= this.em.getCriteriaBuilder();
    CriteriaQuery <Profesor> myQuery = cb.createQuery(Profesor.class);
    Root <Profesor> root= myQuery.from(Profesor.class);

    List <Predicate> condi = new ArrayList<>();

    if(tipoFiltro ==1 ){
        
        System.out.println("Filtro para materia");
        Predicate p1 = cb.equal(root.get("materia"), valor);
        condi.add(p1);
    } 
    if( tipoFiltro ==2){

        System.out.println("filtrado por pasatiempo");
        Predicate p2 = cb.equal(root.get("pasatiempo"),valor);
        condi.add(p2);
    }

    myQuery.select(root).where(condi);
    TypedQuery <Profesor> query= this.em.createQuery(myQuery);
    return query.getResultList();
  }

  @Override
  public List<Profesor> seleccionarPorMateriaCondicionalCriteria(String materiaVerificacion, String valorBuscado) {
    CriteriaBuilder cb = this.em.getCriteriaBuilder();
    CriteriaQuery <Profesor> myQuery = cb.createQuery(Profesor.class);
    Root< Profesor> root = myQuery.from(Profesor.class);

    List<Predicate> condi = new ArrayList<>();

    if(materiaVerificacion != null){
        Predicate p1 = cb.equal(root.get("nombre"),valorBuscado);
        condi.add(p1);
    }else{
        Predicate p2 = cb.equal(root.get("apellido"),valorBuscado);
        condi.add(p2);
    }

    myQuery.select(root).where(condi);
    TypedQuery<Profesor> query = this.em.createQuery(myQuery);
    return query.getResultList();
  }

  @Override
  public List<Profesor> seleccionarPorSueldoCondicionalCriteria(Double sueldoControl, String filtroEspecial) {

    CriteriaBuilder cb= this.em.getCriteriaBuilder();
    CriteriaQuery <Profesor> myQuery = cb.createQuery(Profesor.class);
    Root<Profesor> root = myQuery.from(Profesor.class);

    List<Predicate> condi= new ArrayList<>();

    if(sueldoControl >2000.0){
        Predicate p1 = cb.equal(root.get("materia"), filtroEspecial);
        condi.add(p1);
    }else {
        Predicate p2 = cb.equal(root.get("pasatiempo"),filtroEspecial);
        condi.add(p2);
    }

    myQuery.select(root).where(condi);
    TypedQuery <Profesor> query= this.em.createQuery(myQuery);
    return query.getResultList();
  }

  

  
  
  

  
    

        

    
}
