package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.work_flow_management;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;
@Data
public class WorkFlowByIdDTO {
    private String id;
    private String name;
    private String description;
    private List<WorkFlowBlock> workFlows;
    @JsonProperty("return")
    private WorkFlowReturn returnData;

}
