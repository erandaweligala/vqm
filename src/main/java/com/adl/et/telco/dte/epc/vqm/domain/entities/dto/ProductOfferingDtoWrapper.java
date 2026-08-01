package com.adl.et.telco.dte.epc.vqm.domain.entities.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;

@Data
public class ProductOfferingDtoWrapper {
    private String totalCount;
    private String resultCount;
    @JsonProperty("productOfferings")
    private List<ProductOfferingsDto> productOfferingList;


}
