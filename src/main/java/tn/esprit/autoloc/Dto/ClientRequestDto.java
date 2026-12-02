package tn.esprit.autoloc.Dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record ClientRequestDto(
        @NotBlank(message = "Le nom du client est obligatoire") String nom,
        @NotBlank(message = "Le prénom du client est obligatoire") String prenom,
        @Email(message = "L'adresse e-mail du client est invalide") String email,
        String telephone) {
}
