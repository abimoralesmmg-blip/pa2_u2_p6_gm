package ec.edu.uce.domain.repository;

import ec.edu.uce.domain.model.Playlist;

public interface PlaylistRepository {

    public void crear (Playlist playlist);
    public Playlist buscarPorId (Integer id);

}
