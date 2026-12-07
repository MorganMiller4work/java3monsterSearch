package edu.kirkwood.controller;

import java.io.IOException;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import edu.kirkwood.service.MonsterService;

@Controller
public class AdminController {

    private final MonsterService monsterService;

    public AdminController(MonsterService monsterService) {
        this.monsterService = monsterService;
    }

    @GetMapping("/admin/import")
    @ResponseBody
    public String importMonsters(@RequestParam(name = "limit", defaultValue = "50") int limit) throws IOException {
        return monsterService.importMonsters(limit);
    }

    @GetMapping("/admin/refresh")
    @ResponseBody
    public String refreshMonsters(@RequestParam(name = "limit", defaultValue = "50") int limit) {
        return monsterService.refreshMonsters(limit);
    }
}