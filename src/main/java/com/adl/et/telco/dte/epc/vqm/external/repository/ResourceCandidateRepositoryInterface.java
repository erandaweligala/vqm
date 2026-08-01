package com.adl.et.telco.dte.epc.vqm.external.repository;

import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.ResourceCandidateDto;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ResourceCandidateRepositoryInterface extends MongoRepository<ResourceCandidateDto,String> {
    List<ResourceCandidateDto> findByResourceSpecificationId(Query query, Class<ResourceCandidateDto> resourceCandidateClass);
}
