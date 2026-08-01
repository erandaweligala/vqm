package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.productspec;

import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.po.ValidFor;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

import java.time.OffsetDateTime;

@Getter
@Setter
public class BasicInfo {
    private Double locationX;
    private Double locationY;
    private String name;
    private String id;
    private String href;
    private String brand;
    private String description;
    private String productNumber;
    private Boolean isBundle;
    private String lifecycleStatus;
    private OffsetDateTime lastUpdate;
    private ValidFor validFor;
    private WorkFlow workFlow;
    private String version;
    @JsonProperty("@baseType")
    private String baseType;
    @JsonProperty("@schemaLocation")
    private String schemaLocation;
    @JsonProperty("@type")
    private String type;
}
