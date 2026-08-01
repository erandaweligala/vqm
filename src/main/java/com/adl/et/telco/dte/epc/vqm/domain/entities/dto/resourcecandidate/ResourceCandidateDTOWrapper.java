package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.resourcecandidate;

import lombok.Data;

import java.util.List;

@Data
public class ResourceCandidateDTOWrapper {
    private Object totalCount;
    private List<ResourceCandidate> resourceCandidate;

}
