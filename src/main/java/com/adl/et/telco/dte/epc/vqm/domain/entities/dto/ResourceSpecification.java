package com.adl.et.telco.dte.epc.vqm.domain.entities.dto;

import lombok.Data;

@Data
public class ResourceSpecification {
    private String referredType;
    private String baseType;
    private String type;
    private String name;
    private String id;
    private String href;
    private String schemaLocation;
    private String version;
}
