package tn.esprit.autoloc.service;

import java.util.List;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.Dto.ReservationResponseDto;

public interface IReservationService {
    List<ReservationResponseDto> findAllResponses();
    List<ReservationResponseDto> findResponsesByClientId(Long idClient);
    Reservation create(Reservation reservation);
    Reservation findById(Long id);
    List<Reservation> findAll();
    Reservation update(Long id, Reservation reservation);
    void deleteById(Long id);
}
