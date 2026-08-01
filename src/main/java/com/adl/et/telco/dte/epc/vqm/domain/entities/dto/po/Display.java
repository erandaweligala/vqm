package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.po;

import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.productoffering.SpecCharacteristicValue;
import lombok.Data;

import java.util.List;

@Data
public class Display {
    private boolean configurable;
    private String description;
    private boolean extensible;
    private Boolean isUnique;
    private String valueType;
    private String charType;
    private long maxCardinality;
    private long minCardinality;
    private String name;
    private List<SpecCharacteristicValue> productSpecCharacteristicValue;
    private ProductSpecification productSpecification;
    private ValidFor validFor;
}
