package com.adl.et.telco.dte.epc.vqm.application.transport.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class ProductOfferingPriceResponse {
    private String id;
    private String name;
    private String href;
    private String priceType;
    private String description;
    private String type;
    private String baseType;
}
