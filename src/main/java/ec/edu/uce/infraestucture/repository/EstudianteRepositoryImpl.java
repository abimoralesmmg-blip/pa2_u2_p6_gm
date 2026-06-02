package ec.edu.uce.infraestucture.repository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;


import ec.edu.uce.domain.model.Estudiante;
import ec.edu.uce.domain.repository.EstudianteRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import jakarta.transaction.Transactional;

@ApplicationScoped
// se debe abrir una transaccion porq este abre la base de datos 
@Transactional
public class EstudianteRepositoryImpl implements EstudianteRepository {

   
    // Principal gestor q gestiona e implementa url (CRUD) de la base de datos
    @Inject
    private EntityManager em;

    @Override
    public void crear(Estudiante estudiante) {
        // Persist guarda el objeto en la base de datos
        this.em.persist(estudiante);
    }

    @Override
    public Estudiante seleccionarPorId(Integer id) {
        // Find busca en la tabla por su Llave Primaria (PK)
        return this.em.find(Estudiante.class, id);
    }

    @Override
    public void actualizar(Estudiante estudiante) {
        // Merge sincroniza los cambios del objeto con la base de datos
        this.em.merge(estudiante);
    }

    @Override
    public void eliminar(Integer id) {
        // Primero buscamos el estudiante que queremos borrar
        this.em.remove(this.seleccionarPorId(id));
    }
//1.Query
    // 1.1 TypedQuery
    @Override
    public List<Estudiante> seleccionarTodos() {
        TypedQuery<Estudiante> miQuery = this.em.createQuery("SELECT e FROM Estudiante e", Estudiante.class);
        return miQuery.getResultList();

       }

       @Override
       public List<Estudiante> seleccionarPorNombre(String nombre) {
        // debemos trabajar con el atributo y cuando hacemos la consulta : porq viene un atributo o lo q vamos a buscar 
           TypedQuery<Estudiante> miQuery= this.em.createQuery("SELECT e FROM Estudiante e WHERE e.nombre = :nombre1", Estudiante.class);
           miQuery.setParameter("nombre1", nombre);
           return miQuery.getResultList();
       }

       @Override
       public Estudiante seleccionarPorCedula(String cedula) {
           TypedQuery<Estudiante> miQuery= this.em.createQuery("SELECT e FROM Estudiante e WHERE e.cedula = :cedula1", Estudiante.class);
           miQuery.setParameter("cedula1", cedula);
           return miQuery.getResultList().getLast();
       }

       

       //1.2 NamedQuery

       @Override
       public List<Estudiante> seleccionarPorGenero(String genero) {
       Query myQuery= this.em.createNamedQuery("Estudiante.buscarPorGenero");
       myQuery.setParameter("genero",genero);
       return  myQuery.getResultList();
       }

       @Override
       public List<Estudiante> seleccionarPorGeneroTyped(String genero) {
       TypedQuery <Estudiante> myQuery= this.em.createNamedQuery("Estudiante.buscarPorGenero", Estudiante.class);
       myQuery.setParameter("genero",genero);
       return  myQuery.getResultList();
       }

       @Override
       public List<Estudiante> seleccionarPorRangoFechas(LocalDate fecha1, LocalDate fecha2) {
        TypedQuery <Estudiante> myQuery = this.em.createNamedQuery("Estudiante.buscarPorRangoFecha", Estudiante.class);  
        myQuery.setParameter("inicio",fecha1);
        myQuery.setParameter("fin",fecha2);
        return myQuery.getResultList();
       }

       @Override
       public List<Estudiante> seleccionarPorApellido(String apellido) {
        TypedQuery <Estudiante> myQuery = this.em.createNamedQuery("Estudiante.buscarPorApellido", Estudiante.class);
        myQuery.setParameter("apellido",apellido);
        return myQuery.getResultList();
       }

       @Override
       public Long contarEstudiantes() {
        TypedQuery <Long> myQuery= this.em.createNamedQuery("Estudiante.contar",Long.class);
        return myQuery.getSingleResult();
       }


       // nativequery
       @Override
       @SuppressWarnings("unchecked")
       public List<Estudiante> seleccionarTodosNative() {
       Query myQuery= this.em.createNativeQuery("SELECT * FROM Estudiante",Estudiante.class);
       return myQuery.getResultList();
       }

      

       // 3.criteria PI Query 
        @Override
       public List<Estudiante> seleccionarTodosCriteria() {
        // crear una instancia de la clase q va ha ser la encargada de esta construccion
         CriteriaBuilder cb = this.em.getCriteriaBuilder();

        //definimos el tipo q objeto q va ha retornar mi consulta
         CriteriaQuery <Estudiante> myQuery= cb.createQuery(Estudiante.class);

         //se define las entidades del from
         Root <Estudiante> root = myQuery.from(Estudiante.class);

         //definimos con q tipo de SQL voy a trabajar este solo va a seleccionar el from de arriba 
         myQuery.select(root);


         // terminamos la construccion de mi query

         // myQuery lo transformamos a un query ejecutable
         TypedQuery <Estudiante> query= this.em.createQuery(myQuery);
         return query.getResultList();

       }

        @Override
        public List<Estudiante> seleccionarPorNombreCriteria(String nombre) {
            CriteriaBuilder cb = this.em.getCriteriaBuilder();
            CriteriaQuery <Estudiante> myQuery= cb.createQuery(Estudiante.class);
            Root<Estudiante> root =myQuery.from(Estudiante.class);


            //predicados a partir del constructor
              // equal q voy a comprar y contra q voy a comprar  ( WHERE e.apellido= 'Molina')
            Predicate p1 = cb.equal(root.get("nombre"),nombre);
            myQuery.select(root).where(p1);
            TypedQuery<Estudiante> query = this.em.createQuery(myQuery);
            return query.getResultList();
        }

        // consulta con nombre y apellido q se crea dependiendo si nombre es null o apellido null
        @Override
        public List<Estudiante> seleccionarDinamicoCriteria(String nombre, String apellido) {
            CriteriaBuilder cb = this.em.getCriteriaBuilder();
            CriteriaQuery <Estudiante> myQuery= cb.createQuery(Estudiante.class);
            Root<Estudiante> root =myQuery.from(Estudiante.class);

            // debe salir las 2 cosas pero si uno es null solo sale el q esta puesto algo

            List<Predicate> condiciones = new ArrayList<>();
            if( nombre != null){
                Predicate p1 =cb.equal(root.get("nombre"),nombre);
                condiciones.add(p1);
            }
            if(apellido != null){
                Predicate p2 =cb.equal(root.get("apellido"),apellido);
                condiciones.add(p2);
            }
            myQuery.select(root).where(condiciones);
            TypedQuery<Estudiante> query = this.em.createQuery(myQuery);
            return query.getResultList();

        }

        
        

       

       
}