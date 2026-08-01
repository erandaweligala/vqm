package com.adl.et.telco.dte.epc.vqm.domain.entities.dto;

import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.resourcecandidate.ResourceCandidateDTO;
import lombok.Data;

import java.util.List;

@Data
public class ResourceCandidateInfoWrapper {

    private String totalCount;
    private List<ResourceCandidateDTO> resourceCandidate;
}
