package com.adl.et.telco.dte.epc.vqm.external.impl;

import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.ResourceSpecificationDto;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.resourcespecification.ResourceSpecification;
import com.adl.et.telco.dte.epc.vqm.external.repository.ResourceSpecificationRepositoryInterface;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class ResourceSpecificationRepositoryImpl {

    private final ResourceSpecificationRepositoryInterface resourceSpecificationRepositoryInterface;

    public ResourceSpecificationRepositoryImpl(ResourceSpecificationRepositoryInterface resourceSpecificationRepositoryInterface) {
        this.resourceSpecificationRepositoryInterface = resourceSpecificationRepositoryInterface;
    }

    public List<ResourceSpecification> getResourceSpecification() {

        List<ResourceSpecification> resourceSpecificationList = new ArrayList<>();

        List<ResourceSpecificationDto> resourceSpecificationDto = resourceSpecificationRepositoryInterface.findAll();

        for (ResourceSpecificationDto dto : resourceSpecificationDto) {
            ResourceSpecification resourceSpecification = new ResourceSpecification();
            resourceSpecification.setId(dto.getId());
            resourceSpecification.setName(dto.getName());
            resourceSpecification.setHref(dto.getHref());
            resourceSpecification.setDescription(dto.getDescription());
            resourceSpecification.setVersion(dto.getVersion());


            resourceSpecificationList.add(resourceSpecification);
        }

        return resourceSpecificationList;


    }
}
