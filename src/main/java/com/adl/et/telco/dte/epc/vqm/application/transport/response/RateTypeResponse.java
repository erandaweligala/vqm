package com.adl.et.telco.dte.epc.vqm.application.transport.response;

import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.ProductOfferingPrice;
import lombok.Data;

import java.util.List;

@Data
public class RateTypeResponse {
    private List<ProductOfferingPriceResponse> productOfferingPrice;
}
