package com.adl.et.telco.dte.epc.vqm.application.transport.response;

import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.resourcespecification.ResourceSpecification;
import lombok.Data;

import java.util.List;

@Data
public class ResourceSpecificationWrapper {
    private List<ResourceSpecification> resourceSpecification;
}
