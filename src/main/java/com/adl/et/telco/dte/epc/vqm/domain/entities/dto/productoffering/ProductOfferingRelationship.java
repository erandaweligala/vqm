package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.productoffering;

import lombok.Data;

@Data
public class ProductOfferingRelationship {
    private String id;
    private String href;
    private String name;
    private String relationShipType;
    private String role;
    private String baseType;
    private String schemaLocation;
    private String type;
    private String referredType;
}
