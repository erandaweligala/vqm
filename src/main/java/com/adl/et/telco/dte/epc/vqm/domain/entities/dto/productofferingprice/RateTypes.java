package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.productofferingprice;

import lombok.Data;

@Data
public class RateTypes {
    private String id;
    private String name;
    private String href;
    private String priceType;
    private String description;
    private String type;
    private String baseType;
}
