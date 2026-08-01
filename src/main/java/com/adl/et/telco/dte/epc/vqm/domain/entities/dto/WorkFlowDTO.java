package com.adl.et.telco.dte.epc.vqm.domain.entities.dto;

import lombok.Data;

import javax.persistence.Id;

@Data
public class WorkFlowDTO {
    @Id
    private String id;
    private String workflowType;
    private String fedWorkFlow;
    private String orderingWF;
    private String desc;




}
