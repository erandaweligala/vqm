package com.adl.et.telco.dte.epc.vqm.domain.entities.dto;

import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.po.ProductSpecification;
import lombok.Data;

import java.util.List;

@Data
public class ProductOfferingsDto {


    private String id;
    private String description;
    private String lifecycleStatus;
    private String name;
    private String version;
    private List<Category> category;
    private Boolean isBundle;
    private ProductSpecification productSpecification;

}
