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
        private ClienteService clienteService;
        
        @Override
        public int run(String... args) {
                                      
          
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