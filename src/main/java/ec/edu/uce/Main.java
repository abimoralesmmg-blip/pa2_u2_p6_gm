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
        private EstudianteService estudianteService;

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
                                      
           
        System.out.println("Forma 1 ");

            Carnet car = new Carnet();
            car.setCodigoBarras("AB-89");
            car.setFechaEmision(LocalDate.of(2023, 01,02));
            car.setCodigoBarras("BB-00");
            
             Estudiante estudiante2 = new Estudiante();
            estudiante2.setNombre("Erika");
            estudiante2.setApellido("Morales");
            estudiante2.setGenero("F");
            estudiante2.setCedula("1234564848");
            estudiante2.setFechaNacimiento(LocalDate.of(2000, 05, 12));
            estudiante2.setCarnet(car);
            estudiante2.setNombre("Alexandra");

            this.estudianteService.guardar(estudiante2);

            System.out.println("Forma 2");

             Estudiante es = new Estudiante();
            es.setNombre("Genessis ");
            es.setApellido("Molina");
            es.setGenero("F");
            es.setCedula("17540281111");
            es.setFechaNacimiento(LocalDate.of(2003, 05, 12));
            es.setCarnet(new Carnet() );
            es.getCarnet().setCodigoBarras("II-99");
            es.getCarnet().setFechaEmision(LocalDate.of(2010,05,15));

            this.estudianteService.guardar(es);

            
            


            

             return 0;
        }
    }
}