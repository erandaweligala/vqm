package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.relatedParty;

import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.BaseDTO;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.productoffering.Attachment;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Getter;
import lombok.Setter;

import java.time.OffsetDateTime;

@Getter
@Setter
@JsonIgnoreProperties(ignoreUnknown = true)
public class IndividualIdentification extends BaseDTO {
    private String issuingAuthority;
    private Attachment attachment;
    private OffsetDateTime issuingDate;
    private String identificationType;
    private String identificationId;
}
