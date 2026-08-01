package com.adl.et.telco.dte.epc.vqm.domain.entities.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class MetaDataResponseDTO {

    private String id;
    private String name;
    private String metaDataType;
    private String status;
    private String description;
}
