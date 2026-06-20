package ec.edu.uce;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import ec.edu.uce.application.service.AlumnoService;
import ec.edu.uce.application.service.CiudadanoService;
import ec.edu.uce.application.service.ClienteService;
import ec.edu.uce.application.service.EmpleadoService;
import ec.edu.uce.application.service.EstudianteService;
import ec.edu.uce.application.service.MateriaService;
import ec.edu.uce.application.service.ProfesorService;
import ec.edu.uce.domain.model.Alumno;
import ec.edu.uce.domain.model.Ciudadano;
import ec.edu.uce.domain.model.Cliente;
import ec.edu.uce.domain.model.Empleado;
import ec.edu.uce.domain.model.Estudiante;
import ec.edu.uce.domain.model.Materia;
import ec.edu.uce.domain.model.Pedido;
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
        private AlumnoService alumnoService;

        @Inject
        private MateriaService materiaService;
        
        @Override
        public int run(String... args) {
                                      
          
            // taller 24
/*
            //alumno q tomo 2 materias
            System.out.println("Ejemplo 1");
            Alumno a = new Alumno();
            a.setNombre("Genessis Molina");
           

            Materia m = new Materia();
            m.setNombre("Programación");
            m.setNumeroCreditos(40);

            Materia m1 = new Materia();
            m1.setNombre("Redes");
            m1.setNumeroCreditos(20);
            

            List<Materia> materias = List.of(m, m1);
        

            // ponemos lista de materias
             a.setMaterias(materias);

             //insertar
             this.alumnoService.guardar(a);
             */

/*
             System.out.println("Ejemplo 2");

             
    Materia m3 = new Materia();
            m3.setNombre("P. Distribuido");
            m3.setNumeroCreditos(8);

            Alumno a2 = new Alumno();
            a2.setNombre("Genessis Molina");
            a2.setMaterias(List.of(m3));

            Alumno a3 = new Alumno();
            a3.setNombre("Ivonne Sandovalin");
            a3.setMaterias(List.of(m3));

            Alumno a4 = new Alumno();
            a4.setNombre("Ximena Pulupa");
            a4.setMaterias(List.of(m3));

             List<Alumno> alumnos = List.of(a2,a3,a4);

             // ponemos lista de alumnos
             m3.setAlumnos(alumnos);

             //
             this.materiaService.guardar(m3);
*/
            // consulta id por materia en 

            System.out.println("Consulta por id Materia");

            
        Integer idMateriaABuscar = 1; 


        Materia materiaEncontrada = this.materiaService.buscarPorId(idMateriaABuscar);

        if (materiaEncontrada != null) {
            
            System.out.println("Materia encontrada: " + materiaEncontrada.getNombre());
            System.out.println("--- Alumnos matriculados en esta materia ---");
            
            for (Alumno alu : materiaEncontrada.getAlumnos()) {
                System.out.println("- " + alu.getNombre());
            }
            
        } else {
            System.out.println("No existe ninguna materia con el ID " + idMateriaABuscar);


                    return 0;
                }



        // consulta materias q esta tomando el alumno , imprimir las materias de las materias


        System.out.println("Consulta por id Alumno");

        Integer alumnoBuscar =2;

        Alumno alumnoEncontrado = this.alumnoService.buscarPorId(alumnoBuscar);

        if(alumnoEncontrado != null){
            System.out.println( "Alumno Encontrado: "+ alumnoEncontrado.getNombre());
            System.out.println("--- Materia tomadas por ese alumno  ---");

            for (Materia m : alumnoEncontrado.getMaterias()){
                 System.out.println("- " + m.getNombre());
            }
            } else {
            System.out.println("No ningun alumno con el ID " + idMateriaABuscar);


                    return 0;
                }

        

        return 0;
    }
}
}
