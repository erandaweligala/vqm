package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.productoffering;

import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.Algorithm;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductOfferingPrice {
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
    private String description;
    private String priceType;
    private Algorithm algorithm;
}
