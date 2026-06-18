package ec.edu.uce.application.service;

import ec.edu.uce.domain.model.EstudioAnimacion;
import ec.edu.uce.domain.repository.EstudioAnimacionRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class EstudioAnimacionService {

    @Inject
    private EstudioAnimacionRepository estudioAnimacionRepository;

    @Transactional
    public void guardar (EstudioAnimacion estudio){
        this.estudioAnimacionRepository.guardar(estudio);
    }

}
