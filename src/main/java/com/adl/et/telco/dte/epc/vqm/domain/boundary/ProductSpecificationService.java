package com.adl.et.telco.dte.epc.vqm.domain.boundary;

import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.ProductSpecification;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.productspec.ProductSpecificationResponse;


public interface ProductSpecificationService {
    ProductSpecification getProductSpecificationById(String id, String tenantId);

    ProductSpecificationResponse getProductSpecificationTemplateById(String id);



}
