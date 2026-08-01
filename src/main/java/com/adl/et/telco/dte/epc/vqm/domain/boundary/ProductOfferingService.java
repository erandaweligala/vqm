package com.adl.et.telco.dte.epc.vqm.domain.boundary;

import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.ProductOfferingWrapper;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.life_cycle_managment.ChangeHistoryResponse;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.po.ProductOfferingInfoByIdResponse;


public interface ProductOfferingService {

    ProductOfferingWrapper getProductOfferingList(String offset, String limit, String offeringId, String offeringName, String lifecycleStatus);

    ProductOfferingInfoByIdResponse getProductOfferingById(String id, String specId);

    ChangeHistoryResponse getChangeHistoryResponseByOfferingId(String id);

}
