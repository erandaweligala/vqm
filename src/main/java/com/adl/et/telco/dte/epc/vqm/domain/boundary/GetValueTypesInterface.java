package com.adl.et.telco.dte.epc.vqm.domain.boundary;


import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.ProductSpecCharacteristicValue;

import java.util.List;
import java.util.Map;

public interface GetValueTypesInterface {
    List<Map<String, Object>> getValueTypes(String schemaType);

    List<ProductSpecCharacteristicValue> getSchemaValuesFromObjectType(String valueType);
}

