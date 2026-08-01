package com.adl.et.telco.dte.epc.vqm.domain.entities.dto;

import lombok.Data;

import java.util.List;

@Data
public class AttachOfferingList {
    private String id;
    private String href;
    private String name;
    private String description;
    private List<ProductOfferingPrice> productOfferingPrice;

}
