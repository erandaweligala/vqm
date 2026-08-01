package com.adl.et.telco.dte.epc.vqm.domain.entities.dto;

import lombok.Data;

import java.util.List;

@Data
public class ProductOfferingWrapper {
    private int count;
    private List<ProductOffering> productOfferings;
}
