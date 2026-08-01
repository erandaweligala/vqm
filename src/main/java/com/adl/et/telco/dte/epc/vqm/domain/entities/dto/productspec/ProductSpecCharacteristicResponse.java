package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.productspec;

import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.po.ValidFor;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;

@Data
public class ProductSpecCharacteristicResponse {
    private boolean configurable;
    private String description;
    private boolean extensible;
    private boolean isUnique;
    private String  maxCardinality;
    private String minCardinality;
    private String name;
    private String regex;
    private String valueType;
    private String charType;
    private List<ProductSpecificationRelationship> productSpecificationRelationships;
    private List<ProductSpecCharacteristicValue> productSpecCharacteristicValue;
    private ValidFor validFor;
    @JsonProperty("@baseType")
    private String baseType;
    @JsonProperty("@referredType")
    private String referredType;
    @JsonProperty("@schemaLocation")
    private String schemaLocation;
    @JsonProperty("@type")
    private String type;
}
