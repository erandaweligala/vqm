package com.adl.et.telco.dte.epc.vqm.application.transport.response;

import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.PricePlanInfo;
import lombok.Data;

@Data
public class PricePlanTemplateWrapper {
    private PricePlanInfo pricePlanInformation;
}
