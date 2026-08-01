package com.adl.et.telco.dte.epc.vqm.domain.service;

import com.adl.et.telco.dte.epc.vqm.domain.boundary.AdapterClientInterface;
import com.adl.et.telco.dte.epc.vqm.domain.boundary.WorkFlowRepository;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.work_flow_management.Process;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.work_flow_management.*;
import com.adl.et.telco.dte.epc.vqm.domain.util.WorkFlowMappingUtils;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class WorkFlowManagementServiceImplTest {

    @InjectMocks
    private WorkFlowManagementServiceImpl workFlowManagementService;

    @Mock
    private AdapterClientInterface adapterClientInterface;

    @Mock
    private WorkFlowMappingUtils workFlowMappingUtils;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.initMocks(this);
    }

    @Test
    void testGetAllWorkFlowProcess() {
        // Create sample input parameters
        String startDate = "2023-09-14";
        String endDate = "2023-09-15";
        String status = "Status1";
        String workFlowType = "WorkflowType1";
        int offSet = 0;
        int pageSize = 10;

        ProcessListWrapper processListWrapper = new ProcessListWrapper();
        // Create a sample list of Process objects for testing
        List<Process> processList = new ArrayList<>();
        ProcessDto process1 = new ProcessDto();
        process1.setProcessId(1L);
        process1.setOfferName("Offer1");
        process1.setStatus("Status1");
        process1.setStartDate("2023-09-14");
        process1.setEndDate("2023-09-15");
        process1.setWorkflowType("WorkflowType1");

        ProcessDto process2 = new ProcessDto();
        process2.setProcessId(2L);
        process2.setOfferName("Offer2");
        process2.setStatus("Status2");
        process2.setStartDate("2023-09-16");
        process2.setEndDate("2023-09-17");
        process2.setWorkflowType("WorkflowType2");

        List<ProcessDto> processDtoList = new ArrayList<>();
        processDtoList.add(process1);
        processDtoList.add(process2);
        // Add your sample Process objects here

        // Create a sample WorkFlowProcessWrapper for the expected result
        WorkFlowProcessWrapper expectedWrapper = new WorkFlowProcessWrapper();
        expectedWrapper.setProcess(processDtoList);
        // Add your expected ProcessDto objects to the wrapper here

        processListWrapper.setProcess(processList);
        processListWrapper.setTotalCount("2");
        // Mock the behavior of adapterClientInterface
        when(adapterClientInterface.getAllProcess(anyMap(), anyMap())).thenReturn(processListWrapper);

        // Mock the behavior of workFlowMappingUtils
        when(workFlowMappingUtils.getAllWorkFlowProcess(processListWrapper)).thenReturn(expectedWrapper);

        // Call the method being tested
        WorkFlowProcessWrapper result = workFlowManagementService.getAllWorkFlowProcess(offSet,pageSize,startDate, endDate, status, workFlowType);

        // Verify that the adapterClientInterface method was called with the correct parameters
        verify(adapterClientInterface).getAllProcess(anyMap(), anyMap());

        // Verify that the workFlowMappingUtils method was called with the correct parameter
        verify(workFlowMappingUtils).getAllWorkFlowProcess(processListWrapper);

        assertEquals(2, result.getProcess().size());
        ProcessDto processDto1 = result.getProcess().get(0);
        assertEquals(1L, processDto1.getProcessId());
        assertEquals("Offer1", processDto1.getOfferName());
        assertEquals("Status1", processDto1.getStatus());
        assertEquals("2023-09-14", processDto1.getStartDate());
        assertEquals("2023-09-15", processDto1.getEndDate());
        assertEquals("WorkflowType1", processDto1.getWorkflowType());

    }

    @Test
    void testGetWorkFlowStepsById() {
        // Create a sample processId
        String processId = "123";

        // Create a sample Process object for testing
        Process sampleProcess = new Process();
        // Set properties of the sampleProcess as needed for testing

        // Mock the behavior of adapterClientInterface.getProcessById
        when(adapterClientInterface.getProcessById(anyMap(), anyMap())).thenReturn(sampleProcess);

        // Call the method being tested
        WorkFlowStepsWrapper result = workFlowManagementService.getWorkFlowStepsById(processId);

        // Verify that adapterClientInterface.getProcessById was called with the correct parameters
        Map<String, Object> pathParams = new HashMap<>();
        pathParams.put("processId", processId);
        verify(adapterClientInterface).getProcessById(eq(pathParams), anyMap());

    }

    @Test
    void test_getWorkFlowById_returnsExpectedData() {
        // Create mock objects
        AdapterClientInterface adapterClientInterface = Mockito.mock(AdapterClientInterface.class);
        WorkFlowRepository workFlowRepository;
        workFlowRepository = Mockito.mock(WorkFlowRepository.class);
        WorkFlowMappingUtils workFlowMappingUtils = Mockito.mock(WorkFlowMappingUtils.class);

        // Create test data
        Long id = 123L;

        // Create mock response
        Optional<WorkFlowById> response = Optional.of(new WorkFlowById());
        // Set mock response data

        Mockito.when(workFlowRepository.findById(Mockito.anyLong())).thenReturn(response);

        // Create instance of WorkFlowManagementServiceImpl
        WorkFlowManagementServiceImpl workFlowManagementService = new WorkFlowManagementServiceImpl(adapterClientInterface, workFlowRepository, workFlowMappingUtils);

        // Call the method to be tested
        WorkFlowByIdWrapper result = workFlowManagementService.getWorkFlowById(id);

        // Assert the result
        assertNotNull(result);
        // Add more assertions as needed
    }
    @Test
    void testSneakyThrows() throws Exception {
        AdapterClientInterface adapterClientInterface = Mockito.mock(AdapterClientInterface.class);
        WorkFlowRepository workFlowRepository;
        workFlowRepository = Mockito.mock(WorkFlowRepository.class);
        WorkFlowMappingUtils workFlowMappingUtils = Mockito.mock(WorkFlowMappingUtils.class);
        WorkFlowManagementServiceImpl workFlowManagementService = new WorkFlowManagementServiceImpl(adapterClientInterface, workFlowRepository, workFlowMappingUtils);
        when( workFlowRepository.findById(anyLong())).thenThrow(new RuntimeException());
        when(adapterClientInterface.getProcessById(anyMap(),anyMap())).thenThrow(new RuntimeException());
        when( adapterClientInterface.getAllProcess(anyMap(),anyMap())).thenThrow(new RuntimeException());
        assertThrows(Exception.class, () ->  workFlowManagementService.getWorkFlowById(anyLong()));
        assertThrows(Exception.class, () ->  workFlowManagementService.getWorkFlowStepsById(anyString()));
        assertThrows(Exception.class, () ->  workFlowManagementService.getAllWorkFlowProcess(anyInt(),anyInt(),anyString(),anyString(),anyString(),anyString()));
    }
}