package com.adl.et.telco.dte.epc.vqm.domain.boundary;

import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.service_candidate.ServiceCandidateByIdWrapper;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.service_candidate.ServiceCandidateData;

public interface ServiceCandidateService {

    ServiceCandidateData getServiceCandidatesList(String offset,String limit,String specName,String specId,String fields);

    ServiceCandidateByIdWrapper getServiceCandidateById(String id);

}
