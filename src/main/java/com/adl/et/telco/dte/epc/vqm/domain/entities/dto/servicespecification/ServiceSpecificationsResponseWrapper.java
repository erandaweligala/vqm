package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.servicespecification;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class ServiceSpecificationsResponseWrapper {

    private String totalCount;
    private List<ServiceSpecifications> serviceSpecifications;
}
