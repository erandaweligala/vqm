package com.adl.et.telco.dte.epc.vqm.domain.entities.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AlgoTypesEntityDTO {

    private String id;
    private String name;
    private PlanType planType;
    private String status;
    private String description;
}
