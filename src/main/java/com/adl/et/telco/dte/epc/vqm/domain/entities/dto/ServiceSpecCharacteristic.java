package com.adl.et.telco.dte.epc.vqm.domain.entities.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class ServiceSpecCharacteristic {
    private boolean configurable;
    private String description;
    private boolean extensible;
    private Boolean isUnique;
    private String maxCardinality;
    private String minCardinality;
    private String name;
    private String regex;
    private String valueType;
    private String charType;
    private String chanel;
    private List<ServiceSpecCharacteristicValue> productSpecCharacteristicValue;
}
