package com.adl.et.telco.dte.epc.vqm.application.transport.response;

import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.relatedParty.RelatedParty;
import lombok.Data;

import java.util.List;

@Data
public class RelatedPartyWrapper {
    private String totalCount;
    private List<RelatedParty> relatedParty;
}
