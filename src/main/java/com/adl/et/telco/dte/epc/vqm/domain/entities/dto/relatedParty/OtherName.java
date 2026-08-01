package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.relatedParty;

import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.BaseDTO;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@JsonIgnoreProperties(ignoreUnknown = true)
public class OtherName extends BaseDTO {
    private String generation;
    private String aristocraticTitle;
    private String formattedName;
    private String givenName;
    private String fullName;
    private String title;
    private String legalName;
    private String preferredGivenName;
    private String familyName;
    private String familyNamePrefix;
    private String middleName;
}
