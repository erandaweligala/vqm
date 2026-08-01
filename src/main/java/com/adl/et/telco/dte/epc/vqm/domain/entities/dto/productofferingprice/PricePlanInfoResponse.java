package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.productofferingprice;

import lombok.Data;

@Data
public class PricePlanInfoResponse {
    private String planId;
    private String href;
    private String description;
    private String planName;
    private String planType;
    private String rateType;

}
