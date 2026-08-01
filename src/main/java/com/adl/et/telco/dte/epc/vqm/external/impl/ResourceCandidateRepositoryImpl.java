package com.adl.et.telco.dte.epc.vqm.external.impl;

import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.ResourceCandidate;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.ResourceCandidateDto;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class ResourceCandidateRepositoryImpl {

    private final MongoTemplate mongoTemplate;

    public ResourceCandidateRepositoryImpl(MongoTemplate mongoTemplate) {
        this.mongoTemplate = mongoTemplate;
    }


    public List<ResourceCandidate> getResourceCandidate(String resourceSpecificationId) {


        List<ResourceCandidate> resourceCandidatesList = new ArrayList<>();


        List<ResourceCandidateDto> resourceCandidateDtoList;

        Query query = new Query();
        query.addCriteria(Criteria.where("resourceSpecification.id").is(resourceSpecificationId));
        resourceCandidateDtoList = mongoTemplate.findAll(ResourceCandidateDto.class);

        for (ResourceCandidateDto dto : resourceCandidateDtoList
        ){
            ResourceCandidate resourceCandidate = new ResourceCandidate();
            resourceCandidate.setId(dto.getId());
            resourceCandidate.setName(dto.getName());
            resourceCandidate.setVersion(dto.getVersion());
            resourceCandidate.setDescription(dto.getDescription());
            resourceCandidate.setLifecycleStatus(dto.getLifecycleStatus());

            resourceCandidatesList.add(resourceCandidate);
        }


        return resourceCandidatesList;
    }
}


