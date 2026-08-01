package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.resourcecategory;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class ExternalIdentifier {

  @JsonProperty("@type")
  private String atType;

  @JsonProperty("@baseType")
  private String atBaseType;

  @JsonProperty("@schemaLocation")
  private String atSchemaLocation;

  private String owner;

  private String externalIdentifierType;

  private String id;

}

