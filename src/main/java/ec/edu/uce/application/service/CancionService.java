package ec.edu.uce.application.service;

import ec.edu.uce.domain.model.Cancion;
import ec.edu.uce.domain.repository.CancionRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class CancionService {

    @Inject
    private CancionRepository cancionRepository;

    public void guardar(Cancion cancion){
        this.cancionRepository.crear(cancion);
    }

    public Cancion buscarPorId (Integer id){
        return this.cancionRepository.buscarPorId(id);
    }

}
