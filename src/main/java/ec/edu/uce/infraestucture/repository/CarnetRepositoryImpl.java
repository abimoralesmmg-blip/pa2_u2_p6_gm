package ec.edu.uce.infraestucture.repository;

import ec.edu.uce.domain.model.Carnet;
import ec.edu.uce.domain.repository.CarnetRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class CarnetRepositoryImpl  implements CarnetRepository{

    @Inject
    private EntityManager em;

    @Override
    public void insertar(Carnet carnet) {
        this.em.persist(carnet);
    }

}
