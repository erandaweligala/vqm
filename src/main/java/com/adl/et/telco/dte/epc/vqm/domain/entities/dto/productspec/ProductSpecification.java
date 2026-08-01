package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.productspec;

import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.po.ValidFor;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.productoffering.Attachment;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.productoffering.TargetProductSchema;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

import java.time.OffsetDateTime;
import java.util.List;

@Getter
@Setter
public class ProductSpecification {
    private String id;
    private String href;
    private String brand;
    private String description;
    private OffsetDateTime lastUpdate;
    private Boolean isBundle;
    private String name;
    private String lifecycleStatus;
    private String productNumber;
    private String version;
    private List<Attachment> attachment;
    private List<BundledProductSpecification> bundledProductSpecification;
    private List<ProductSpecCharacteristic> productSpecCharacteristic;
    private List<ProductSpecificationRelationship> productSpecificationRelationship;
    private List<RelatedParty> relatedParty;
    private List<ResourceSpecification> resourceSpecification;
    private List<ServiceSpecification> serviceSpecification;
    private TargetProductSchema targetProductSchema;
    private ValidFor validFor;
    @JsonProperty("@baseType")
    private String baseType;
    @JsonProperty("@schemaLocation")
    private String schemaLocation;
    @JsonProperty("@type")
    private String type;

}
