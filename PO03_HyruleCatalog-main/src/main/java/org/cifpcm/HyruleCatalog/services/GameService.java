package org.cifpcm.HyruleCatalog.services;

import org.cifpcm.HyruleCatalog.exceptions.GameNotFoundException;
import org.cifpcm.HyruleCatalog.interfaces.IGameService;
import org.cifpcm.HyruleCatalog.models.Game;
import org.cifpcm.HyruleCatalog.repositories.GameRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GameService implements IGameService {
    @Autowired
    private GameRepository gr;

    @Override
    public List<Game> getGames() {
        return gr.findAll();
    }
    @Override
    public List<Game> findAll() {
        return gr.findAllByOrderByPopularityDesc();
    }

    @Override
    public Game getGame(int id) {
        try {
            return gr.findById(id).orElseThrow(() -> new GameNotFoundException("Game not found"));
        } catch (GameNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Game editGame(Game game) {
        return gr.save(game);
    }
}
