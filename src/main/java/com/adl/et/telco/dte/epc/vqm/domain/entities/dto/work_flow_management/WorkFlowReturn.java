package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.work_flow_management;

import lombok.Data;

import java.util.List;

@Data
public class WorkFlowReturn {
        private String blockId;
        private List<OutputParam> outputParams;
}
