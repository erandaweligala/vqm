package com.adl.et.telco.dte.epc.vqm.domain.boundary;

import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.resourcespecification.ResourceSpecificationByIdResponse;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.resourcespecification.ResourceSpecificationResponse;


public interface ResourceSpecificationService {
    ResourceSpecificationResponse getResourceSpecification(String offset, String limit);

    ResourceSpecificationByIdResponse getResourceSpecificationById(String id);
}
