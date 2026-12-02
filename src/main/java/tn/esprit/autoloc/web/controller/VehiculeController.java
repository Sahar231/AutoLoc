package tn.esprit.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.math.BigDecimal;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestParam;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.service.IVehiculeService;

@RestController
@RequestMapping("/vehicules")
@RequiredArgsConstructor
@Tag(name = "Véhicules", description = "Gestion des véhicules")
public class VehiculeController {

    private final IVehiculeService vehiculeService;

    @GetMapping
    @Operation(summary = "Lister les véhicules")
    @ApiResponse(responseCode = "200", description = "Liste des véhicules")
    public List<Vehicule> findAll() {
        return vehiculeService.findAll();
    }

    @GetMapping("/recherche/marque")
    public List<Vehicule> findByMarque(@RequestParam String marque) {
        return vehiculeService.findByMarque(marque);
    }

    @GetMapping("/recherche/categorie")
    public List<Vehicule> findByCategorie(@RequestParam String categorie) {
        return vehiculeService.findByCategorie(categorie);
    }

    @GetMapping("/recherche/statut")
    public List<Vehicule> findByStatut(@RequestParam String statut) {
        return vehiculeService.findByStatut(statut);
    }

    @GetMapping("/recherche/marque-contenant")
    public List<Vehicule> findByMarqueContaining(@RequestParam String marque) {
        return vehiculeService.findByMarqueContaining(marque);
    }

    @GetMapping("/recherche/modele-commencant")
    public List<Vehicule> findByModeleStartingWith(@RequestParam String modele) {
        return vehiculeService.findByModeleStartingWith(modele);
    }

    @GetMapping("/recherche/tarif-superieur")
    public List<Vehicule> findByTarifGreaterThan(@RequestParam BigDecimal tarif) {
        return vehiculeService.findByTarifGreaterThan(tarif);
    }

    @GetMapping("/recherche/tarif-inferieur")
    public List<Vehicule> findByTarifLessThan(@RequestParam BigDecimal tarif) {
        return vehiculeService.findByTarifLessThan(tarif);
    }

    @GetMapping("/recherche/tarif-superieur-ou-egal")
    public List<Vehicule> findByTarifGreaterThanEqual(@RequestParam BigDecimal tarif) {
        return vehiculeService.findByTarifGreaterThanEqual(tarif);
    }

    @GetMapping("/recherche/marque-et-statut")
    public List<Vehicule> findByMarqueAndStatut(@RequestParam String marque, @RequestParam String statut) {
        return vehiculeService.findByMarqueAndStatut(marque, statut);
    }

    @GetMapping("/recherche/categories")
    public List<Vehicule> findByCategories(@RequestParam List<String> categories) {
        return vehiculeService.findByCategories(categories);
    }

    @GetMapping("/recherche/marque-et-tarif")
    public List<Vehicule> findByMarqueAndTarifLessThan(
            @RequestParam String marque, @RequestParam BigDecimal tarif) {
        return vehiculeService.findByMarqueAndTarifLessThan(marque, tarif);
    }

    @GetMapping("/recherche/disponibles-tarif-croissant")
    public List<Vehicule> findAvailableSortedByTarifAsc() {
        return vehiculeService.findAvailableSortedByTarifAsc();
    }

    @GetMapping("/recherche/tarif-decroissant")
    public List<Vehicule> findAllSortedByTarifDesc() {
        return vehiculeService.findAllSortedByTarifDesc();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Consulter un véhicule")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Véhicule trouvé"),
        @ApiResponse(responseCode = "404", description = "Véhicule introuvable")
    })
    public Vehicule findById(@PathVariable Long id) {
        return vehiculeService.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Créer un véhicule")
    @ApiResponses({
        @ApiResponse(responseCode = "201", description = "Véhicule créé"),
        @ApiResponse(responseCode = "400", description = "Données invalides")
    })
    public Vehicule create(@RequestBody Vehicule vehicule) {
        return vehiculeService.create(vehicule);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Modifier un véhicule")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Véhicule modifié"),
        @ApiResponse(responseCode = "400", description = "Données invalides"),
        @ApiResponse(responseCode = "404", description = "Véhicule introuvable")
    })
    public Vehicule update(@PathVariable Long id, @RequestBody Vehicule vehicule) {
        return vehiculeService.update(id, vehicule);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Supprimer un véhicule")
    @ApiResponses({
        @ApiResponse(responseCode = "204", description = "Véhicule supprimé"),
        @ApiResponse(responseCode = "404", description = "Véhicule introuvable")
    })
    public void deleteById(@PathVariable Long id) {
        vehiculeService.deleteById(id);
    }

    @PutMapping("/{idVehicule}/agence/{idAgence}")
    @Operation(summary = "Affecter un véhicule à une agence")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Véhicule affecté à l'agence"),
        @ApiResponse(responseCode = "404", description = "Véhicule ou agence introuvable")
    })
    public Vehicule affecterVehicule(
            @PathVariable Long idVehicule,
            @PathVariable Long idAgence) {
        return vehiculeService.affecterVehicule(idVehicule, idAgence);
    }

    @PutMapping("/{idVehicule}/equipements/{idEquipement}")
    @Operation(summary = "Affecter un équipement à un véhicule")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Équipement affecté au véhicule"),
        @ApiResponse(responseCode = "404", description = "Véhicule ou équipement introuvable")
    })
    public Vehicule affecterEquipement(
            @PathVariable Long idVehicule,
            @PathVariable Long idEquipement) {
        return vehiculeService.affecterEquipement(idVehicule, idEquipement);
    }

    @DeleteMapping("/{idVehicule}/equipements/{idEquipement}")
    @Operation(summary = "Désaffecter un équipement d'un véhicule")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Équipement désaffecté du véhicule"),
        @ApiResponse(responseCode = "404", description = "Véhicule ou équipement introuvable")
    })
    public Vehicule desaffecterEquipement(
            @PathVariable Long idVehicule,
            @PathVariable Long idEquipement) {
        return vehiculeService.desaffecterEquipement(idVehicule, idEquipement);
    }
}
