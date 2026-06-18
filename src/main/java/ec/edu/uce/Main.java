package ec.edu.uce;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;


import ec.edu.uce.application.service.EstudioAnimacionService;
import ec.edu.uce.application.service.UsuarioService;
import ec.edu.uce.domain.model.Dispositivo;
import ec.edu.uce.domain.model.EstudioAnimacion;
import ec.edu.uce.domain.model.Pelicula;
import ec.edu.uce.domain.model.Usuario;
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
        private EstudioAnimacionService estudioAnimacionService;

        @Inject 
        private UsuarioService usuarioService;

        
        @Override
        public int run(String... args) {
                                      
          System.out.println("Deber 13 Colecciones - OneToMany");
          System.out.println("Ejercicio 1");

          EstudioAnimacion estudio = new EstudioAnimacion();
          estudio.setNombre("Pixar");
          estudio.setPaisOrigen("EEUU");


          Pelicula p1= new Pelicula();
          p1.setTitulo("Monsters, Inc.");
          p1.setDuracion(1.60);
          p1.setEstudio(estudio);

          Pelicula p2= new Pelicula();
          p2.setTitulo("Ratatouille");
          p2.setDuracion(1.60);
          p2.setEstudio(estudio);

          List <Pelicula> peliculas = new ArrayList<>();
          peliculas.add(p1);
          peliculas.add(p2);

          estudio.setPeliculas(peliculas);
          this.estudioAnimacionService.guardar(estudio);


          System.out.println("Ejercicio 2");

          Usuario u = new Usuario();
          u.setNombre("Gene");

          Dispositivo d1= new Dispositivo();
          d1.setNombre("Omen");
          d1.setTipo("Laptop");
          d1.setUsuario(u);

          Dispositivo d2= new Dispositivo();
          d2.setNombre("Dell");
          d2.setTipo("Laptop");
          d2.setUsuario(u);

          List <Dispositivo> dispositivos = new ArrayList<>();
          dispositivos.add(d1);
          dispositivos.add(d2);

          u.setDispositivos(dispositivos);
          this.usuarioService.guardar(u);

             return 0;
        }
    }
}