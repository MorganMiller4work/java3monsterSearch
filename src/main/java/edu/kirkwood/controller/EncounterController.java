package edu.kirkwood.controller;

import java.io.IOException;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import edu.kirkwood.model.sql.EncounterEntity;
import edu.kirkwood.service.EncounterService;

@Controller
@RequestMapping("/encounters")
public class EncounterController {

    private final EncounterService encounterService;

    public EncounterController(EncounterService encounterService) {
        this.encounterService = encounterService;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("rows", encounterService.listSummaries());
        return "encounters";
    }

    @GetMapping("/new")
    public String newForm() {
        return "encounter-form";
    }

    @PostMapping
    public String create(@RequestParam("name") String name,
                         @RequestParam("partySize") int partySize,
                         @RequestParam("partyLevel") int partyLevel,
                         @RequestParam(name = "notes", required = false) String notes) {
        EncounterEntity saved = encounterService.create(name, partySize, partyLevel, notes);
        return "redirect:/encounters/" + saved.getId();
    }

    @GetMapping("/{id}")
    public String detail(@PathVariable("id") int id, Model model) {
        EncounterEntity encounter = encounterService.get(id).orElse(null);
        model.addAttribute("encounter", encounter);
        if (encounter != null) {
            model.addAttribute("summary", encounterService.summary(id));
        }
        return "encounter";
    }

    @PostMapping("/add")
    public String addMonster(@RequestParam("encounterId") int encounterId,
                             @RequestParam("monsterIndex") String monsterIndex,
                             @RequestParam(name = "quantity", defaultValue = "1") int quantity) throws IOException {
        encounterService.addMonster(encounterId, monsterIndex, quantity);
        return "redirect:/encounters/" + encounterId;
    }

    @PostMapping("/{id}/remove/{emId}")
    public String removeMonster(@PathVariable("id") int id, @PathVariable("emId") int emId) {
        encounterService.removeMonster(id, emId);
        return "redirect:/encounters/" + id;
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable("id") int id) {
        encounterService.delete(id);
        return "redirect:/encounters";
    }
}
