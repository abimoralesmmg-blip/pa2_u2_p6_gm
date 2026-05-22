package ec.edu.uce.infraestucture.repository;



import ec.edu.uce.domain.model.Profesor;
import ec.edu.uce.domain.repository.ProfesorRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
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

    
}
