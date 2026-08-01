package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.servicespecification.service_spec_by_id;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class SpecCharacteristic {

    private String id;
    private Boolean configurable;
    private String description;
    private Boolean extensible;
    private Boolean isUnique;
    private String maxCardinality;
    private String minCardinality;
    private String name;
    private String valueType;
    private String charType;
    private List<CharacteristicValueSpecification> characteristicValueSpecification;


}
