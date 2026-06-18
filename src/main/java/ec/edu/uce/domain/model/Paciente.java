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
@Table(name = "paciente")
public class Paciente {

    @Id
    @SequenceGenerator ( name = "seq_paci_gener", sequenceName = "seq_paci", allocationSize = 1)
    @GeneratedValue (strategy = GenerationType.SEQUENCE, generator = "seq_paci_gener")
    @Column(name = "paci_id")
    private Integer id;

    @Column(name = "pac_sintoma")
    private String sintoma;

    @ManyToMany
    @JoinTable(
        name = "paciente_medico", joinColumns = @JoinColumn(name = "pame_id_paciente"),inverseJoinColumns = @JoinColumn(name = "pame_id_medico")
    )
    private List<Medico> medicos;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getSintoma() {
        return sintoma;
    }

    public void setSintoma(String sintoma) {
        this.sintoma = sintoma;
    }

    public List<Medico> getMedicos() {
        return medicos;
    }

    public void setMedicos(List<Medico> medicos) {
        this.medicos = medicos;
    } 
    

}
