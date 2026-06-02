package ec.edu.uce;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import com.arjuna.ats.internal.jdbc.drivers.modifiers.list;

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


            /*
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

            System.out.println("-----Consulta por Criteria-----");
            List <Estudiante> criteria= service.buscarTodosCriteria();
            for( Estudiante es : criteria){
                System.out.println(es);
            }

            System.out.println("-----Consulta por Criteria por nombre-----");
            List <Estudiante> criteriaNombre= service.buscarPorNombreCriteria("Erick");
            for( Estudiante es : criteriaNombre){
                System.out.println(es);
            }


            System.out.println("-----Consulta por Criteria dinamica solo Nombre-----");
            List <Estudiante> criteriaDinamica= service.buscarDinamicoCriteria("Erick", null);
            for( Estudiante es : criteriaDinamica){
                System.out.println(es);
            }

            System.out.println("-----Consulta por Criteria dinamica solo apellido-----");
            List <Estudiante> criteriaDinamica1= service.buscarDinamicoCriteria(null,"Lopez");
            for( Estudiante es : criteriaDinamica1){
                System.out.println(es);
            }

            System.out.println("-----Consulta por Criteria dinamica sin  nada-----");
            List <Estudiante> criteriaDinamica2= service.buscarDinamicoCriteria(null, null);
            for( Estudiante es : criteriaDinamica2){
                System.out.println(es);
            }

            System.out.println("-----Consulta por Criteria dinamica con nombre y apellido -----");
            List <Estudiante> criteriaDinamica3= service.buscarDinamicoCriteria("Erick", "Lopez");
            for( Estudiante es : criteriaDinamica3){
                System.out.println(es);
            }

*/
            // criteria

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
            prof1.setMateria("Historia");
            prof1.setFechaNacimiento(LocalDate.of(1986, 9, 9));
            prof1.setGenero("F");
            prof1.setSueldo(3000.0);
            prof1.setPasatiempo("Leer");

            this.profservice.guardar(prof1);
            System.out.println("Profesor guardado con éxito.");

             Profesor prof2 = new Profesor();
            prof2.setNombre("Pablo");
            prof2.setApellido("Montalvo");
            prof2.setMateria("Historia");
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
            prof3.setSueldo(4000.0);
            prof3.setPasatiempo(null);

            this.profservice.guardar(prof3);
            System.out.println("Profesor guardado con éxito.");


            System.out.println("--Criteria buscar por genero excluido ");
            List<Profesor> p1= this.profservice.buscarPorGeneroExcluido("M");
            for( Profesor p :p1){
                System.out.println(p);
            }

            System.out.println("--Criteria buscar por sueldo mayor o igual ");
            List <Profesor> p2= this.profservice.buscarPorSueldoMayorOIgual(3000.0);
            for(Profesor p: p2){
                System.out.println(p);
            }

            System.out.println("--Criteria buscar por materia o sueldo menor o =");
            List <Profesor> p3 = this.profservice.buscarPorMateriaYSueldoMenorOIgual("redes", 2000.0);
            for(Profesor p: p3){
                System.out.println(p);
            }

            System.out.println("--Criteria buscar por apellido parcial");
            List<Profesor> p4 = this.profservice.buscarApellidoParcial("Mon");
            for(Profesor p: p4){
                System.out.println(p);
            }

            System.out.println("--Criteria Rango de sueldo ");
            List <Profesor> p5 = this.profservice.buscarPorRangoDeSueldoCriteria(2000.0, 4000.0);
            for(Profesor p :p5){
                System.out.println(p);
            }

            System.out.println("--Criteria bucar por materia o pasatiempo");
            List <Profesor> p6 = this.profservice.buscarPorMateriaOPasatiempo("Historia", "Leer");
            for (Profesor p: p6){
                System.out.println(p);
            }

            System.out.println("---Criteria Buscar profe de la lista aceptable");
            List<String> materias= new ArrayList<>(List.of("Historia", "Redes"));
            List<Profesor> p7= this.profservice.buscarProfesoresDeLaLista(materias);
            for(Profesor p: p7){
                System.out.println(p);
            }

            System.out.println("--Criteria bucar por pasatiempo nulo ");
            List <Profesor> p8 = this.profservice.buscarPasatiempoNull();
            for (Profesor p: p8){
                System.out.println(p);
            }

            System.out.println("--Criteria Contar Profes ");
            Long p9 = this.profservice.ContarProfes();
            
                System.out.println(p9);
            
            System.out.println("--Criteria buscar suma sueldo por genero ");
            Long p10 = this.profservice.contarPorGenero("M");
            
                System.out.println(p10);

            System.out.println("--Criteria promedio sueldo ");
            Double p11 = this.profservice.buscarPromedioSueldo();
            
                System.out.println(p11);

            System.out.println("--Criteria buscar maximo sueldo ");
            Double p12 = this.profservice.buscarMaximoSueldo();
            
                System.out.println(p12);   
                
            System.out.println("----Criteria DINAMICO buscar por tipo filtro ");
            List<Profesor> p13= this.profservice.buscarPorTipoFiltro("Historia",1);
            for(Profesor p: p13){
                System.out.println(p);
            }

             System.out.println("----Criteria DINAMICO por materia condicional ");
            List<Profesor> p14= this.profservice.buscarPorMateriaCondicionalCriteria(null,"Torres");
            for(Profesor p: p14){
                System.out.println(p);
            }

            System.out.println("----Criteria DINAMICO por sueldo ");
            List<Profesor> p15= this.profservice.buscarPorSueldoCondicionalCriteria(3000.0, "Historia");
            for(Profesor p: p15){
                System.out.println(p);
            }

             return 0;
        }
    }
}