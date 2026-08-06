package com.adl.et.telco.dte.epc.vqm.domain.service;

import com.adl.et.telco.dte.epc.vqm.domain.boundary.AdapterClientInterface;
import com.adl.et.telco.dte.epc.vqm.domain.boundary.WorkFlowManagementService;
import com.adl.et.telco.dte.epc.vqm.domain.boundary.WorkFlowRepository;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.work_flow_management.Process;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.work_flow_management.*;
import com.adl.et.telco.dte.epc.vqm.domain.util.WorkFlowMappingUtils;
import lombok.SneakyThrows;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class WorkFlowManagementServiceImpl implements WorkFlowManagementService {

    private static final Logger LOGGER = LogManager.getLogger(WorkFlowManagementServiceImpl.class);

    private final AdapterClientInterface adapterClientInterface;
    private final WorkFlowRepository workFlowRepository;


    private final WorkFlowMappingUtils workFlowMappingUtils;

    public WorkFlowManagementServiceImpl(AdapterClientInterface adapterClientInterface, WorkFlowRepository workFlowRepository, WorkFlowMappingUtils workFlowMappingUtils) {
        this.adapterClientInterface = adapterClientInterface;
        this.workFlowRepository = workFlowRepository;
        this.workFlowMappingUtils = workFlowMappingUtils;
    }

    @Override
    public WorkFlowProcessWrapper getAllWorkFlowProcess(int offSet, int pageSize,String startDate, String endDate, String status, String workFlowType) {

        LOGGER.info("id={} Method execution started in getAllWorkFlowProcess", workFlowType);

        ProcessListWrapper processList = adapterClientInterface.getAllProcess(new HashMap<>(), getQueryParams(offSet,pageSize,startDate, endDate, status, workFlowType));

        WorkFlowProcessWrapper workFlowProcessWrapper = workFlowMappingUtils.getAllWorkFlowProcess(processList);

        LOGGER.info("id={} Method execution completed in getAllWorkFlowProcess", workFlowType);
        return workFlowProcessWrapper;
    }

    @SneakyThrows
    public WorkFlowStepsWrapper getWorkFlowStepsById(String processId) {

        LOGGER.info("id={} Method execution started in getWorkFlowStepsById", processId);
        Process process = adapterClientInterface.getProcessById(Map.of("processId", processId), new HashMap<>());

        WorkFlowStepsWrapper workFlowStepsWrapper = new WorkFlowStepsWrapper();

        if (Objects.nonNull(process)) {

            List<Step> workFlowStepsList = process.getSteps();
            workFlowStepsWrapper.setWorkFlowSteps(workFlowStepsList);

        }
        LOGGER.info("id={} Method execution completed in getWorkFlowStepsById", processId);
        return workFlowStepsWrapper;
    }

    @SneakyThrows
    private Map<String, Object> getQueryParams(int offSet, int pageSize,String startDate, String endDate, String status, String workFlowType) {

        Map<String, Object> getQueryParams = new HashMap<>();
        getQueryParams.put("offSet", offSet);
        getQueryParams.put("pageSize", pageSize);
        if(startDate != null){
            getQueryParams.put("startDate", startDate);
        }
        if(endDate != null){
            getQueryParams.put("endDate", endDate);
        }
        if(status != null){
            getQueryParams.put("status", status);
        }
        if(workFlowType!= null){
            getQueryParams.put("workFlowType", workFlowType);
        }
        return getQueryParams;
    }

    @SneakyThrows
    public WorkFlowByIdWrapper getWorkFlowById(Long id) {
        LOGGER.info("Fetching data for ID: {}", id);
        Optional<WorkFlowById> response = workFlowRepository.findById(id);
        LOGGER.info("Retrieved data from MongoDB: {}", response.orElse(null));

        WorkFlowByIdWrapper workFlowByIdWrapper = new WorkFlowByIdWrapper();
        response.ifPresent(workFlowByIdWrapper::setWorkFlowDetails);

        LOGGER.info("Returning WorkFlowByIdWrapper: {}", workFlowByIdWrapper);
        return  workFlowByIdWrapper;
    }

}
