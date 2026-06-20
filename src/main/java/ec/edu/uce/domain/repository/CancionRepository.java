package ec.edu.uce.domain.repository;

import ec.edu.uce.domain.model.Cancion;

public interface CancionRepository {

    public void crear (Cancion cancion);
    public Cancion buscarPorId (Integer id);

}
