package ec.edu.uce.infraestucture.repository;

import ec.edu.uce.domain.model.EstudioAnimacion;
import ec.edu.uce.domain.repository.EstudioAnimacionRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional

public class EstudioAnimacionRepositoryImpl implements EstudioAnimacionRepository {

    @Inject
    private EntityManager em;

    @Override
    public void guardar(EstudioAnimacion estudio) {
        this.em.persist(estudio);
    }

}
