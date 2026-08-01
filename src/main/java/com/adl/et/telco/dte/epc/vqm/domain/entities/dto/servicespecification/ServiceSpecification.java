package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.servicespecification;

import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.ValidFor;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@JsonIgnoreProperties(ignoreUnknown = true)
public class ServiceSpecification {
    private String id;
    private String name;
    private String href;
    private String description;
    private String version;
    @JsonProperty("@baseType")
    private String baseType;
    @JsonProperty("@schemaLocation")
    private String schemaLocation;
    @JsonProperty("@type")
    private String type;
    @JsonProperty("@referredType")
    private String referredType;
    private String lifecycleStatus;
    private ValidFor validFor;
    private List<ServiceSpecRelationship> serviceSpecRelationship;
    private List<SpecCharacteristic> specCharacteristic;
}
