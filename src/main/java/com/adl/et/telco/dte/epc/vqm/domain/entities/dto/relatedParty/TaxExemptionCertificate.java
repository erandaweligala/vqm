package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.relatedParty;

import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.ValidFor;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.productoffering.Attachment;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class TaxExemptionCertificate {
    private String id;
    private ValidFor validFor;
    @JsonProperty("@baseType")
    private String baseType;
    @JsonProperty("@type")
    private String type;
    @JsonProperty("@schemaLocation")
    private String schemaLocation;
    private List<TaxDefinition> taxDefinition;
    private Attachment attachment;
}
