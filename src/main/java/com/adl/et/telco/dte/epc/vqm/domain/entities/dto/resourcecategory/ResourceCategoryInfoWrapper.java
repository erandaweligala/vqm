package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.resourcecategory;

import lombok.Data;

import java.util.List;

@Data
public class ResourceCategoryInfoWrapper {

    private String totalCount;
    private List<ResourceCategoryDTO> resourceCategory;
}
