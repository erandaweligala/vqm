package com.adl.et.telco.dte.epc.vqm.application.controller;

import com.adl.et.telco.dte.epc.vqm.application.transport.response.SuccessMessage;
import com.adl.et.telco.dte.epc.vqm.application.utils.ResponseUtils;
import com.adl.et.telco.dte.epc.vqm.domain.boundary.WorkFlowManagementService;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.work_flow_management.WorkFlowByIdWrapper;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.work_flow_management.WorkFlowProcessWrapper;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.work_flow_management.WorkFlowStepsWrapper;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;


@RestController
@RequestMapping("${base-url.context}/federation")
public class WorkFlowManagementController {

    private static final Logger LOGGER = LogManager.getLogger(WorkFlowManagementController.class);
    private final WorkFlowManagementService service;
    private final ResponseUtils responseUtils;

    public WorkFlowManagementController(WorkFlowManagementService service, ResponseUtils responseUtils) {
        this.service = service;

        this.responseUtils = responseUtils;
    }

    @GetMapping(value = "/getAllProcess", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<SuccessMessage<WorkFlowProcessWrapper>> getAllWorkFlowProcess(
            @RequestParam(name = "offSet") Integer offSet,
            @RequestParam(name = "pageSize") Integer pageSize,
            @RequestParam(required = false) String startDate,
            @RequestParam(required = false) String endDate,
            @RequestParam(required = false) String status,
            @RequestParam(required = false) String workFlowType,
            HttpServletRequest request) {

        WorkFlowProcessWrapper getAllWorkFlowProcess = service.getAllWorkFlowProcess(offSet, pageSize, startDate, endDate, status, workFlowType);
        return responseUtils.wrapSuccess(getAllWorkFlowProcess, HttpStatus.OK);

    }

    @GetMapping(value = "/getWorkFlowStepsById/{processId}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<SuccessMessage<WorkFlowStepsWrapper>> getWorkFlowStepsById(@PathVariable String processId,
                                                                                     HttpServletRequest request) {

        WorkFlowStepsWrapper workFlowStepsByProcessId = service.getWorkFlowStepsById(processId);
        return responseUtils.wrapSuccess(workFlowStepsByProcessId, HttpStatus.OK);

    }

    /**
     * Retrieves the workflow details for the relevant id
     */

    @GetMapping(value = "/getWorkFlowById/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<SuccessMessage<WorkFlowByIdWrapper>> getWorkFlowById(@PathVariable Long id,
                                                                               HttpServletRequest request) {

        LOGGER.info("Request started in getWorkFlow");
        WorkFlowByIdWrapper workFlowByIdWrapper = service.getWorkFlowById(id);

        LOGGER.info("Request completed in getMetaDataTypes ");
        return responseUtils.wrapSuccess(workFlowByIdWrapper, HttpStatus.OK);


    }
}
