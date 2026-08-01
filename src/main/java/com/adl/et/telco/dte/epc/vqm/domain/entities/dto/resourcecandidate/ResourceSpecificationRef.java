package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.resourcecandidate;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class ResourceSpecificationRef {

  @JsonProperty("@type")
  private String atType;

  @JsonProperty("@baseType")
  private String atBaseType;

  @JsonProperty("@schemaLocation")
  private String atSchemaLocation;

  private String id;

  private String href;

  private String name;

  private String atReferredType;

  private String version;

}