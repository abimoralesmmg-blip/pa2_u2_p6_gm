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

             Profesor prof = new Profesor();
            prof.setNombre("Erika");
            prof.setApellido("Morales");
            prof.setMateria("Historia");
            prof.setFechaNacimiento(LocalDate.of(1996, 4, 10));
            prof.setGenero("F");
            prof.setSueldo(1000.0);
            prof.setPasatiempo("Dibujar");

            this.profservice.guardar(prof);
            System.out.println("Profesor guardado con éxito.");


            Profesor prof1 = new Profesor();
            prof1.setNombre("Maria");
            prof1.setApellido("Torres");
            prof1.setMateria("Programacion");
            prof1.setFechaNacimiento(LocalDate.of(1986, 9, 9));
            prof1.setGenero("F");
            prof1.setSueldo(3000.0);
            prof1.setPasatiempo("Leer");

            this.profservice.guardar(prof1);
            System.out.println("Profesor guardado con éxito.");

             Profesor prof2 = new Profesor();
            prof2.setNombre("Pablo");
            prof2.setApellido("Montalvo");
            prof2.setMateria("REDES");
            prof2.setFechaNacimiento(LocalDate.of(1976, 1, 14));
            prof2.setGenero("M");
            prof2.setSueldo(2000.0);
            prof2.setPasatiempo("Leer");

            this.profservice.guardar(prof2);
            System.out.println("Profesor guardado con éxito.");

            Profesor prof3 = new Profesor();
            prof3.setNombre("Guillermo");
            prof3.setApellido("Guillermo");
            prof3.setMateria("redes");
            prof3.setFechaNacimiento(LocalDate.of(1966, 7, 20));
            prof3.setGenero("M");
            prof3.setSueldo(2000.0);
            prof3.setPasatiempo("correr");

            this.profservice.guardar(prof3);
            System.out.println("Profesor guardado con éxito.");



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

            System.out.println("\n Buscar por Materia (Programacion)");
            List<Profesor> nativo1 = profservice.buscarPorMateriaNative("Programacion");
            for(Profesor p : nativo1) System.out.println(p);

            System.out.println("\n Nacidos después de 1980 ");
            List<Profesor> nativo2 = profservice.buscarPorNacimientoDespuesDeNative(LocalDate.of(1980, 1, 1));
            for(Profesor p : nativo2) System.out.println(p);

            System.out.println("\n Rango de sueldo (1500 a 2500)");
            List<Profesor> nativo3 = profservice.buscarPorRangoDeSueldoNative(1500.0, 2500.0);
            for(Profesor p : nativo3) System.out.println(p);

            System.out.println("\n Genero M y Materia redes");
            List<Profesor> nativo4 = profservice.buscarPorGeneroYMateriaNative("M", "redes");
            for(Profesor p : nativo4) System.out.println(p);

            
             return 0;
        }
    }
}