package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.servicespecification;

import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.ValidFor;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;
import com.fasterxml.jackson.annotation.JsonInclude;
@Getter
@Setter
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ServiceSpecRelationship {
    private String id;
    private String href;
    private String name;
    private String relationshipType;
    private String role;
    private ValidFor validFor;
    @JsonProperty("@baseType")
    private String baseType;
    @JsonProperty("@schemaLocation")
    private String schemaLocation;
    @JsonProperty("@type")
    private String type;
}
