package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.schema;

import lombok.Data;
import org.json.simple.JSONObject;

import java.util.List;
import java.util.Map;

@Data
public class ValueTypeWrapper {
    private List<Map<String, Object>> valueTypes;

}
