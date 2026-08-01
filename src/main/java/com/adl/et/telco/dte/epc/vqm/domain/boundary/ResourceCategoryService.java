package com.adl.et.telco.dte.epc.vqm.domain.boundary;

import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.resourcecategory.ResourceCategoryByIdResponse;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.resourcecategory.ResourceCategoryInfoResponse;

public interface ResourceCategoryService {

    ResourceCategoryInfoResponse getResourceCategoryInfo(String offset, String limit);

    ResourceCategoryByIdResponse getResourceCategoryById(String id);
}
