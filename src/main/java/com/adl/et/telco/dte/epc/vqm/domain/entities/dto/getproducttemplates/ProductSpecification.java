package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.getproducttemplates;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductSpecification {
    private String lifecycleStatus;
    private String name;
    private String id;
    private String description;
    private String href;
    private String schemaLocation;
    private String type;
    private String baseType;

}
