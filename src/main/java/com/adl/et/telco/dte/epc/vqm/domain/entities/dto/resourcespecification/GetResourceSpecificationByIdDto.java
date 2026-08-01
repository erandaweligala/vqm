package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.resourcespecification;

import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.ValidFor;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.resourcespecification.*;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import javax.validation.Valid;
import java.time.OffsetDateTime;
import java.util.List;

@Data
public class GetResourceSpecificationByIdDto {

    private String id;

    @JsonProperty("@type")
    private String atType;

    @JsonProperty("@BaseType")
    private String atBaseType;

    @JsonProperty("@schemaLocation")
    private String atSchemaLocation;

    private String description;

    private String version;

    private ValidFor validFor;

    private Boolean isBundle;

    private OffsetDateTime lastUpdate;

    private String lifecycleStatus;

    private String name;

    private String href;

    private String category;

    private TargetResourceSchema targetResourceSchema;

    @Valid
    private List<FeatureSpecification> featureSpecification;

    @Valid
    private List<AttachmentRefOrValue> attachment;

    @Valid
    private List<RelatedPartyRefOrPartyRoleRef> relatedParty;

    @Valid
    private List<CharacteristicSpecification> resourceSpecCharacteristic;

    @Valid
    private List<ResourceSpecificationRelationship> resourceSpecRelationship;

    private IntentSpecificationRef intentSpecification;

    @Valid
    private List<ExternalIdentifier> externalIdentifier;
}
