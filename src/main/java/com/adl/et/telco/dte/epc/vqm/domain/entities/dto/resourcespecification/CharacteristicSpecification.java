package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.resourcespecification;

import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.ValidFor;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import javax.validation.Valid;
import java.util.List;

@Data
public class CharacteristicSpecification {

    @JsonProperty("@type")
    private String atType;

    private String atBaseType;

    private String atSchemaLocation;

    private String id;

    private String name;

    private String valueType;

    private String description;

    private Boolean configurable;

    private ValidFor validFor;

    private Integer minCardinality;

    private Integer maxCardinality;

    private Boolean isUnique;

    private String regex;

    private Boolean extensible;

    private String atValueSchemaLocation;

    @Valid
    private List<CharacteristicSpecificationRelationship> charSpecRelationship;

    @Valid
    private List<CharacteristicValueSpecification> characteristicValueSpecification;
}
