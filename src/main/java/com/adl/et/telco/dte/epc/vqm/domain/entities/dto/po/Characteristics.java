package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.po;

import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.productoffering.SpecCharacteristicValue;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class Characteristics {
    private boolean configurable;
    private String description;
    private boolean extensible;
    private Boolean isUnique;
    private long maxCardinality;
    private long minCardinality;
    private String name;
    private String valueType;
    private String charType;
    private List<SpecCharacteristicValue> productSpecCharacteristicValue;
    private ProductSpecification productSpecification;
    private ValidFor validFor;
}
