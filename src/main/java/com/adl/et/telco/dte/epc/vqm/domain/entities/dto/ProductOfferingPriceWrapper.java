package com.adl.et.telco.dte.epc.vqm.domain.entities.dto;

import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.productoffering.ProductOfferingPrice;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;

@Data
public class ProductOfferingPriceWrapper {
    @JsonIgnoreProperties(ignoreUnknown = true)
    private String count;
    @JsonProperty("productOfferingPrice")
    private List<ProductOfferingPrice> productOfferingPrices;

}
