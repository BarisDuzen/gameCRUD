package com.oyun.servicesImpl;

import com.oyun.dao.GameDao;
import com.oyun.entities.Game;
import com.oyun.services.GameServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GameServicesImpl implements GameServices {

    @Autowired
    GameDao gameDao;

    public List<Game> list() {
        return gameDao.list();
    }

    public boolean saveGame(Game game) {
        return gameDao.saveGame(game);
    }

    public Game getGame(int id) {
        return gameDao.getGame(id);
    }

    public boolean updateGame(Game game) {
        return gameDao.updateGame(game);
    }

    public void removeGame(int id) {
        gameDao.removeGame(id);
    }

    public boolean delete(Game game) {
        return gameDao.delete(game);
    }
}