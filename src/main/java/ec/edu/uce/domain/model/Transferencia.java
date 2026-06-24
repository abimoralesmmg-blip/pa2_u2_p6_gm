package ec.edu.uce.domain.model;

import java.math.BigDecimal;
import java.time.LocalDate;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;

import jakarta.persistence.ManyToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table (name = "transferencia")
public class Transferencia {

    @Id
    @SequenceGenerator (name = "seq_transferencia_generador",sequenceName = "seq_transferencia", allocationSize = 1)
    @GeneratedValue (strategy = GenerationType.SEQUENCE, generator = "seq_transferencia_generador")
    @Column (name = "tran_id")
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "trans_cuenta_origen_id") 
    private CuentaBancaria cuentaOrigen;

    @ManyToOne
    @JoinColumn(name = "trans_cuenta_destino_id") 
    private CuentaBancaria cuentaDestino;

    @Column (name = "tran_monto")
    private BigDecimal saldo;
    
    @Column (name = "tran_fecha")
    private LocalDate fecha;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public CuentaBancaria getCuentaOrigen() {
        return cuentaOrigen;
    }

    public void setCuentaOrigen(CuentaBancaria cuentaOrigen) {
        this.cuentaOrigen = cuentaOrigen;
    }

    public CuentaBancaria getCuentaDestino() {
        return cuentaDestino;
    }

    public void setCuentaDestino(CuentaBancaria cuentaDestino) {
        this.cuentaDestino = cuentaDestino;
    }

    

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public BigDecimal getSaldo() {
        return saldo;
    }

    public void setSaldo(BigDecimal saldo) {
        this.saldo = saldo;
    }

    


}
