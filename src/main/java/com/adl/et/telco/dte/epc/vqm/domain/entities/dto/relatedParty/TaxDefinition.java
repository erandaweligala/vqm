package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.relatedParty;

import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.BaseDTO;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TaxDefinition extends BaseDTO {
    private String taxType;
    @JsonProperty("@referredType")
    private String referredType;
}
