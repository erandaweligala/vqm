package com.adl.et.telco.dte.epc.vqm.domain.boundary;

import com.adl.et.telco.dte.epc.vqm.application.transport.response.RelatedPartyResponseWrapper;

public interface PartyService {
    RelatedPartyResponseWrapper getRelatedPartyMetaData(String offset, String limit,String name);
}
