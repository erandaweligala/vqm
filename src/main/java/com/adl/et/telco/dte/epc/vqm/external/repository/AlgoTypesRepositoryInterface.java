package com.adl.et.telco.dte.epc.vqm.external.repository;

import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.AlgoType;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AlgoTypesRepositoryInterface extends MongoRepository<AlgoType,String> {

}
