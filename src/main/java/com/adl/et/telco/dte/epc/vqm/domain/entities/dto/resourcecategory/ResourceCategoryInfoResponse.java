package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.resourcecategory;

import lombok.Data;

import java.util.List;

@Data
public class ResourceCategoryInfoResponse {

    private int totalCount;
    private List<ResourceCategoryInfoDTO> resourceCategoryList;
}
