package com.adl.et.telco.dte.epc.vqm.domain.boundary;

import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.work_flow_management.WorkFlowByIdWrapper;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.work_flow_management.WorkFlowProcessWrapper;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.work_flow_management.WorkFlowStepsWrapper;


public interface WorkFlowManagementService {

   WorkFlowProcessWrapper getAllWorkFlowProcess(int offSet, int pageSize,String startDate, String endDate, String status, String workFlowType);

   WorkFlowStepsWrapper getWorkFlowStepsById(String processId);

   WorkFlowByIdWrapper getWorkFlowById(Long id);

}
