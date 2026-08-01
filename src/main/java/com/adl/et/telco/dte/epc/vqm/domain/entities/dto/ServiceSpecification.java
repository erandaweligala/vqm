package com.adl.et.telco.dte.epc.vqm.domain.entities.dto;

import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.productoffering.Attachment;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.productoffering.SpecCharacteristicValue;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.relatedParty.RelatedParty;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.time.OffsetDateTime;
import java.util.List;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class ServiceSpecification {
    private String id;
    private String name;
    private String href;
    private String description;
    private Boolean isBundle;
    private OffsetDateTime lastUpdate;
    private String lifecycleStatus;
    private String version;
    private Attachment attachment;
    private List<RelatedParty> relatedParty;
    private ResourceSpecification resourceSpecification;
    private List<SpecCharacteristicValue> specCharacteristic;
    private String targetServiceSchema;
    private ValidFor validFor;
    @JsonProperty("@baseType")
    private String baseType;
    @JsonProperty("@referredType")
    private String referredType;
    @JsonProperty("@schemaLocation")
    private String schemaLocation;
    @JsonProperty("@type")
    private String type;
}
