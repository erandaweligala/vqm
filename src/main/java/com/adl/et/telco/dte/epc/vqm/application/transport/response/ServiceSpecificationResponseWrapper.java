package com.adl.et.telco.dte.epc.vqm.application.transport.response;

import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.servicespecification.ServiceSpecificationDto;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class ServiceSpecificationResponseWrapper {
    private List<ServiceSpecificationDto> serviceSpecification;
}
