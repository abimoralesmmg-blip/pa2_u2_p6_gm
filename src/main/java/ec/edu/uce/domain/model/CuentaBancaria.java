package ec.edu.uce.domain.model;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table (name = "cuenta_bancaria")
public class CuentaBancaria {

   @Id
    @SequenceGenerator(name = "seq_cuenta_generador", sequenceName = "seq_cuenta", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_cuenta_generador")
    @Column(name = "cuen_id")
    private Integer id;

    @Column(name = "cuen_numero_cuenta")
    private String numeroCuenta;

    @Column(name = "cuen_monto")
    private BigDecimal monto;

    // Lado inverso: Apunta a las listas que están en Transferencia
    @ManyToMany(mappedBy = "cuentasOrigen", fetch = FetchType.EAGER)
    private List<Transferencia> transferenciasEnviadas = new ArrayList<>();

    @ManyToMany(mappedBy = "cuentasDestino", fetch = FetchType.EAGER)
    private List<Transferencia> transferenciasRecibidas = new ArrayList<>();

    //setters and getters

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    public void setNumeroCuenta(String numeroCuenta) {
        this.numeroCuenta = numeroCuenta;
    }

    public BigDecimal getMonto() {
        return monto;
    }

    public void setMonto(BigDecimal monto) {
        this.monto = monto;
    }

    public List<Transferencia> getTransferenciasEnviadas() {
        return transferenciasEnviadas;
    }

    public void setTransferenciasEnviadas(List<Transferencia> transferenciasEnviadas) {
        this.transferenciasEnviadas = transferenciasEnviadas;
    }

    public List<Transferencia> getTransferenciasRecibidas() {
        return transferenciasRecibidas;
    }

    public void setTransferenciasRecibidas(List<Transferencia> transferenciasRecibidas) {
        this.transferenciasRecibidas = transferenciasRecibidas;
    }

    // toString
    @Override
    public String toString() {
        return "CuentaBancaria [id=" + id + ", numeroCuenta=" + numeroCuenta + ", monto=" + monto + "]";
    }

    
   
    


}
