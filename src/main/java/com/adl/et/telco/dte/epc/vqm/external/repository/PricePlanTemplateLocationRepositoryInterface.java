package com.adl.et.telco.dte.epc.vqm.external.repository;

import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.PricePlanTemplateLocation;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PricePlanTemplateLocationRepositoryInterface extends MongoRepository<PricePlanTemplateLocation, Long> {
    @Query("{templateId: ?0}")
    List<PricePlanTemplateLocation> findByTemplateId(String templateId);

}
