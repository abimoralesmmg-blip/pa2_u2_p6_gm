package ec.edu.uce.domain.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;

import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table (name = "transferencia")
public class Transferencia {

@Id
    @SequenceGenerator(name = "seq_transferencia_generador", sequenceName = "seq_transferencia", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_transferencia_generador")
    @Column(name = "tran_id")
    private Integer id;

    
    @ManyToMany
    @JoinTable(
        name = "transferencia_origen",
        joinColumns = @JoinColumn(name = "fk_transferencia_id"),
        inverseJoinColumns = @JoinColumn(name = "fk_cuenta_origen_id")
    )
    private List<CuentaBancaria> cuentasOrigen = new ArrayList<>();

    @ManyToMany
    @JoinTable(
        name = "transferencia_destino",
        joinColumns = @JoinColumn(name = "fk_transferencia_id"),
        inverseJoinColumns = @JoinColumn(name = "fk_cuenta_destino_id")
    )
    private List<CuentaBancaria> cuentasDestino = new ArrayList<>();

    @Column(name = "tran_monto")
    private BigDecimal monto;

    @Column(name = "tran_fecha")
    private LocalDate fecha;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public List<CuentaBancaria> getCuentasOrigen() {
        return cuentasOrigen;
    }

    public void setCuentasOrigen(List<CuentaBancaria> cuentasOrigen) {
        this.cuentasOrigen = cuentasOrigen;
    }

    public List<CuentaBancaria> getCuentasDestino() {
        return cuentasDestino;
    }

    public void setCuentasDestino(List<CuentaBancaria> cuentasDestino) {
        this.cuentasDestino = cuentasDestino;
    }

    public BigDecimal getMonto() {
        return monto;
    }

    public void setMonto(BigDecimal monto) {
        this.monto = monto;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    //getters and setters
    


}
