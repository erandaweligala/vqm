package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.resourcecandidate;

import lombok.Data;

@Data
public class ResourceCandidate {
    private String id;
    private String name;
    private String description;
    private String lifecycleStatus;
    private ResourceSpecificationRef resourceSpecification;
}
