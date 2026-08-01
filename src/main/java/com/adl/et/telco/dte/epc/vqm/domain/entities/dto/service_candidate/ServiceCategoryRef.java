package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.service_candidate;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class ServiceCategoryRef {
    private String id;
    private String href;

    private String name;
    private String version;

    @JsonProperty("@baseType")
    private String baseType;

    @JsonProperty("@schemaLocation")
    private String schemaLocation;

    @JsonProperty("@type")
    private String type;

    @JsonProperty("@referredType")
    private String referredType;
}
