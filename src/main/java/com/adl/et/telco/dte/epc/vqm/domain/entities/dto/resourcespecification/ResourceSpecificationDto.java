package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.resourcespecification;

import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.ValidFor;
import lombok.Data;

import java.util.List;

@Data
public class ResourceSpecificationDto {

    private String id;
    private String name;
    private String description;
    private String lifecycleStatus;
    private ValidFor validFor;
    private List<RelatedPartyRefOrPartyRoleRef> relatedParty;
}
