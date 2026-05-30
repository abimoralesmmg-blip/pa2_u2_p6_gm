package ec.edu.uce;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

import ec.edu.uce.application.service.EstudianteService;
import ec.edu.uce.application.service.ProfesorService;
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



            System.out.println("Buscar por genero M");
            List<Estudiante> estudiantes = service.consultarPorGenero("M");
            for (Estudiante estudiante :estudiantes) {
                System.out.println(estudiante);
            }

            
            System.out.println("Buscar por genero F");
            List<Estudiante > estudiantes2 = service.consultarPorGeneroTyped("F");
            for (Estudiante estudiante :estudiantes2) {
                System.out.println(estudiante);
            }


            System.out.println("Buscar por Rango fecha");
            List<Estudiante> estudiante3 = service.consultarPorRangoFecha(LocalDate.of(2010,01,01), LocalDate.of(2020,01,01));
            for(Estudiante estu: estudiante3){
                System.out.println(estu);
            }

            System.out.println("Buscar por Apellido");
            List<Estudiante> estudiante4 = service.consultarPorNombre("Morales");
            for (Estudiante es : estudiante4) {
                System.out.println(es);
            }

            System.out.println("Cantidad de estudiantes");
            Long cantidad = service.consultarCantidadEstudiante();
            System.out.println("Cantidad de Estudiantes: " + cantidad);

            System.out.println("Consulta por NativeQuery");
            List <Estudiante> nativo =service.consultarPorNative();
            for (Estudiante es : nativo) {
                System.out.println(es);
            }

            
             return 0;
        }
    }
}