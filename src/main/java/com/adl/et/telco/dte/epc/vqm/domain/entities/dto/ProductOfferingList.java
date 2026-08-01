package com.adl.et.telco.dte.epc.vqm.domain.entities.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductOfferingList {
    private String id;
    private String name;
    private Boolean isBundle;
    private String lifecycleStatus;
    private String href;
    private String description;
    private String version;
    private ProductSpecification productSpecification;


}






