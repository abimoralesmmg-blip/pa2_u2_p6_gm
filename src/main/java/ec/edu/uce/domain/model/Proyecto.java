package ec.edu.uce.domain.model;



import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;


import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table (name = "proyecto")
public class Proyecto {

    @Id
    @SequenceGenerator ( name = "seq_proye_gener", sequenceName = "seq_proye", allocationSize = 1)
    @GeneratedValue (strategy = GenerationType.SEQUENCE, generator = "seq_proye_gener")
    @Column(name = "proye_id")
    private Integer id;

    @Column(name = "proye_lenguaje")
    private String lenguaje;

    

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getLenguaje() {
        return lenguaje;
    }

    public void setLenguaje(String lenguaje) {
        this.lenguaje = lenguaje;
    }

    

    

}
