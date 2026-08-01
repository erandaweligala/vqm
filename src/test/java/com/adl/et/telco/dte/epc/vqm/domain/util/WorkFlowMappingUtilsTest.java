package com.adl.et.telco.dte.epc.vqm.domain.util;

import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.work_flow_management.Process;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.work_flow_management.ProcessListWrapper;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.work_flow_management.WorkFlowProcessWrapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.MockitoAnnotations;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WorkFlowMappingUtilsTest {
    @InjectMocks
    WorkFlowMappingUtils workFlowMappingUtils;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.initMocks(this);
    }

    @Test
    void getAllWorkFlowProcess() {
        ProcessListWrapper processListWrapper =new ProcessListWrapper();
        processListWrapper.setTotalCount("4");
        List<Process> processList=new ArrayList<>();
        Process process=new Process();
        process.setProcessId(00001L);
        process.setStatus("Active");
        process.setEndDate("2024/05/20");
        process.setOfferName("Test Offer");
        process.setStartDate("2024/05/14");
        process.setFederationFlowName("Test Federation Flow");
        process.setWorkflowType("Test Work Flow");
        process.setFailedStepNodeId("Test Failed Id 1");
        processList.add(process);
        Process process2 =new Process();
        process2.setProcessId(00002L);
        process2.setStatus("Deactivate");
        process2.setEndDate("2024/05/20");
        process2.setOfferName("Test Offer");
        process2.setStartDate("2024/05/14");
        process2.setFederationFlowName("Test Federation Flow");
        process2.setWorkflowType("Test Work Flow");
        process2.setFailedStepNodeId("Test Failed Id 2");
        processList.add(process2);
        Process process3 =new Process();
        process3.setProcessId(00003L);
        process3.setStatus("Discontinued");
        process3.setEndDate("2024/05/20");
        process3.setOfferName("Test Offer");
        process3.setStartDate("2024/05/14");
        process3.setFederationFlowName("Test Federation Flow");
        process3.setWorkflowType("Test Work Flow");
        process3.setFailedStepNodeId("Test Failed Id 1");
        processList.add(process3);
        Process process4 =new Process();
        process4.setProcessId(00004L);
        process4.setStatus("Contained");
        process4.setEndDate("2024/05/20");
        process4.setOfferName("Test Offer");
        process4.setStartDate("2024/05/14");
        process4.setFederationFlowName("Test Federation Flow");
        process4.setWorkflowType("Test Work Flow");
        process4.setFailedStepNodeId("Test Failed Id 1");
        processList.add(process4);
        processListWrapper.setProcess(processList);
        WorkFlowProcessWrapper result=workFlowMappingUtils.getAllWorkFlowProcess(processListWrapper);
        assertNotNull(result);
    }
}