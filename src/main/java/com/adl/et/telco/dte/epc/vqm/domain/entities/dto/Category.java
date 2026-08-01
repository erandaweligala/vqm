package com.adl.et.telco.dte.epc.vqm.domain.entities.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

import java.time.OffsetDateTime;
import java.util.List;

@Getter
@Setter
@JsonIgnoreProperties(ignoreUnknown = true)
public class Category {
    private String id;
    private String href;
    private String description;
    private Boolean isRoot;
    private OffsetDateTime lastUpdate;
    private String lifecycleStatus;
    private String name;
    private String parentId;
    private String version;
    private ProductOffering productOffering;
    private List<SubCategory> subCategory;
    private ValidFor validFor;
    @JsonProperty("@baseType")
    private String baseType;
    @JsonProperty("@schemaLocation")
    private String schemaLocation;
    @JsonProperty("@referredType")
    private String referredType;
    @JsonProperty("@type")
    private String type;
}
