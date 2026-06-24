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

import jakarta.persistence.OneToMany;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table (name = "cuenta_bancaria")
public class CuentaBancaria {

    @Id
    @SequenceGenerator (name = "seq_cuenta_generador", sequenceName = "seq_cuenta",allocationSize = 1)
    @GeneratedValue (strategy = GenerationType.SEQUENCE, generator = "seq_cuenta_generador")
    @Column (name = "cuen_id")
    private Integer id;

    @Column(name = "cuen_numero_cuenta")
    private String numeroCuenta;

    @Column(name = "cuen_monto")
    private BigDecimal saldo;

    /*
    @OneToMany (mappedBy = "cuentaOrigen", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private List <Transferencia> transferenciaEnviada = new ArrayList<>();

    @OneToMany (mappedBy = "cuentaDestino", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private List <Transferencia> transferenciaRecibidas = new ArrayList<>();
*/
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

   
    public BigDecimal getSaldo() {
        return saldo;
    }

    public void setSaldo(BigDecimal saldo) {
        this.saldo = saldo;
    }

    /*
    public List<Transferencia> getTransferenciaEnviada() {
        return transferenciaEnviada;
    }

    public void setTransferenciaEnviada(List<Transferencia> transferenciaEnviada) {
        this.transferenciaEnviada = transferenciaEnviada;
    }

    public List<Transferencia> getTransferenciaRecibidas() {
        return transferenciaRecibidas;
    }

    public void setTransferenciaRecibidas(List<Transferencia> transferenciaRecibidas) {
        this.transferenciaRecibidas = transferenciaRecibidas;
    }*/

    // toString
    @Override
    public String toString() {
        return "CuentaBancaria [id=" + id + ", numeroCuenta=" + numeroCuenta + ", monto=" + saldo + "]";
    }

    
   
    


}
