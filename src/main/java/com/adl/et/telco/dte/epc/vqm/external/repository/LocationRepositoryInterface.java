package com.adl.et.telco.dte.epc.vqm.external.repository;

import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.Location;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LocationRepositoryInterface extends JpaRepository<Location, Long> {
    @Query( value = "SELECT * FROM location l WHERE l.product_id = ?1", nativeQuery = true)
    List<Location> findAllLocationsNative(String productId);


}
