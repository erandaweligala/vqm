package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.work_flow_management;

import lombok.Data;
import org.json.simple.JSONObject;

@Data
public class Step {

    private int stepSeq;

    private String name;

    private String desc;

    private String lastExecutionDate;

    private String completedDate;

    private String result;

    private String status;

    private String resultMessage;

    private JSONObject input;

    private JSONObject output;
}