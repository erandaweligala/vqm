package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.service_candidate;

import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.ValidFor;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;

@Data
public class ServiceCandidate {
    private String id;
    private String name;
    private String href;
    private String description;
    private String status;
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
    private ServiceSpecification serviceSpecification;
    private List<ServiceCategoryRef> category;

}
