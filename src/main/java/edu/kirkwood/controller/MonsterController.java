package edu.kirkwood.controller;

import java.io.IOException;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import edu.kirkwood.service.EncounterService;
import edu.kirkwood.service.MonsterService;

@Controller
public class MonsterController {

    private final MonsterService monsterService;
    private final EncounterService encounterService;

    public MonsterController(MonsterService monsterService, EncounterService encounterService) {
        this.monsterService = monsterService;
        this.encounterService = encounterService;
    }

    @GetMapping("/")
    public String home() {
        return "redirect:/monsters";
    }

    @GetMapping("/monsters")
    public String search(@RequestParam(name = "q", required = false) String q, Model model) {
        model.addAttribute("q", q);
        model.addAttribute("results", monsterService.search(q));
        return "search";
    }

    @GetMapping("/monsters/{index}")
    public String detail(@PathVariable("index") String index, Model model) throws IOException {
        model.addAttribute("monster", monsterService.getMonster(index).orElse(null));
        model.addAttribute("encounters", encounterService.list());
        return "monster";
    }
}