package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.resourcespecification;

import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.ValidFor;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import javax.validation.Valid;
import java.net.URI;
import java.util.List;

@Data
public class ResourceSpecificationRelationship {

    @JsonProperty("@type")
    private String atType;

    private String atBaseType;

    private String atSchemaLocation;

    private String relationshipType;

    private String role;

    private String id;

    private URI href;

    private String name;

    private Integer defaultQuantity;

    private Integer maximumQuantity;

    private Integer minimumQuantity;

    @Valid
    private List<CharacteristicSpecification> characteristic;

    private ValidFor validFor;

}
