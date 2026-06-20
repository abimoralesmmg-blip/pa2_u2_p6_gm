package ec.edu.uce.infraestucture.repository;

import ec.edu.uce.domain.model.Playlist;
import ec.edu.uce.domain.repository.PlaylistRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class PlaylistRepositoryImpl implements PlaylistRepository{

    @Inject
    private EntityManager em;

    @Override
    public void crear(Playlist playlist) {
        this.em.persist(playlist);
    }

    @Override
    public Playlist buscarPorId(Integer id) {
        return this.em.find(Playlist.class, id);
    }

}
