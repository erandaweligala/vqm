package com.adl.et.telco.dte.epc.vqm.application.transport.response;

import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.priceplantemplate.ProductOfferingPriceList;
import lombok.Data;

import java.util.List;

@Data
public class PLAListResponse {
    private String count;
    private List<ProductOfferingPriceList> productOfferingPrice;
}
