package ec.edu.uce.domain.model;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table (name = "playlist")
public class Playlist {

    @Id
    @SequenceGenerator(name = "seq_playlist_generador", sequenceName = "seq_playlist",allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_playlist_generador")
    @Column (name = "play_id")
    private Integer id;

    @Column (name = "play_nombre")
    private String nombre;

    @ManyToMany (cascade =  CascadeType.ALL, fetch = FetchType.EAGER)
    @JoinTable (name = "play_cancion",
                joinColumns = @JoinColumn(name ="plca_id_playlist"),
                inverseJoinColumns = @JoinColumn (name = "plca_id_cancion") )
    private List<Cancion> canciones;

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

    public List<Cancion> getCanciones() {
        return canciones;
    }

    public void setCanciones(List<Cancion> canciones) {
        this.canciones = canciones;
    }

    

}
