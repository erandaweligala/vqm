package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.resourcespecification;

import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.ValidFor;
import lombok.Data;


@Data
public class ResourceSpecificationResponseDto {

    private String id;
    private String name;
    private String description;
    private String status;
    private String role;
    private ValidFor validFor;
}
