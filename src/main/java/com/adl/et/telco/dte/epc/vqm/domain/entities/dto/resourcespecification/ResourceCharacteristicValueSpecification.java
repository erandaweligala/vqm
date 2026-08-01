package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.resourcespecification;


import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.ValidFor;
import lombok.Data;

@Data
public class ResourceCharacteristicValueSpecification {

    private Boolean isDefault;
    private String valueType;
    private ValidFor validFor;
    private Object value;
}
