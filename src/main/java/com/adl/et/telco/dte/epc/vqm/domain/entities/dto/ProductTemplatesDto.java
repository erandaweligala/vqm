package com.adl.et.telco.dte.epc.vqm.domain.entities.dto;

import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.getproducttemplates.ProductSpecAttributeTemp;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@JsonIgnoreProperties(ignoreUnknown = true)
public class ProductTemplatesDto {
    private String id;
    private String href;
    private String description;
    private String lifecycleStatus;
    private String name;
    private String version;
    private List<ServiceSpecification> serviceSpecification;
    private List<ResourceSpecification> resourceSpecification;
    private List<ProductSpecAttributeTemp> productSpecCharacteristic;
}
