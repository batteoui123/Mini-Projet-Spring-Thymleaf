package labs.pm.school.controller;





import labs.pm.school.Services.EleveService;
import labs.pm.school.Services.FiliereService;
import labs.pm.school.entities.Eleve;
import labs.pm.school.entities.Cours;
import labs.pm.school.Services.CoursService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/eleves")
public class EleveController {

    private final EleveService eleveService;
    private final FiliereService filiereService;
    private final CoursService coursService;

    public EleveController(EleveService eleveService, FiliereService filiereService, CoursService coursService) {
        this.eleveService = eleveService;
        this.filiereService = filiereService;
        this.coursService = coursService;
    }

    @GetMapping
    public String listEleves(@RequestParam(name = "filiereId", required = false) Long filiereId,
                             Model model) {

        List<Eleve> eleves;
        if (filiereId != null) {
            eleves = eleveService.getElevesByFiliere(filiereId);
        } else {
            eleves = eleveService.getAllEleves();
        }

        model.addAttribute("eleves", eleves);
        model.addAttribute("filieres", filiereService.getAllFilieres());
        model.addAttribute("selectedFiliereId", filiereId);

        return "eleves/list";
    }

    // Formulaire création
    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("eleve", new Eleve());
        model.addAttribute("filieres", filiereService.getAllFilieres());
        return "eleves/form";
    }

    // Enregistrer (create / update)
    @PostMapping("/save")
    public String saveEleve(@ModelAttribute Eleve eleve) {
        eleveService.saveEleve(eleve);
        return "redirect:/eleves";
    }

    // Formulaire édition
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Eleve eleve = eleveService.getEleveById(id);
        model.addAttribute("eleve", eleve);
        model.addAttribute("filieres", filiereService.getAllFilieres());
        return "eleves/form";
    }

    // Supprimer
    @GetMapping("/delete/{id}")
    public String deleteEleve(@PathVariable Long id) {
        eleveService.deleteEleve(id);
        return "redirect:/eleves";
    }

    // Détails
    @GetMapping("/details/{id}")
    public String showDetails(@PathVariable Long id, Model model) {
        Eleve eleve = eleveService.getEleveById(id);
        model.addAttribute("eleve", eleve);
        model.addAttribute("allCours", coursService.getAllCours());
        return "eleves/detail";
    }

    // Affecter cours
    @PostMapping("/{eleveId}/cours/add")
    public String affecterCours(@PathVariable Long eleveId, @RequestParam Long coursId) {
        eleveService.affecterCours(eleveId, coursId);
        return "redirect:/eleves/details/" + eleveId;
    }

    // Retirer cours
    @GetMapping("/{eleveId}/cours/remove/{coursId}")
    public String retirerCours(@PathVariable Long eleveId, @PathVariable Long coursId) {
        eleveService.retirerCours(eleveId, coursId);
        return "redirect:/eleves/details/" + eleveId;
    }
}
