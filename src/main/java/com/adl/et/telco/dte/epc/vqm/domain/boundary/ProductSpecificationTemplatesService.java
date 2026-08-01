package com.adl.et.telco.dte.epc.vqm.domain.boundary;

import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.getproducttemplates.GetProductSpecificationTemplatesResponse;

public interface ProductSpecificationTemplatesService {
    GetProductSpecificationTemplatesResponse getProductTemplates(String fields, String isBundle, String templateName, String id,String offset,String limit);
}
