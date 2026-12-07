
package tn.esprit.autoloc.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import tn.esprit.autoloc.Entities.reservation;

import java.util.List;

@Repository
public interface reservationRepo extends JpaRepository<reservation, Long> {

    // Scenario 2
    List<reservation> findByClient_IdClient(Long idClient);

    // JPQL - Question 2
    @Query("SELECT r FROM reservation r WHERE r.client.idClient = :idClient")
    List<reservation> getReservationsByClient(@Param("idClient") Long idClient);

    // JPQL - Question 4
    @Query("SELECT c.idClient, COUNT(r) FROM client c LEFT JOIN c.reservations r GROUP BY c.idClient")
    List<Object[]> countReservationsByClient();
}
