package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.po;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@JsonIgnoreProperties(ignoreUnknown = true)
public class ProductSpecification {
    private String id;
    private String href;
    private String name;
    private String type;
    private String baseType;
    private String serviceSpecificationId;
    private String resourceSpecificationId;

}
