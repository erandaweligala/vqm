package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.work_flow_management;

import lombok.Data;

import java.util.List;

@Data
public class Process {

	private long processId;

	private String offerName;

	private String startDate;

	private String endDate;

	private String workflowType;

	private String federationFlowName;

	private String status;

	private String failedStepNodeId;

	private List<Step> steps;

	private ProcessData processData;

}
