package com.adl.et.telco.dte.epc.vqm.domain.boundary;

import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.work_flow_management.WorkFlowById;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@EntityScan
@EnableMongoRepositories
@Repository
public interface WorkFlowRepository extends MongoRepository<WorkFlowById, Long> {
    Optional<WorkFlowById> findById(Long id);

}

