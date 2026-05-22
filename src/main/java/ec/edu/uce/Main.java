package ec.edu.uce;

import java.time.LocalDate;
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
                                      // taller 15
            // 1. CREAR
            Estudiante estudiante = new Estudiante();
            estudiante.setNombre("Erika");
            estudiante.setApellido("Molina");
            estudiante.setFechaNacimiento(LocalDate.of(2000, 5, 8));
            estudiante.setGenero("F"); 
            
            this.service.guardar(estudiante);
            System.out.println("Estudiante guardado con éxito.");

            

                        
            // 2. BUSCAR 
            System.out.println(" Intentando buscar estudiante con ID: " + 1);
            Estudiante estudianteBusqueda = this.service.buscar(1);
            
            if (estudianteBusqueda != null) {
                System.out.println("   Encontrado exitosamente: " + estudianteBusqueda.getNombre() + " " + estudianteBusqueda.getApellido());
                
                // 3. ACTUALIZAR 
                System.out.println("Actualizando nombre de 'Eri' a 'Erika'...");
                estudianteBusqueda.setNombre("Genessis"); 
                this.service.actualizar(estudianteBusqueda);
                System.out.println("   Nombre actualizado en la base de datos.");
            } else {
                System.out.println("   No se encontró ningún estudiante con el ID: " + 1);
            }

            // 4. ELIMINAR
            System.out.println("Eliminando estudiante con ID: " + "1" + "...");
            this.service.eliminar(1);
            System.out.println("   Estudiante eliminado correctamente de la base de datos.");


           
            //                   Deber 6
            

            // 1. Crear
            Profesor prof = new Profesor();
            prof.setNombre("Alexandra");
            prof.setApellido("Morales");
            prof.setMateria("Historia");
            prof.setFechaNacimiento(LocalDate.of(1996, 9, 9));
            prof.setGenero("F");

            this.profservice.guardar(prof);
            System.out.println("Profesor guardado con éxito.");

                       

            int id = prof.getId(); 


            // 2. Buscar
            System.out.println("Intentando buscar profesor con ID: " + id);
            Profesor profBusqueda = this.profservice.buscar(id);

            if (profBusqueda != null) {
                System.out.println("Se encontró el profesor con el id: " + profBusqueda.getId() 
                                    + "\nCon el nombre: " + profBusqueda.getNombre() + " " + profBusqueda.getApellido());
            } else {
                
                System.out.println("No se encontró el profesor con el id: " + id); 
            }


            // 3. Actualizar
            System.out.println("Actualizando profesor con ID: " + id);
            Profesor profActualizado = this.profservice.buscar(id);

            if (profActualizado != null) {
                profActualizado.setMateria("Matemáticas");
                this.profservice.actualizar(profActualizado);
                System.out.println(" Profesor actualizado correctamente en la base de datos.");
            } else {
               
                System.out.println("No se pudo actualizar. No se encontró el profesor con el id: " + id);
            }

            // 4. Eliminar 
            Profesor profEliminado = this.profservice.buscar(id);

            if (profEliminado != null) {
                
                System.out.println("Eliminando profesor con ID: " + profEliminado.getId());
                this.profservice.eliminar(profEliminado.getId());
                System.out.println("   Profesor eliminado correctamente de la base de datos.");
            } else {
                
                System.out.println("No se pudo eliminar. No se encontró el profesor con el id: " + id);
            }
            
            return 0;
        }
    }
}