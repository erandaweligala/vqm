package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.servicespecification;

import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.ServiceSpecCharacteristic;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class ServiceSpecificationDto {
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
    private List<ServiceSpecRelationship> serviceSpecRelationship;
    private List<ServiceSpecCharacteristic> productSpecCharacteristic;
}
