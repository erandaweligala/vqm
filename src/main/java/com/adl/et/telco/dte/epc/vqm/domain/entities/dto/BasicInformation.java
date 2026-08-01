package com.adl.et.telco.dte.epc.vqm.domain.entities.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

import java.util.List;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class BasicInformation {
    private Double locationX;
    private Double locationY;
    private String name;
    private String code;
    private String type;
    private Boolean isVisible;
    private List<Fields> fields;
}
