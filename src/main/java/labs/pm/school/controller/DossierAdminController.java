package labs.pm.school.controller;





import labs.pm.school.Services.DossierAdminService;
import labs.pm.school.Services.EleveService;
import labs.pm.school.entities.DossierAdministratif;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/dossiers")
public class DossierAdminController {

    private final DossierAdminService dossierService;
    private final EleveService eleveService;

    public DossierAdminController(DossierAdminService dossierService,
                                          EleveService eleveService) {
        this.dossierService = dossierService;
        this.eleveService = eleveService;
    }

    // Liste des dossiers
    @GetMapping
    public String listDossiers(Model model) {
        model.addAttribute("dossiers", dossierService.getAllDossiers());
        return "dossiers/list";
    }

    // Formulaire création
    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("dossier", new DossierAdministratif());
        model.addAttribute("eleves", eleveService.getAllEleves());
        return "dossiers/form";
    }

    // Formulaire édition
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        DossierAdministratif dossier = dossierService.getDossierById(id);
        model.addAttribute("dossier", dossier);
        model.addAttribute("eleves", eleveService.getAllEleves());
        return "dossiers/form";
    }

    // Enregistrer (create / update)
    @PostMapping("/save")
    public String saveDossier(@ModelAttribute DossierAdministratif dossier) {
        dossierService.saveDossier(dossier);
        return "redirect:/dossiers";
    }

    // Supprimer
    @GetMapping("/delete/{id}")
    public String deleteDossier(@PathVariable Long id) {
        dossierService.deleteDossier(id);
        return "redirect:/dossiers";
    }
}
