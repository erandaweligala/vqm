package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.servicecategory;

import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.ValidFor;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.time.OffsetDateTime;
import java.util.List;

@Data
public class ServiceCategoryDTO {

    private String id;

    @JsonProperty("description")
    private String description = null;

    @JsonProperty("isRoot")
    private Boolean isRoot = null;

    @JsonProperty("lastUpdate")
    private OffsetDateTime lastUpdate = null;

    @JsonProperty("lifecycleStatus")
    private String lifecycleStatus = null;

    @JsonProperty("name")
    @NotNull
    @NotEmpty
    private String name = null;

    @JsonProperty("parentId")
    private String parentId = null;

    @JsonProperty("version")
    private String version = "1.0";

    @JsonProperty("category")
    private List<ServiceCategoryRefRequestEntity> category = null;

    @JsonProperty("serviceCandidate")
    private List<ServiceCandidateRefRequestEntity> serviceCandidate = null;

    @JsonProperty("validFor")
    private ValidFor validFor = null;

    @JsonProperty("@baseType")
    private String baseType = null;

    @JsonProperty("@schemaLocation")
    private String schemaLocation = null;

    @JsonProperty("@type")
    private String type = null;
}
