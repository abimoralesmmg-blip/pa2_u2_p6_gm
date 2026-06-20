package ec.edu.uce.application.service;

import ec.edu.uce.domain.model.Playlist;
import ec.edu.uce.domain.repository.PlaylistRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class PlaylistService {

    @Inject
    private PlaylistRepository playlistRepository;

    public void guardar (Playlist playlist){
        this.playlistRepository.crear(playlist);
    }

    public Playlist buscarPorId (Integer id){
        return this.playlistRepository.buscarPorId(id);
    }

}
