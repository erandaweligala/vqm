package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.service_candidate;

import lombok.Data;

import java.util.List;

@Data
public class ServiceCandidateDTOWrapper {
    private Object totalCount;
    private List<ServiceCandidate> serviceCandidate;

}
