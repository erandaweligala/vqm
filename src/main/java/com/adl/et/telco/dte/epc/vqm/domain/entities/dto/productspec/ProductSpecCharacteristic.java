package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.productspec;

import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.po.ValidFor;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class ProductSpecCharacteristic {
    private String charType;
    private ValidFor validFor;
    private boolean isUnique;
    private String description;
    private String maxCardinality;
    private String minCardinality;
    private String regex;
    private String valueType;
    private String name;
    private List<ProductSpecCharRelationship> productSpecCharRelationship;
    private List<ProductSpecCharacteristicValue> productSpecCharacteristicValue;
    private boolean extensible;
    private boolean configurable;
    @JsonProperty("@baseType")
    private String baseType;
    @JsonProperty("@schemaLocation")
    private String schemaLocation;
    @JsonProperty("@valueSchemaLocation")
    private String valueSchemaLocation;
    @JsonProperty("@type")
    private String type;
}
