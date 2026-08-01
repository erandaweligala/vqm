package com.adl.et.telco.dte.epc.vqm.domain.entities.dto;

import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.resourcespecification.GetResourceSpecificationByIdDto;
import lombok.Data;

@Data
public class ResourceSpecificationByIdWrapper {
    private GetResourceSpecificationByIdDto resourceSpecification;
}
