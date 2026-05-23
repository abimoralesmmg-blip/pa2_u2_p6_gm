package ec.edu.uce;

import java.time.LocalDate;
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
                                      
            // 1. CREAR
            Estudiante estudiante = new Estudiante();
            estudiante.setNombre("Erika");
            estudiante.setApellido("Molina");
            estudiante.setFechaNacimiento(LocalDate.of(2000, 5, 8));
            estudiante.setGenero("F"); 
            estudiante.setCedula("123456789");
            
            this.service.guardar(estudiante);
            System.out.println("Estudiante guardado con éxito.");

            

            // taller 16

           
            Estudiante est = new Estudiante();
            est.setNombre("Yoko"); 
            est.setApellido("Molina"); 
            est.setFechaNacimiento(LocalDate.of(2000, 5, 8)); 
            est.setGenero("F"); 
            est.setCedula("175545");
            
            this.service.guardar(est);
            System.out.println("Estudiante guardado con éxito.");

             Estudiante est1 = new Estudiante();
            est1.setNombre("Abigail"); 
            est1.setApellido("Zambrano"); 
            est1.setFechaNacimiento(LocalDate.of(2009, 5, 8)); 
            est1.setGenero("M"); 
            est1.setCedula("175545");
            
            this.service.guardar(est1);
            System.out.println("Estudiante guardado con éxito.");

            
            Estudiante estu = new Estudiante();
            estu.setNombre("David"); 
            estu.setApellido("Herrera"); 
            estu.setFechaNacimiento(LocalDate.of(2003, 5, 8)); 
            estu.setGenero("M"); 
            estu.setCedula("4848448");
            
            this.service.guardar(estu);
            
            System.out.println("Estudiante guardado con éxito.");


            //buscando todos los estu
            System.out.println("Buscando todos los estudiantes...");

            List<Estudiante> estudiantes = this.service.buscarTodos();
            for (Estudiante es : estudiantes) {
                System.out.println("Estudiante: " + es.getNombre() + " " + es.getApellido());
            }

            //buscar por nombre
            System.out.println("Buscando todos los estudiantes por nombre...");
            List <Estudiante> estudiantes2 = this.service.consultarPorNombre("Erika");
            for (Estudiante es : estudiantes2) {
                System.out.println("Estudiante: " + es.getNombre() + " " + es.getApellido());
            }
            // buscar por cedula
            System.out.println("Buscando todos los estudiantes por cedula...");
            Estudiante estudiantes3 = this.service.seleccionaPorCedula("175545");
            System.out.println("Estudiante: " + estudiantes3.getNombre() + " " + estudiantes3.getApellido());
            return 0;
        }
    }
}