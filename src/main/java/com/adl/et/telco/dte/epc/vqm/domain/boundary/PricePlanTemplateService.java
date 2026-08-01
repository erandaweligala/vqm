package com.adl.et.telco.dte.epc.vqm.domain.boundary;

import com.adl.et.telco.dte.epc.vqm.application.transport.response.PLAListResponse;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.priceplantemplate.PLATemplateResponse;

public interface PricePlanTemplateService {
    PLATemplateResponse getPLATemplateById(String id);
    PLAListResponse getPLAList(String id, String priceType, String name, String offset, String limit);

}
