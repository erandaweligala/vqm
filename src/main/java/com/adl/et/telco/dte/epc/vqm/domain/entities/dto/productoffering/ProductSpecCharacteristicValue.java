package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.productoffering;

import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.po.ValidFor;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class ProductSpecCharacteristicValue {
    @JsonProperty("@baseType")
    private String baseType;
    @JsonProperty("@schemaLocation")
    private String schemaLocation;
    @JsonProperty("@type")
    private String type;
    private Boolean isDefault;
    private String rangeInterval;
    private String regex;
    private String unitOfMeasure;
    private ValidFor validFor;
    private List<Value> value;
    private String valueFrom;
    private String valueTo;
    private String valueType;
}
