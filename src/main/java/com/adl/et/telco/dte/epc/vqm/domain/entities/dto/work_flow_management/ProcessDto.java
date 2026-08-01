package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.work_flow_management;

import lombok.Data;

@Data
public class ProcessDto {

    private long processId;

    private String offerName;

    private String startDate;

    private String endDate;

    private String status;

    private String workflowType;
}
