package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.productspec;

import lombok.Data;

@Data
public class ServiceSpecification {
    private String id;
    private String targetServiceSchema;
    private String referredType;
    private String baseType;
    private String type;
    private String name;
    private String href;
    private String schemaLocation;
    private String version;
}
