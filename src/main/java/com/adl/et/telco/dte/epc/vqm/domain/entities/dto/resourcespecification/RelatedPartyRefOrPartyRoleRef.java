package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.resourcespecification;

import lombok.Data;

@Data
public class RelatedPartyRefOrPartyRoleRef {

    private String atType;

    private String atBaseType;

    private String atSchemaLocation;

    private String role;

    private PartyRefOrPartyRoleRef partyOrPartyRole;
}
