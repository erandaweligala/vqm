package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.service_candidate;

import lombok.Data;


@Data
public class ServiceSpecifications {
    private String id;
    private String name;
    private String description;
    private String lifecycleStatus;
    private String specificationName;
}
