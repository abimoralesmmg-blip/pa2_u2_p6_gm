package ec.edu.uce.domain.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "pelicula")
public class Pelicula {

    @Id
    @SequenceGenerator ( name = "seq_pelicula_generador", sequenceName = "seq_pelicula", allocationSize = 1)
    @GeneratedValue (strategy = GenerationType.SEQUENCE, generator = "seq_pelicula_generador")
    @Column (name = "peli_id")
    private Integer id;

    @Column(name = "peli_titulo")
    private String titulo;

    @Column (name = "peli_duracion")
    private Double duracion;

    @ManyToOne
    private EstudioAnimacion estudio;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public Double getDuracion() {
        return duracion;
    }

    public void setDuracion(Double duracion) {
        this.duracion = duracion;
    }

    public EstudioAnimacion getEstudio() {
        return estudio;
    }

    public void setEstudio(EstudioAnimacion estudio) {
        this.estudio = estudio;
    }

    



}
