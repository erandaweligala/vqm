package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.resourcespecification;

import lombok.Data;

import java.util.List;

@Data
public class ResourceSpecificationResponse {

    private int totalCount;
    private List<ResourceSpecificationResponseDto> resourceSpecifications;

}
