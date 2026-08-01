package com.adl.et.telco.dte.epc.vqm.external.repository;

import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.offer_availability.OfferAvailabilityEntity;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OfferAvailabilityRepository extends MongoRepository<OfferAvailabilityEntity,String>{

}
