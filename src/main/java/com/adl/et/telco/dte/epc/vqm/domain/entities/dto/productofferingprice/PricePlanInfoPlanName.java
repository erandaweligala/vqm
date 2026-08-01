package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.productofferingprice;

import lombok.Data;

import java.util.List;

@Data
public class PricePlanInfoPlanName {
    private String id;
    private String href;
    private String description;
    private String name;
    private String priceType;
    private List<PricingLogicAlgorithm> pricingLogicAlgorithm;
}
