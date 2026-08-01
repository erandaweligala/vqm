package com.adl.et.telco.dte.epc.vqm.external.repository;

import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.ProductSpecificLocation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductSpecificLocationRepositoryInterface extends JpaRepository<ProductSpecificLocation, String> {
    @Query( value = "SELECT * FROM product_specific_location l WHERE l.product_id = ?1", nativeQuery = true)
    List<ProductSpecificLocation> findAllLocationsNative(String productId);


}
