package com.adl.et.telco.dte.epc.vqm.domain.boundary;


import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.servicespecification.ServiceSpecificationByIdWrapper;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.servicespecification.ServiceSpecificationDto;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.servicespecification.ServiceSpecificationsResponseWrapper;

import java.util.List;

public interface ServiceSpecificationService {
    List<ServiceSpecificationDto> getServiceSpecification(String offset, String limit, String fields);

    ServiceSpecificationsResponseWrapper getServiceSpecifications(String offset, String limit,String name,String id, String fields);

    ServiceSpecificationByIdWrapper getServiceSpecificationsById(String offset, String limit, String name, String id, String fields);
}
