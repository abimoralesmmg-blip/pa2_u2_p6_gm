package ec.edu.uce.infraestucture.repository;

import ec.edu.uce.domain.model.Estudiante;
import ec.edu.uce.domain.repository.EstudianteRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;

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
}