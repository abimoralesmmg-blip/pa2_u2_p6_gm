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

    public void realizarTransferencia ( Integer idOrigen, Integer idDestino, BigDecimal monto){
        CuentaBancaria origen = this.cuentaRepository.buscarId(idOrigen);
        CuentaBancaria destino = this.cuentaRepository.buscarId(idDestino);

        if (origen == null || destino == null) {
            throw new RuntimeException("Error: Una de las cuentas no existe.");
        }
        
        // compareTo devuelve -1 si el origen es MENOR que el monto
        if (origen.getMonto().compareTo(monto) < 0) {
            throw new RuntimeException("Error: Saldo insuficiente en la cuenta origen.");
        }

        // Sumar o restar saldos
        origen.setMonto(origen.getMonto().subtract(monto));
        destino.setMonto(destino.getMonto().add(monto));

        // Creamos la transferencia
        Transferencia comprobante = new Transferencia();
        comprobante.setMonto(monto);
        comprobante.setFecha(LocalDate.now());

        // AÑADIMOS LAS CUENTAS A LAS LISTAS DE LA TRANSFERENCIA
        comprobante.getCuentasOrigen().add(origen);
        comprobante.getCuentasDestino().add(destino);

        // Guardamos las actualizaciones y el comprobante
        this.cuentaRepository.actualizar(origen);
        this.cuentaRepository.actualizar(destino);
        this.transferenciaRepository.crear(comprobante);
        
        System.out.println("Transferencia de $" + monto + " realizada con éxito.");


    }

}
