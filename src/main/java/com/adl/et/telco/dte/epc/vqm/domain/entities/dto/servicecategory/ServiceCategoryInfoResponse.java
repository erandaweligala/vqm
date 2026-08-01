package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.servicecategory;

import lombok.Data;

import java.util.List;

@Data
public class ServiceCategoryInfoResponse {

    private int totalCount;
    private List<ServiceCategoryDTO> resourceCategoryList;
}
