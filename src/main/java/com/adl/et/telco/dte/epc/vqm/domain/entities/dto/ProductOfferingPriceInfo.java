package com.adl.et.telco.dte.epc.vqm.domain.entities.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

import java.util.List;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class ProductOfferingPriceInfo {

    private String id;
    private String name;
    private String priceType;
    private String type;
    private String planType;
    private String rateType;
    private String description;
    private String version;
    private ValidFor validFor;
    private List<PricingLogicAlgorithm> pricingLogicAlgorithm;


}
