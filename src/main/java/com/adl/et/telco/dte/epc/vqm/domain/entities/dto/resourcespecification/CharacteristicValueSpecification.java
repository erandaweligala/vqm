package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.resourcespecification;

import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.ValidFor;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class CharacteristicValueSpecification {

    @JsonProperty("@type")
    private String atType;

    private String atBaseType;

    private String atSchemaLocation;

    private String valueType;

    private Boolean isDefault;

    private String unitOfMeasure;

    private ValidFor validFor;

    private Integer valueFrom;

    private Integer valueTo;

    private String rangeInterval;

    private String regex;
}
