package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.productspec;

import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.po.ValidFor;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductSpecCharacteristicValue {
    private String rangeInterval;
    private Boolean isDefault;
    private String regex;
    private String valueTo;
    private String unitOfMeasure;
    private ValidFor validFor;
    private String valueType;
    private Object value;
    private String valueFrom;
    @JsonProperty("@baseType")
    private String baseType;
    @JsonProperty("@schemaLocation")
    private String schemaLocation;
    @JsonProperty("@type")
    private String type;
}
