
package tn.esprit.autoloc.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import tn.esprit.autoloc.Entities.vehicule;

import java.util.List;

@Repository
public interface vehiculeRepo extends JpaRepository<vehicule, Long> {


    @Query("SELECT v FROM vehicule v WHERE v.agence.idAgence = :idAgence")
    List<vehicule> getVehiculesByAgence(@Param("idAgence") Long idAgence);


    @Query("SELECT a.idAgence, COUNT(v) FROM agence a LEFT JOIN a.vehicules v GROUP BY a.idAgence")
    List<Object[]> countVehiculesByAgence();
}
