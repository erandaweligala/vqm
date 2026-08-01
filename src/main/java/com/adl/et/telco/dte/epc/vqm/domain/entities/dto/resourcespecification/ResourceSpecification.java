package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.resourcespecification;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.mongodb.core.mapping.Document;

@Getter
@Setter
@Document(collection = "resourceSpecifications")
public class ResourceSpecification {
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
}
