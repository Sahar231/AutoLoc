package tn.esprit.autoloc.Dto;

public record ClientResponseDto(
        Long idClient,
        String nom,
        String prenom,
        String telephone) {
}
