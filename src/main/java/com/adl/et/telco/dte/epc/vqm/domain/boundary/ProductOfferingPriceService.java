package com.adl.et.telco.dte.epc.vqm.domain.boundary;

import com.adl.et.telco.dte.epc.vqm.application.transport.response.AttachOfferingResponse;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.PricePlanInfo;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.PricePlanInformationResponse;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.productofferingprice.PricePlanInfoResponseWrapper;
import lombok.SneakyThrows;

import java.util.List;

public interface ProductOfferingPriceService {
    PricePlanInfo getPLAById(String id);

    PricePlanInformationResponse getProductOfferingPriceByIdResponse(String id);

    PricePlanInfoResponseWrapper searchPricePlan(String offset, String limit, String planName, String planId, String planType);

    @SneakyThrows
    List<AttachOfferingResponse> getAttachOfferingListById(String offset, String limit, String id);

}
