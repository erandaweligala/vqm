package com.adl.et.telco.dte.epc.vqm.domain.boundary;

import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.resourcecandidate.ResourceCandidateByIdResponse;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.resourcecandidate.ResourceCandidateInfoResponse;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.resourcecandidate.ResourceCandidateListBySpecResponse;

public interface ResourceCandidateService {

    ResourceCandidateInfoResponse getResourceCandidateInfo(String offset, String limit);

    ResourceCandidateByIdResponse getResourceCandidateById(String id);

    ResourceCandidateListBySpecResponse getResourceCandidatesList(String offset, String limit, String specName, String specId, String fields);
}
