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
                                      
            // 1. CREAR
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
            prof3.setApellido("Molina");
            prof3.setMateria("redes");
            prof3.setFechaNacimiento(LocalDate.of(1966, 7, 20));
            prof3.setGenero("M");
            prof3.setSueldo(1500.0);
            prof3.setPasatiempo("correr");

            this.profservice.guardar(prof3);
            System.out.println("Profesor guardado con éxito.");



            // buscar por apellido y LIKE

            String apellidoABusacar = "Mo";
            System.out.println("Buscando Profesor por apellido q empieza con ..."+apellidoABusacar);
            List<Profesor> profesor = this.profservice.buscarApellidoPorLike(apellidoABusacar);
            for (Profesor profesor2 : profesor) {
                System.out.println(profesor2);
            }

            // buscar por materia 
            System.out.println("Buscando Profesor por materia ");
            List <Profesor> profesor1 = this.profservice.buscarPorMateria("RedeS");
            for (Profesor profe : profesor1){
                System.out.println(profe);
            }

            // buscar por fecha de nacimiento profesores mas jovenes 
            System.out.println("Buscando Profesor por fecha de nacimiento ");
            List <Profesor> profesor2 = this.profservice.buscarPorNacimientoDespuesDe(LocalDate.of(1990, 1, 1));
            for (Profesor profe : profesor2){
                System.out.println(profe);
            }

            // buscar por materia y genero 
            System.out.println("Buscando Profesor por materia y genero ");
            List <Profesor> profesor3 = this.profservice.buscarPorGeneroYMateria("M", "Redes");
            for (Profesor profe : profesor3){
                System.out.println(profe);
            }

            // buscar pasatiempo leer y dibujar

            System.out.println("Buscando Profesor por pasatiempo ");
            List <String> pasatiempos = Arrays.asList("Leer", "Dibujar");
            List <Profesor> profesor4 = this.profservice.buscarPorPasatiempo(pasatiempos);
            for (Profesor profe : profesor4){
                System.out.println(profe);
            }

            // buscar todos ordenados
            System.out.println("Buscando Profesor Todos ordenados ");
            List <Profesor> profesor5 = this.profservice.buscarTodosOrdenados();
            for (Profesor profe : profesor5){
                System.out.println(profe);
            }

            // contar cuantos profesores femeninos hay 

            System.out.println("Buscando cuantos profesores hay de genero femenino ");
            Long profesor6 = this.profservice.contarPorGenero("F");
            System.out.println(profesor6);

            // buscar por rango de sueldo entre 1000 y 2000

            System.out.println("Buscando Profesor por rango de sueldo entre 1000 y 2000 ");
            List <Profesor> profesor7 = this.profservice.buscarPorRangoDeSueldo(1000.0, 2000.0);
            for (Profesor profe : profesor7){
                System.out.println(profe);
            }

            // buscar con el mayor sueldo al promedio 

            System.out.println("Buscando Profesor con el mayor sueldo ");
            List <Profesor> profesor8 = this.profservice.buscarSueldosMayoresAlPromedio();
            System.out.println(profesor8);


            // buscar el sueldo maximo

            System.out.println("Buscando Profesor con el mayor sueldo ");
            Double profesor9 = this.profservice.buscarSueldoMaximo();
            System.out.println(profesor9);
             return 0;
        }
    }
}