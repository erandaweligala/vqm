package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.resourcecandidate;

import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.ValidFor;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import javax.validation.Valid;
import java.time.OffsetDateTime;
import java.util.List;

@Data
public class ResourceCandidateDTO {

  @JsonProperty("@type")
  private String atType;

  @JsonProperty("@baseType")
  private String atBaseType;

  @JsonProperty("@schemaLocation")
  private String atSchemaLocation;

  private String id;

  private String name;

  private String description;

  private String version;

  private ValidFor validFor;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  private OffsetDateTime lastUpdate;

  private String lifecycleStatus;

  @Valid
  private List<ResourceCategoryRef> category;

  private ResourceSpecificationRef resourceSpecification;

  @Valid
  private List<ExternalIdentifier> externalIdentifier;

}