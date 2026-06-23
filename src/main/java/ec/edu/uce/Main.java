package ec.edu.uce;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import ec.edu.uce.application.service.AlumnoService;
import ec.edu.uce.application.service.CancionService;
import ec.edu.uce.application.service.CiudadanoService;
import ec.edu.uce.application.service.ClienteService;
import ec.edu.uce.application.service.CuentaBancariaService;
import ec.edu.uce.application.service.EmpleadoService;
import ec.edu.uce.application.service.EstudianteService;
import ec.edu.uce.application.service.MateriaService;
import ec.edu.uce.application.service.PlaylistService;
import ec.edu.uce.application.service.ProfesorService;
import ec.edu.uce.application.service.TransferenciaService;
import ec.edu.uce.domain.model.Alumno;
import ec.edu.uce.domain.model.Cancion;
import ec.edu.uce.domain.model.Ciudadano;
import ec.edu.uce.domain.model.Cliente;
import ec.edu.uce.domain.model.CuentaBancaria;
import ec.edu.uce.domain.model.Empleado;
import ec.edu.uce.domain.model.Estudiante;
import ec.edu.uce.domain.model.Materia;
import ec.edu.uce.domain.model.Pedido;
import ec.edu.uce.domain.model.Playlist;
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
        private CuentaBancariaService cuentaService;

        @Inject
        private TransferenciaService transferenciaService;
        
        
        @Override
        public int run(String... args) {

            
            CuentaBancaria cuenta1 = new CuentaBancaria();
            cuenta1.setNumeroCuenta("2200113344");
            cuenta1.setMonto(new BigDecimal("150.00"));
            this.cuentaService.guardar(cuenta1);

            CuentaBancaria cuenta2 = new CuentaBancaria();
            cuenta2.setNumeroCuenta("220011484848");
            cuenta2.setMonto(new BigDecimal("1700.00"));
            this.cuentaService.guardar(cuenta2);

            System.out.println("--- Realizando Transferencia ---");
            try {
                this.transferenciaService.realizarTransferencia(1, 2, new BigDecimal("150.00"));
                System.out.println("¡Transferencia exitosa!");
            } catch (Exception e) {
                System.out.println("Fallo en transferencia: " + e.getMessage());
            }


        return 0;
    }
}
}
