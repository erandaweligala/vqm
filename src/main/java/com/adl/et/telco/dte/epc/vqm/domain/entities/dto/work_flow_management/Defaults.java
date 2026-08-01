package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.work_flow_management;

import lombok.Data;

import java.util.List;

@Data
public class Defaults {
    private String nextNode;
    private List<WorkFlowVariable> variable;
}
