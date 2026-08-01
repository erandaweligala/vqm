package com.adl.et.telco.dte.epc.vqm.domain.entities.dto;

import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.po.ValidFor;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class PriceLogicAlgorithm {
    private String id;
    private String priceType;
    private String algoType;
    private String name;
    private String description;
    private ValidFor validFor;
    private Algorithm algorithm;
}
