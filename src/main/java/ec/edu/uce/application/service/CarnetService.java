package ec.edu.uce.application.service;

import ec.edu.uce.domain.model.Carnet;
import ec.edu.uce.domain.repository.CarnetRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class CarnetService {

    @Inject
    private CarnetRepository carnetRepository;

    public void insertar (Carnet car){
        this.carnetRepository.insertar(car);
    }

}
