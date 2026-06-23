package ec.edu.uce.application.service;

import ec.edu.uce.domain.model.CuentaBancaria;
import ec.edu.uce.domain.repository.CuentaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class CuentaBancariaService {

   @Inject
    private CuentaRepository cuentaRepository;

    public void guardar(CuentaBancaria cuenta) {
        this.cuentaRepository.crear(cuenta);
    }

    public CuentaBancaria buscarPorId(Integer id) {
        return this.cuentaRepository.buscarPorId(id);
    }
}

    

}
