package com.adl.et.telco.dte.epc.vqm.domain.entities.dto;

import lombok.Data;

import java.util.List;

@Data
public class ProductSpecCharacteristicValue {
    private String language;
    private List<EnumValues> enumValues;
    private Boolean isDefault;
    private List<AttributeValues> attributeValues;
}
