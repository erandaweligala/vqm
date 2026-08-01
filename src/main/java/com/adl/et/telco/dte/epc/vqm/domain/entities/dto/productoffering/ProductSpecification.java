package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.productoffering;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductSpecification {
    @JsonProperty("@baseType")
    private String baseType;
    @JsonProperty("@referredType")
    private String referredType;
    @JsonProperty("@schemaLocation")
    private String schemaLocation;
    @JsonProperty("@type")
    private String type;
    private String href;
    private String id;
    private String name;
    private TargetProductSchema targetProductSchema;
    private String version;

}
