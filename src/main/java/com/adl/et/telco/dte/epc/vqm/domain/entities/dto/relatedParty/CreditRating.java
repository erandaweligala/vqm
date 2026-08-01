package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.relatedParty;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@JsonIgnoreProperties(ignoreUnknown = true)
public class CreditRating {
    private String creditAgencyName;
    private String creditAgencyType;
    private String ratingReference;
    private String ratingScore;
}
