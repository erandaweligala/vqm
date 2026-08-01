package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.servicecategory;

import lombok.Data;

import java.util.List;

@Data
public class ServiceCategoryInfoWrapper {

    private String totalCount;
    private List<ServiceCategoryDTO> serviceCategory;
}
