package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.resourcespecification;

import lombok.Data;

import java.util.List;

@Data
public class ResourceSpecCharacteristic {

    private String id;
    private Boolean configurable;
    private String description;
    private Boolean extensible;
    private Boolean isUnique;
    private Integer maxCardinality;
    private Integer minCardinality;
    private String name;
    private String valueType;
    private String charType;
    private List<ResourceCharacteristicValueSpecification> characteristicValueSpecification;
}
