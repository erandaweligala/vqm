package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.productofferingprice;

import lombok.Data;

import java.util.List;

@Data
public class PricePlanInfoResponseWrapper {
    private int count;
    private List<PricePlanInfoResponse> pricePlanInfo;
}
