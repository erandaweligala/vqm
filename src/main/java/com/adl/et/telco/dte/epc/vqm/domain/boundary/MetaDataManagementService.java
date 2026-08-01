package com.adl.et.telco.dte.epc.vqm.domain.boundary;

import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.AlgoTypeEntityWrapper;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.MetaDataEntityWrapper;

public interface MetaDataManagementService {

    MetaDataEntityWrapper getMetaDataTypes(String metaDataType,String status, String tenantId);

    AlgoTypeEntityWrapper getAlgoType(String name,String status,String tenantId);
}
