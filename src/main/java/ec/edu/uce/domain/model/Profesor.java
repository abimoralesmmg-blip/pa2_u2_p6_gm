package ec.edu.uce.domain.model;

import java.time.LocalDate;

import jakarta.inject.Named;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "profesor")
@NamedQueries({
@NamedQuery(name ="Profesor.buscarPorApellidoDiferente", query="SELECT p FROM Profesor p WHERE p.nombre <> p.apellido"),
@NamedQuery(name="Profesor.buscarSinPasatiempo",query="SELECT p FROM Profesor p WHERE p.pasatiempo IS NULL"),
@NamedQuery(name="Profesor.buscarMayorSueldoSinMateria",query="SELECT p FROM Profesor p WHERE p.sueldo >= :sueldo AND p.genero =:genero AND LOWER (p.materia) NOT LIKE LOWER(:materia)"),
@NamedQuery(name ="Profesor.calcularNominaTotal", query ="SELECT SUM(p.sueldo) FROM Profesor p ")
})
public class Profesor {

    @Id
    @SequenceGenerator (name = "seq_profesor_generador", sequenceName ="seq_profesor", allocationSize =1)
    @GeneratedValue (strategy = GenerationType.SEQUENCE, generator ="seq_profesor_generador")
    @Column(name = "prof_id")
    private Integer id;

    @Column(name = "prof_nombre")
    private String nombre;

    @Column(name = "prof_apellido")
    private String apellido;

    @Column(name = "prof_materia")
    private String materia;

    @Column(name = "prof_fecha_nacimiento")
    private LocalDate fechaNacimiento;

    @Column(name = "prof_genero")
    private String genero;

    @Column(name = "prof_sueldo")
    private Double sueldo ;

    @Column(name = "prof_pasatiempo")
    private String pasatiempo ;

    //setters y getters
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

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getMateria() {
        return materia;
    }

    public void setMateria(String materia) {
        this.materia = materia;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public Double getSueldo() {
        return sueldo;
    }

    public void setSueldo(Double sueldo) {
        this.sueldo = sueldo;
    }

    public String getPasatiempo() {
        return pasatiempo;
    }

    public void setPasatiempo(String pasatiempo) {
        this.pasatiempo = pasatiempo;
    }




    
    @Override
    public String toString() {
        return "Profesor [id=" + id + ", nombre=" + nombre + ", apellido=" + apellido + ", materia=" + materia
                + ", fechaNacimiento=" + fechaNacimiento + ", genero=" + genero + ", sueldo=" + sueldo + "]";
    }

    
    
    


    

}
