
package tn.esprit.autoloc.service;

import java.util.List;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import tn.esprit.autoloc.domain.Equipement;
import tn.esprit.autoloc.exception.ResourceNotFoundException;
import tn.esprit.autoloc.repository.IEquipementRepository;

@Service
@RequiredArgsConstructor
@Slf4j
public class EquipementServiceImpl implements IEquipementService {

    private final IEquipementRepository equipementRepository;

    // CREATE
    @Override
    public Equipement create(Equipement equipement) {

        if (equipement.getIdEquipement() != null) {
            throw new IllegalArgumentException(
                    "Un nouvel équipement ne doit pas avoir d'identifiant"
            );
        }

        validate(equipement);

        return equipementRepository.save(equipement);
    }

    // FIND BY ID
    @Override
    public Equipement findById(Long id) {

        return equipementRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Équipement", id)
                );
    }

    // FIND ALL
    @Override
    public List<Equipement> findAll() {

        return equipementRepository.findAll();
    }

    // UPDATE
    @Override
    public Equipement update(Long id, Equipement equipement) {

        Equipement existing = findById(id);

        validate(equipement);

        existing.setLibelle(equipement.getLibelle());

        return equipementRepository.save(existing);
    }

    // DELETE
    @Override
    public void deleteById(Long id) {

        if (!equipementRepository.existsById(id)) {
            throw new ResourceNotFoundException("Équipement", id);
        }

        equipementRepository.deleteById(id);
    }

    // VALIDATION
    private void validate(Equipement equipement) {

        if (equipement.getLibelle() == null ||
                equipement.getLibelle().isBlank()) {

            throw new IllegalArgumentException(
                    "Le libellé de l'équipement est obligatoire"
            );
        }
    }

    // SCHEDULER : EXECUTION AUTOMATIQUE CHAQUE 5 SECONDES
    @Scheduled(fixedRate = 5000)
    public void fixedRateMethod() {

        log.info("Method with fixed Rate");

        List<Equipement> equipements =
                equipementRepository.findAll();

        log.info("Nombre total des équipements : {}",
                equipements.size());
    }
}
