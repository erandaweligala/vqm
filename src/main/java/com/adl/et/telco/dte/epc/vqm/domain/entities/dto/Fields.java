package com.adl.et.telco.dte.epc.vqm.domain.entities.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;
import java.util.List;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class Fields {
    private Boolean isVisible;
    private Boolean isEditable;
    private Boolean isRequired;
    private String dataType;
    private String fieldDisplayName;
    private String fieldName;
    private String fieldCode;
    private String defaultValue;
    private String value;
    private List<EnumValue> enumValues;
}
