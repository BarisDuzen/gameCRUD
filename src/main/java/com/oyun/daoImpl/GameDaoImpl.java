package com.oyun.daoImpl;

import com.oyun.dao.GameDao;
import com.oyun.entities.Game;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
@Transactional
public class GameDaoImpl implements GameDao {

    @Autowired
    SessionFactory sessionFactory;

    private static final Logger logger = LoggerFactory.getLogger(GameDaoImpl.class);

    // Tüm oyunları listele
    @SuppressWarnings("unchecked")
    public List<Game> list() {
        return sessionFactory.getCurrentSession()
                .createCriteria(Game.class).list();
    }

    // Yeni oyun kaydet
    public boolean saveGame(Game game) {
        sessionFactory.getCurrentSession().save(game);
        return true;
    }

    // ID'ye göre oyun getir
    public Game getGame(int id) {
        Session session = this.sessionFactory.getCurrentSession();
        Game game = (Game) session.get(Game.class, id);
        return game;
    }

    // Oyunu güncelle
    public boolean updateGame(Game game) {
        sessionFactory.getCurrentSession().update(game);
        return true;
    }

    // ID'ye göre oyun sil
    public void removeGame(int id) {
        Session session = this.sessionFactory.getCurrentSession();
        Game game = (Game) session.load(Game.class, id);
        if (null != game) {
            session.delete(game);
        }
        logger.info("Oyun silindi, detay: " + game);
    }

    // Nesneye göre sil
    public boolean delete(Game game) {
        try {
            sessionFactory.getCurrentSession().delete(game);
        } catch (Exception e) {
            return false;
        }
        return true;
    }
}