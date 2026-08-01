package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.productspec;

import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.po.ValidFor;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class RelatedParty {
    private String id;
    private String href;
    private String role;
    private String name;
    private ValidFor validFor;
    @JsonProperty("@referredType")
    private String referredType;
    @JsonProperty("@schemaLocation")
    private String schemaLocation;
    @JsonProperty("@type")
    private String type;

}
