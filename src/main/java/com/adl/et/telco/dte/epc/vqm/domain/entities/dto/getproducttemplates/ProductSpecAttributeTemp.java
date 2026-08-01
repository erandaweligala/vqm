package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.getproducttemplates;


import lombok.Data;

import java.util.List;

@Data
public class ProductSpecAttributeTemp {
    private boolean configurable;
    private String description;
    private boolean extensible;
    private boolean isUnique;
    private Integer maxCardinality;
    private Integer minCardinality;
    private String name;
    private String regex;
    private String valueType;
    private String charType;
    private String chanel;
    private List<ProductSpecAttribute> productSpecCharacteristicValue;
}
