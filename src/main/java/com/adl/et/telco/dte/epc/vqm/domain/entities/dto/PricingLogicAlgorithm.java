package com.adl.et.telco.dte.epc.vqm.domain.entities.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;


@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class PricingLogicAlgorithm {
    private String id;
    private String plaSpecId;
    private String priceType;
    private String algoType;
    private String cbsReferance;
    private String href;
    @JsonProperty("@type")
    private String type;
    @JsonProperty("@baseType")
    private String baseType;
    private String schemaLocation;
    private String name;
    private String description;
    private ValidFor validFor;
    private Algorithm algorithm;
}
