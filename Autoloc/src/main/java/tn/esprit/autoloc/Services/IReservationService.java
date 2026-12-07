
package tn.esprit.autoloc.Services;

import tn.esprit.autoloc.DTO.ReservationResponseDto;
import tn.esprit.autoloc.Entities.reservation;
import java.util.List;
import java.util.Set;

public interface IReservationService {

    reservation ajouterReservation(reservation re);

    void supprimerReservation(long idReservation);

    List<reservation> recupererReservations();

    Set<reservation> findReservations();

    reservation recupererReservationByid(long idReservation);

    // Scenario 2 - DTO et MapStruct
    List<ReservationResponseDto> consulterReservations();

    List<ReservationResponseDto> consulterReservationsParClient(Long idClient);

    // JPQL - Question 2
    List<reservation> getReservationsByClient(Long idClient);

    // JPQL - Question 4
    List<Object[]> countReservationsByClient();
}
