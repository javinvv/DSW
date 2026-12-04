package org.cifpcm.HyruleCatalog.interfaces;

import org.cifpcm.HyruleCatalog.exceptions.GameNotFoundException;
import org.cifpcm.HyruleCatalog.models.Game;

import java.util.List;

public interface IGameService {
    public List<Game> getGames();
    public List<Game> findAll();
    public Game getGame(int id) throws GameNotFoundException;

    public Game editGame(Game game);
}
