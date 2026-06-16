package ec.edu.uce.application.service;

import java.time.LocalDateTime;

import ec.edu.uce.domain.model.Ciudadano;
import ec.edu.uce.domain.model.Empleado;
import ec.edu.uce.domain.repository.CiudadanoRepository;
import ec.edu.uce.domain.repository.EmpleadoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped

public class EmpleadoService {

    @Inject
    private EmpleadoRepository empleadoRepository;

    @Inject
    private CiudadanoRepository ciudadanoRepository;

   //metodos
   @Transactional
    public void insertar (Empleado em){

       /* Ciudadano ci = new Ciudadano();
            ci.setNombre("Alexandra Morales");
            ci.setFechayHora(LocalDateTime.of(2003, 1, 1, 14, 30));
            this.ciudadanoRepository.insertar(ci);
            ci.setNombre("Erika Molina");
            em.setCiudadano(ci);*/
        this.empleadoRepository.insertar(em);
    }

}
