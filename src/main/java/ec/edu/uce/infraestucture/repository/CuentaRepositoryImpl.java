package ec.edu.uce.infraestucture.repository;

import ec.edu.uce.domain.model.CuentaBancaria;
import ec.edu.uce.domain.repository.CuentaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class CuentaRepositoryImpl  implements CuentaRepository{

    @Inject
    private EntityManager em;
    @Override
    public void crear(CuentaBancaria cuenta) {
        this.em.persist(cuenta);
    }

    @Override
    public void actualizar(CuentaBancaria cuenta) {
    this.em.merge(cuenta);
    }

    @Override
    public CuentaBancaria buscarId(Integer id) {
        return this.em.find(CuentaBancaria.class, id);
    }

}
