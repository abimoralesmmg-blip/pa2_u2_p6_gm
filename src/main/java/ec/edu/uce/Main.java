package ec.edu.uce;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import ec.edu.uce.application.service.CiudadanoService;
import ec.edu.uce.application.service.ClienteService;
import ec.edu.uce.application.service.EmpleadoService;
import ec.edu.uce.application.service.EstudianteService;
import ec.edu.uce.application.service.ProfesorService;
import ec.edu.uce.domain.model.Ciudadano;
import ec.edu.uce.domain.model.Cliente;
import ec.edu.uce.domain.model.Empleado;
import ec.edu.uce.domain.model.Estudiante;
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
        private EstudianteService service;

        @Inject
        private ProfesorService profservice;

        @Inject
        private CiudadanoService ciudadanoService;

        @Inject
        private EmpleadoService empleadoService;

        @Inject
        private ClienteService clienteService;
        
        @Override
        public int run(String... args) {
                                      
           /*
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


            Ciudadano ciu = new Ciudadano();
            ciu.setNombre("Genessis Molina");
            ciu.setFechayHora(LocalDateTime.of(2003, 1, 1, 14, 30));
            this.ciudadanoService.insertar(ciu);

    //empleado forma seteando solo desde empleado         
            Empleado em = new Empleado();
            em.setSalario(20000.0); 
            em.setFechaIngreso(LocalDateTime.of(2020, 8, 4, 14, 30));

            em.setCiudadano(new Ciudadano());

            em.getCiudadano().setNombre("Erika Molina");
            em.getCiudadano().setFechayHora(LocalDateTime.of(2003, 1, 1, 14, 30));

            this.empleadoService.insertar(em);

            // creamos empleado con el seteado de ciudadano 
 
            Ciudadano ci = new Ciudadano();
            ci.setNombre("Alexandra Morales");
            ci.setFechayHora(LocalDateTime.of(2003, 1, 1, 14, 30));
            //this.ciudadanoService.insertar(ci);
            //ci.setNombre("Erika Molina");

            System.out.println(ci.getId());

            

            Empleado em1= new Empleado();
            em1.setCiudadano(ci);
            em1.setSalario(null);
            em1.setFechaIngreso(LocalDateTime.of(2003, 1, 1, 14, 30));
            
            this.empleadoService.insertar(em1);


            // taller 22

            Cliente cl = new Cliente();
            cl.setCedula("1754028155");
            cl.setNombre("Genessis Molina");
            

            Pedido p1= new Pedido();
            p1.setTotal(Double.valueOf(10));
            p1.setCliente(cl);
            p1.setFecha(LocalDate.of(2026, 06, 17));

            Pedido p2= new Pedido();
            p2.setTotal(Double.valueOf(100));
            p2.setCliente(cl);
            p2.setFecha(LocalDate.of(2026, 05, 01));

            List <Pedido> pedidos = new ArrayList<>();
            pedidos.add(p1);
            pedidos.add(p2);


            cl.setPedidos(pedidos);
            //insertar
            this.clienteService.guardar(cl);

             return 0;
        }
    }
}