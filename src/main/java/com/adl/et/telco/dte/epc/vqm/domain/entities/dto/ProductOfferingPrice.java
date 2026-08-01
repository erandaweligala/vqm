package com.adl.et.telco.dte.epc.vqm.domain.entities.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class ProductOfferingPrice {
    private String id;
    private String name;
    private String href;
    private String priceType;
    private String description;
    @JsonProperty("@type")
    private String type;
    @JsonProperty("@baseType")
    private String baseType;

}
