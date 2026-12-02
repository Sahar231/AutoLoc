package tn.esprit.autoloc.service;

import java.math.BigDecimal;
import java.util.List;
import tn.esprit.autoloc.domain.Vehicule;

public interface IVehiculeService {
    Vehicule create(Vehicule vehicule);
    Vehicule findById(Long id);
    List<Vehicule> findAll();
    Vehicule update(Long id, Vehicule vehicule);
    void deleteById(Long id);
    Vehicule affecterVehicule(Long idVehicule, Long idAgence);
    Vehicule affecterEquipement(Long idVehicule, Long idEquipement);
    Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement);

    List<Vehicule> findByMarque(String marque);
    List<Vehicule> findByCategorie(String categorie);
    List<Vehicule> findByStatut(String statut);
    List<Vehicule> findByMarqueContaining(String marque);
    List<Vehicule> findByModeleStartingWith(String modele);
    List<Vehicule> findByTarifGreaterThan(BigDecimal tarif);
    List<Vehicule> findByTarifLessThan(BigDecimal tarif);
    List<Vehicule> findByTarifGreaterThanEqual(BigDecimal tarif);
    List<Vehicule> findByMarqueAndStatut(String marque, String statut);
    List<Vehicule> findByCategories(List<String> categories);
    List<Vehicule> findByMarqueAndTarifLessThan(String marque, BigDecimal tarif);
    List<Vehicule> findAvailableSortedByTarifAsc();
    List<Vehicule> findAllSortedByTarifDesc();
}
