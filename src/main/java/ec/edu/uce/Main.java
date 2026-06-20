package ec.edu.uce;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import ec.edu.uce.application.service.AlumnoService;
import ec.edu.uce.application.service.CancionService;
import ec.edu.uce.application.service.CiudadanoService;
import ec.edu.uce.application.service.ClienteService;
import ec.edu.uce.application.service.EmpleadoService;
import ec.edu.uce.application.service.EstudianteService;
import ec.edu.uce.application.service.MateriaService;
import ec.edu.uce.application.service.PlaylistService;
import ec.edu.uce.application.service.ProfesorService;
import ec.edu.uce.domain.model.Alumno;
import ec.edu.uce.domain.model.Cancion;
import ec.edu.uce.domain.model.Ciudadano;
import ec.edu.uce.domain.model.Cliente;
import ec.edu.uce.domain.model.Empleado;
import ec.edu.uce.domain.model.Estudiante;
import ec.edu.uce.domain.model.Materia;
import ec.edu.uce.domain.model.Pedido;
import ec.edu.uce.domain.model.Playlist;
import ec.edu.uce.domain.model.Profesor;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main {

    public static void main(String... args) {
        Quarkus.run(App.class, args);
    }

    public static class App implements QuarkusApplication {

        
        @Inject
        private PlaylistService playlistService;

        @Inject
        private CancionService cancionService;
        
        
        @Override
        public int run(String... args) {

            System.out.println( "DEBER 14");

            System.out.println(" Crenado PlayList con canciones");
            Playlist p = new Playlist();
            p.setNombre("Estudio de Software Mix");

            Cancion c1 = new Cancion();
            c1.setTitulo("When We're High");
            c1.setArtista("LP");

            Cancion c2 = new Cancion();
            c2.setTitulo("Lo-Fi Coding Beats");
            c2.setArtista("Synth Wave Prod");


            //seteamos la lista de canciones con playlist
            p.setCanciones(List.of(c1,c2));
            this.playlistService.guardar(p);


            System.out.println("canciones a lista");

            Cancion c3 = new Cancion();
            c3.setTitulo("Deep Focus Ambient");
            c3.setArtista("Chill Study");

            Playlist p1 = new Playlist();
            p1.setNombre("Consen Total");
            p1.setCanciones(List.of(c3));

            Playlist p2 = new Playlist();
            p2.setNombre("Riot");
            p2.setCanciones(List.of(c3));


            // ponemos lista a cancion
            c3.setPlaylists(List.of(p1,p2));
            this.cancionService.guardar(c3);



            System.out.println("Buscar Playlis por id e imprimir sus canciones ");
            
            Integer idPorBuscar = 1;

            Playlist playBuscar = this.playlistService.buscarPorId(idPorBuscar);

            if(playBuscar != null){
                System.out.println("PlayList encontrado" + playBuscar.getNombre());
                System.out.println("Lista de canciones de esta playList");
                for (Cancion c : playBuscar.getCanciones()){
                    System.out.println( "*"+c.getId()+c.getTitulo()+ c.getArtista());

                }
            }else {
                System.out.println(" No se encontro la playList");
            }

          
            System.out.println( "Buscar cancion id e imprimir playlist q pertence esa cancion");
            Integer idCancion = 1;
            Cancion ca = this.cancionService.buscarPorId(idCancion);

            if( ca != null){
                System.out.println( "Se encontro cancion "+ ca.getTitulo());
                System.out.println( "Lista de playList");
                for (Playlist pl : ca.getPlaylists()){
                    System.out.println( "*"+ pl.getId()+pl.getNombre() );
                }
            }else{
                System.out.println("No se encontro cancion");
            }

        return 0;
    }
}
}
