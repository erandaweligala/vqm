package com.adl.et.telco.dte.epc.vqm.application.transport.response;

import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.servicespecification.ServiceSpecification;
import lombok.Data;

import java.util.List;

@Data
public class ServiceSpecificationWrapper {
    private String totalCount;
    private List<ServiceSpecification> serviceSpecification;
}
