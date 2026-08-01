package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.productspec;

import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.po.ValidFor;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductCharacteristicValue {
    private boolean isDefault;
    private String rangeInterval;
    private String regex;
    private String unitOfMeasure;
    private String valueFrom;
    private String valueTo;
    private String valueType;
    private ValidFor validFor;
    private String value;
    @JsonProperty("@schemaLocation")
    private String schemaLocation;
    @JsonProperty("@type")
    private String type;
    @JsonProperty("@baseType")
    private String baseType;

}
