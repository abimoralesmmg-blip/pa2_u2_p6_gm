package ec.edu.uce;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

import ec.edu.uce.application.service.CarnetService;
import ec.edu.uce.application.service.CiudadanoService;
import ec.edu.uce.application.service.EmpleadoService;
import ec.edu.uce.application.service.EstudianteService;
import ec.edu.uce.application.service.ProfesorService;
import ec.edu.uce.domain.model.Carnet;
import ec.edu.uce.domain.model.Ciudadano;
import ec.edu.uce.domain.model.Empleado;
import ec.edu.uce.domain.model.Estudiante;
import ec.edu.uce.domain.model.Profesor;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main {

    public static void main(String... args) {
        Quarkus.run(App.class, args);
    }

    public static class App implements QuarkusApplication {

        @Inject
        private EstudianteService service;

        @Inject
        private ProfesorService profservice;

        @Inject
        private CiudadanoService ciudadanoService;

        @Inject
        private EmpleadoService empleadoService;
        @Inject
        private CarnetService carnetService;
        
        @Override
        public int run(String... args) {
                                      
           
            Estudiante estudiante1 = new Estudiante();
            estudiante1.setNombre("Erick");
            estudiante1.setApellido("Lopez");
            estudiante1.setGenero("M");
            estudiante1.setCedula("123456789");
            estudiante1.setFechaNacimiento(LocalDate.of(2000, 04, 12));
            service.guardar(estudiante1);

             Estudiante estudiante2 = new Estudiante();
            estudiante2.setNombre("Alexandra");
            estudiante2.setApellido("Morales");
            estudiante2.setGenero("M");
            estudiante2.setCedula("123456789");
            estudiante2.setFechaNacimiento(LocalDate.of(2010, 05, 12));
            service.guardar(estudiante2);

            Carnet car = new Carnet();
            car.setCodigoBarras("AB-89");
            car.setFechaEmision(LocalDate.of(2023, 01,02));
            this.carnetService.insertar(car);


            

             return 0;
        }
    }
}