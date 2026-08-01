package com.adl.et.telco.dte.epc.vqm.domain.boundary;


import com.adl.et.telco.dte.epc.vqm.application.transport.response.RateTypeResponse;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.*;
import com.adl.et.telco.dte.epc.vqm.domain.meta_data.WorkFlowEntityWrapper;

import java.util.List;

public interface MetaDataService {
    MainCanvasMetaData getMainCanvasMetaData(String offset, String limit, String tenantId);

    RateTypeResponse getRateType(String offset, String limit, String priceType);

    CandidateMetaData getCandidateMetaData(String offset, String limit, String serviceSpecificationId, String resourceSpecificationId, String tenantId);

    SimpleProductOfferings getSimpleProductOfferingsMetaData(String offset, String limit);

    OfferAvailability getOfferAvailability(String tenantId, String offset, String limit);

    CatalogInfoWrapper getCatalogInfoById(String offset, String limit, String id);

    List<Roles> getRoles();

    List<WorkFlow> getWorkFlow();

    WorkFlowEntityWrapper getFedWorkFlows(String id, String name, String offset, String limit);

}
