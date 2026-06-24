package ec.edu.uce.application.service;

import java.math.BigDecimal;
import java.time.LocalDate;


import ec.edu.uce.domain.model.CuentaBancaria;
import ec.edu.uce.domain.model.Transferencia;
import ec.edu.uce.domain.repository.CuentaRepository;
import ec.edu.uce.domain.repository.TransferenciaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class TransferenciaService {

    @Inject
    private TransferenciaRepository transferenciaRepository;

    @Inject
    private CuentaRepository cuentaRepository;

    public void realizarTransferencia(Integer idOrigen, Integer idDestino, BigDecimal monto) {
        
        CuentaBancaria origen = this.cuentaRepository.buscarId(idOrigen);
        CuentaBancaria destino = this.cuentaRepository.buscarId(idDestino);

        if (origen == null || destino == null) {
            throw new RuntimeException("Error: Una de las cuentas no existe.");
        }
        
        // 1. COMPARAR CON BIGDECIMAL: compareTo devuelve -1 si el origen es MENOR que el monto
        // (Nota: Si en tu clase le pusiste "getMonto()" en lugar de "getSaldo()", cámbialo aquí)
        if (origen.getSaldo().compareTo(monto) < 0) {
            throw new RuntimeException("Error: Saldo insuficiente.");
        }

        // 2. MATEMÁTICAS CON BIGDECIMAL: Usamos subtract() y add()
        origen.setSaldo(origen.getSaldo().subtract(monto));
        destino.setSaldo(destino.getSaldo().add(monto));

        // 3. Generamos el comprobante
        Transferencia comprobante = new Transferencia();
        comprobante.setCuentaOrigen(origen);
        comprobante.setCuentaDestino(destino);
        comprobante.setSaldo(monto);
        comprobante.setFecha(LocalDate.now());

        

        // 5. Guardamos las actualizaciones en la base de datos
        this.cuentaRepository.actualizar(origen);
        this.cuentaRepository.actualizar(destino);
        this.transferenciaRepository.crear(comprobante);
        
        System.out.println("Transferencia de $" + monto + " realizada con éxito.");
    }

}
