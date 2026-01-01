package labs.pm.school.controller;


import labs.pm.school.Services.CoursService;
import labs.pm.school.Services.EleveService;
import labs.pm.school.Services.FiliereService;
import labs.pm.school.entities.Cours;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/cours")
public class CoursController {

    private final CoursService coursService;
    private final FiliereService filiereService;
    private final EleveService eleveService;

    public CoursController(CoursService coursService,
                           FiliereService filiereService,
                           EleveService eleveService) {
        this.coursService = coursService;
        this.filiereService = filiereService;
        this.eleveService = eleveService;
    }

    @GetMapping
    public String listCours(@RequestParam(name = "filiereId", required = false) Long filiereId,
                            Model model) {

        List<Cours> coursList;
        if (filiereId != null) {
            coursList = coursService.getCoursByFiliere(filiereId);
        } else {
            coursList = coursService.getAllCours();
        }

        model.addAttribute("coursList", coursList);
        model.addAttribute("filieres", filiereService.getAllFilieres());
        model.addAttribute("selectedFiliereId", filiereId);

        return "cours/list";
    }


    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("cours", new Cours());
        model.addAttribute("filieres", filiereService.getAllFilieres());
        model.addAttribute("eleves", eleveService.getAllEleves());
        return "cours/form";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Cours cours = coursService.getCoursById(id);
        model.addAttribute("cours", cours);
        model.addAttribute("filieres", filiereService.getAllFilieres());
        model.addAttribute("eleves", eleveService.getAllEleves());
        return "cours/form";
    }

    @PostMapping("/save")
    public String saveCours(@ModelAttribute Cours cours) {
        coursService.saveCours(cours);
        return "redirect:/cours";
    }

    @GetMapping("/delete/{id}")
    public String deleteCours(@PathVariable Long id) {
        coursService.deleteCours(id);
        return "redirect:/cours";
    }
}
