package com.oyun.controllers;

import com.oyun.entities.Game;
import com.oyun.services.GameServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;

import java.util.List;

@Controller
@RequestMapping(value = "games")
public class GameController {

    @Autowired
    GameServices gameServices;

    // Oyun ekleme formu
    @RequestMapping(value = "/getPageGameAdd", method = RequestMethod.GET)
    public ModelAndView getPageGameAdd() {
        ModelAndView view = new ModelAndView("addGame");
        view.addObject("game", new Game());
        return view;
    }

    // Yeni oyun kaydet
    @RequestMapping(value = "/save", method = RequestMethod.POST)
    public String saveGame(@ModelAttribute("game") Game game) {
        gameServices.saveGame(game);
        return "redirect:/games/list";
    }

    // Tüm oyunları listele
    @RequestMapping(value = "/list", method = RequestMethod.GET)
    public ModelAndView getAll(Game game) {
        ModelAndView view = new ModelAndView("homePage");
        List<Game> data = gameServices.list();
        view.addObject("datas", data);
        return view;
    }

    // Oyun sil
    @RequestMapping(value = "/gameDelete/{id}")
    public String delete(@PathVariable("id") int id) {
        gameServices.removeGame(id);
        return "redirect:/games/list";
    }

    // Düzenleme formunu aç
    @RequestMapping("/edit/{id}")
    public String editGame(@PathVariable("id") int id, Model model) {
        model.addAttribute("game", gameServices.getGame(id));
        return "editGame";
    }

    // Oyunu güncelle
    @RequestMapping(value = "/update", method = RequestMethod.POST)
    public String updateGame(@ModelAttribute("game") Game game) {
        gameServices.updateGame(game);
        return "redirect:/games/list";
    }
}