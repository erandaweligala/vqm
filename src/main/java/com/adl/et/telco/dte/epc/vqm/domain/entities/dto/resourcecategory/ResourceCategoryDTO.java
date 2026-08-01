package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.resourcecategory;

import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.ValidFor;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import javax.validation.Valid;
import java.time.OffsetDateTime;
import java.util.List;

@Data
public class ResourceCategoryDTO {
    @JsonProperty("@type")
    private String atType;

    @JsonProperty("@baseType")
    private String atBaseType;

    @JsonProperty("@schemaLocation")
    private String atSchemaLocation;

    private String id;

    private String href;

    private String categoryHref;

    private String categoryId;

    private String description;

    private String name;

    private String version;

    private ValidFor validFor;

    private String lifecycleStatus;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    private OffsetDateTime lastUpdate;

    private String parentId;

    private Boolean isRoot;

    @Valid
    private List<ResourceCategoryRef> category;

    @Valid
    private List<RelatedPartyRefOrPartyRoleRef> relatedParty;

    @Valid
    private List<ExternalIdentifier> externalIdentifier;
}
