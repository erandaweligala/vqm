package com.adl.et.telco.dte.epc.vqm.domain.entities.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

import java.util.List;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class HeadDefinition {
    private String index;
    private Boolean isVisible;
    private Boolean isEditable;
    private Boolean isRequired;
    private String dataType;
    private String columnName;
    private String fieldCode;
    private String operator;
    private String defaultValue;
    private List<EnumValue> enumValues;
}
