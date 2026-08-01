package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.getproducttemplates;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BundledProductSpecification {
    private String id;
    private String href;
    private String name;
    @JsonProperty("@type")
    private String type;
    @JsonProperty("@baseType")
    private String baseType;
    private String lifecycleStatus;
    @JsonProperty("@schemaLocation")
    private String schemaLocation;
}
