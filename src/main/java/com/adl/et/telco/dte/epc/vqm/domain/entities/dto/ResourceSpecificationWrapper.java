package com.adl.et.telco.dte.epc.vqm.domain.entities.dto;

import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.resourcespecification.ResourceSpecificationDto;
import lombok.Data;

import java.util.List;

@Data
public class ResourceSpecificationWrapper {
    private String totalCount;
    private List<ResourceSpecificationDto> resourceSpecification;
}
