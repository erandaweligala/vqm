package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.relatedParty;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class RelatedPartyResponse {
    private String id;
    private String name;
    private String href;
    @JsonProperty("@baseType")
    private String baseType;
    @JsonProperty("@type")
    private String type;
}
