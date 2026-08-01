package com.adl.et.telco.dte.epc.vqm.domain.boundary;

import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.servicecategory.ServiceCategoryByIdResponse;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.servicecategory.ServiceCategoryInfoResponse;

public interface ServiceCategoryService {

    ServiceCategoryInfoResponse getServiceCategoryInfo(String offset, String limit);

    ServiceCategoryByIdResponse getServiceCategoryById(String id);
}
