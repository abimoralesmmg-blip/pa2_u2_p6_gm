package ec.edu.uce.domain.model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = " ciudadano")

public class Ciudadano {

    @Id
    @SequenceGenerator ( name = "seq_ciu_gener", sequenceName = "seq_ciu", allocationSize = 1)
    @GeneratedValue (strategy = GenerationType.SEQUENCE, generator = "seq_cui_gener")
    @Column(name = "ciu_id")
    private Integer id;

    @Column(name = "ciu_nombre")
    private String nombre;

    @Column(name = "ciu_fecha")
    private LocalDateTime fechayHora;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public LocalDateTime getFechayHora() {
        return fechayHora;
    }

    public void setFechayHora(LocalDateTime fechayHora) {
        this.fechayHora = fechayHora;
    }

    @Override
    public String toString() {
        return "Ciudadano [id=" + id + ", nombre=" + nombre + ", fechayHora=" + fechayHora + "]";
    }

    

}
