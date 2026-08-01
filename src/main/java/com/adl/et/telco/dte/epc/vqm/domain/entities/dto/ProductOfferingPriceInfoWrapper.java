package com.adl.et.telco.dte.epc.vqm.domain.entities.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class ProductOfferingPriceInfoWrapper {

    @JsonProperty("productOfferingPrice")
    private ProductOfferingPriceInfo productOfferingPriceInfo;

}
