package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.productofferingprice;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;

@Data
public class PricePlanInfoPlanNameWrapper {
    private String totalCount;
    @JsonProperty("pricePlanInfoByProductOfferingPrice")
    private List<PricePlanInfoPlanName> pricePlanInfoPlanName;
}
