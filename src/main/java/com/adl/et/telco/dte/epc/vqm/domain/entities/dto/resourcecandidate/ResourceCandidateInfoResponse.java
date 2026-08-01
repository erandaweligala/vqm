package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.resourcecandidate;

import lombok.Data;

import java.util.List;

@Data
public class ResourceCandidateInfoResponse {

    private int totalCount;
    private List<ResourceCandidateDTO> resourceCandidate;
}
