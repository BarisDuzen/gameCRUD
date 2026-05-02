package com.oyun.dao;

import com.oyun.entities.Game;
import java.util.List;

public interface GameDao {

    public List<Game> list();

    public boolean saveGame(Game game);

    public Game getGame(int id);

    public boolean updateGame(Game game);

    public void removeGame(int id);

    public boolean delete(Game game);
}