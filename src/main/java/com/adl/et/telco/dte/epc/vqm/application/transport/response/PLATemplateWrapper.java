package com.adl.et.telco.dte.epc.vqm.application.transport.response;

import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.priceplantemplate.PLATemplateResponse;
import lombok.Data;

@Data
public class PLATemplateWrapper {
    private PLATemplateResponse pricePlanTemplateInfo;
}
