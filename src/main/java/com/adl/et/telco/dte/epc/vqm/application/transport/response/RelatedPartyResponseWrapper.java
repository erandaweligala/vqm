package com.adl.et.telco.dte.epc.vqm.application.transport.response;

import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.relatedParty.RelatedPartyResponse;
import lombok.Data;

import java.util.List;

@Data
public class RelatedPartyResponseWrapper {
    private String count;
    private List<RelatedPartyResponse> relatedParty;
}
