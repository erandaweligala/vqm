package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.work_flow_management;

import lombok.Data;
import org.json.simple.JSONObject;

@Data
public class ProcessData {

    private JSONObject inputData;

    private JSONObject sessionData;

    private JSONObject lastResponse;
}