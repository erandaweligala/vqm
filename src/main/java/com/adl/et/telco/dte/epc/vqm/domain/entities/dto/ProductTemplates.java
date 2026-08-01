package com.adl.et.telco.dte.epc.vqm.domain.entities.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class ProductTemplates {
    private String id;
    private String href;
    private String description;
    private String lifecycleStatus;
    private String name;
    private String version;
    private String serviceSpecificationId;
    private String resourceSpecificationId;
}
