package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.productoffering;

import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.Category;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.ResourceCandidate;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.ServiceCandidate;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.po.ValidFor;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

import java.time.OffsetDateTime;
import java.util.List;

@Getter
@Setter
@JsonIgnoreProperties(ignoreUnknown = true)
public class ProductOfferingInfo {
    private String id;
    private String description;
    private Boolean isBundle;
    private String productNumber;
    private boolean isSellable;
    private OffsetDateTime lastUpdate;
    private String lifecycleStatus;
    private String name;
    private String statusReason;
    private String version;
    private List<Agreement> agreement;
    private List<Attachment> attachment;
    private List<BundledProductOffering> bundledProductOffering;
    private List<Category> category;
    private List<Channel> channel;
    private List<MarketSegment> marketSegment;
    private List<Place> place;
    private List<ProdSpecCharValueUse> prodSpecCharValueUse;
    private List<ProductOfferingPrice> productOfferingPrice;
    private List<ProductOfferingTerm> productOfferingTerm;
    private ProductSpecification productSpecification;
    private ResourceCandidate resourceCandidate;
    private ServiceCandidate serviceCandidate;
    private ServiceLevelAgreement serviceLevelAgreement;
    private ValidFor validFor;
    private List<ProductOfferingRelationship> productOfferingRelationship;
    @JsonProperty("@baseType")
    private String baseType;
    @JsonProperty("@schemaLocation")
    private String schemaLocation;
    @JsonProperty("@type")
    private String type;
}
