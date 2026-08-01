package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.productspec;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BundledProductSpecification {
    private String id;
    private String href;
    private String name;
    private String lifecycleStatus;
    private Double locationX;
    private Double locationY;
    @JsonProperty("@baseType")
    private String baseType;
    @JsonProperty("@schemaLocation")
    private String schemaLocation;
    @JsonProperty("@type")
    private String type;

}
