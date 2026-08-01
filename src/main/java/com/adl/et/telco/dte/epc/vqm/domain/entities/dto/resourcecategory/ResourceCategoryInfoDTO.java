package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.resourcecategory;

import lombok.Data;

@Data
public class ResourceCategoryInfoDTO {

    private String id;

    private String name;

    private String description;

    private String lifecycleStatus;

    private Boolean isRoot;
}
