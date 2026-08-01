package com.adl.et.telco.dte.epc.vqm.domain.util;

import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.work_flow_management.ProcessDto;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.work_flow_management.ProcessListWrapper;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.work_flow_management.WorkFlowProcessWrapper;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class WorkFlowMappingUtils {

    public WorkFlowProcessWrapper getAllWorkFlowProcess(ProcessListWrapper processList) {

        List<ProcessDto> processDtoList = processList.getProcess().stream()
                .map(process -> {
                    ProcessDto processDto = new ProcessDto();
                    processDto.setProcessId(process.getProcessId());
                    processDto.setOfferName(process.getOfferName());
                    processDto.setStatus(process.getStatus());
                    processDto.setStartDate(process.getStartDate());
                    processDto.setEndDate(process.getEndDate());
                    processDto.setWorkflowType(process.getWorkflowType());
                    return processDto;
                })
                .collect(Collectors.toList());

        WorkFlowProcessWrapper workFlowProcessWrapper = new WorkFlowProcessWrapper();
        workFlowProcessWrapper.setTotalCount(processList.getTotalCount());
        workFlowProcessWrapper.setProcess(processDtoList);

        return workFlowProcessWrapper;
    }
}
