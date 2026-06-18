package ec.edu.uce.domain.model;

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
@Table (name = "programador")
public class Programador {

    @Id
    @SequenceGenerator ( name = "seq_progra_gener", sequenceName = "seq_progra", allocationSize = 1)
    @GeneratedValue (strategy = GenerationType.SEQUENCE, generator = "seq_progra_gener")
    @Column(name = "progra_id")
    private Integer id;

    @Column(name = "progra_nombre")
    private String nombre;

    @ManyToMany
    @JoinTable (name = "programador_proyecto", joinColumns = @JoinColumn (name ="prpr-id_programador"), inverseJoinColumns = @JoinColumn (name = "prpr_id_proyecto"))
    private List <Proyecto> proyectos;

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

    public List<Proyecto> getProyectos() {
        return proyectos;
    }

    public void setProyectos(List<Proyecto> proyectos) {
        this.proyectos = proyectos;
    }



}
