package com.adl.et.telco.dte.epc.vqm.domain.entities.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class ServiceSpecCharacteristicValue {
    private String language;
    private List<EnumValues> enumValues;
    private Boolean isDefault;
    private List<AttributeValues> attributeValues;
}
