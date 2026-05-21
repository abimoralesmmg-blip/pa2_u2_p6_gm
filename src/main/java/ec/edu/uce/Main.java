package ec.edu.uce;

import java.time.LocalDate;
import ec.edu.uce.application.service.EstudianteService;
import ec.edu.uce.domain.model.Estudiante;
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
        
        @Override
        public int run(String... args) {
            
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

            
            return 0;
        }
    }
}