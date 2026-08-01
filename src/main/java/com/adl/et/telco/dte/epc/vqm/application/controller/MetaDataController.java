package com.adl.et.telco.dte.epc.vqm.application.controller;

import com.adl.et.telco.dte.epc.vqm.application.constant.AppConstants;
import com.adl.et.telco.dte.epc.vqm.application.transport.response.*;
import com.adl.et.telco.dte.epc.vqm.application.utils.ResponseUtils;
import com.adl.et.telco.dte.epc.vqm.domain.boundary.MetaDataManagementService;
import com.adl.et.telco.dte.epc.vqm.domain.boundary.MetaDataService;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.*;
import com.adl.et.telco.dte.epc.vqm.domain.meta_data.WorkFlowEntityWrapper;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.SneakyThrows;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import java.util.List;

@RestController
@RequestMapping("${base-url.context}/")
public class MetaDataController extends BaseController {

    private final MetaDataService service;

    private final MetaDataManagementService metaDataManagementService;
    private final ResponseUtils responseUtils;
    private final ObjectMapper objectMapper;

    private static final Logger LOGGER = LogManager.getLogger(MetaDataController.class);


    public MetaDataController(MetaDataService service, MetaDataManagementService metaDataManagementService, ResponseUtils responseUtils, ObjectMapper objectMapper) {
        this.service = service;
        this.metaDataManagementService = metaDataManagementService;
        this.responseUtils = responseUtils;
        this.objectMapper = objectMapper;
    }

    /**
     * Retrieves the main canvas metadata with pagination and query parameters
     *
     * @param offset  The offset for pagination
     * @param limit   The limit for pagination
     * @param request The HttpServletRequest containing the request information
     * @return A ResponseEntity containing the main canvas metadata wrapped in a SuccessMessage
     */
    @GetMapping(value = "/mainCanvasMetaData", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<SuccessMessage<MainCanvasMetaDataWrapper>> getMainCanvasMetaData(@RequestParam(required = false) String offset,
                                                                                           @RequestParam(required = false) String limit,
                                                                                           HttpServletRequest request) {
        String tenantId = request.getHeader(AppConstants.TENANT_ID);
        MainCanvasMetaData mainCanvasMetaData = service.getMainCanvasMetaData(offset, limit, tenantId);
        MainCanvasMetaDataWrapper mainCanvasMetaDataWrapper = new MainCanvasMetaDataWrapper();
        mainCanvasMetaDataWrapper.setMainCanvasMetaData(mainCanvasMetaData);
        return responseUtils.wrapSuccess(mainCanvasMetaDataWrapper, HttpStatus.OK);
    }

    /**
     * Retrieves the candidate metadata with pagination and query parameters for the given service specification ID, resource specification ID, offset, limit, and tenant ID.
     *
     * @param offset                  the offset for pagination
     * @param limit                   the limit for pagination
     * @param serviceSpecificationId  the ID of the service specification associated with the candidate metadata
     * @param resourceSpecificationId the ID of the resource specification associated with the candidate metadata
     * @param request                 The HttpServletRequest containing the request information
     * @return the CandidateMetaData object containing the retrieved candidate metadata
     */
    @SneakyThrows
    @GetMapping(value = "/serviceAndResourceCandidate", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<SuccessMessage<CandidateMetaDataWrapper>> getCandidateMetaData(@RequestParam(required = false) String offset,
                                                                                         @RequestParam(required = false) String limit,
                                                                                         @RequestParam(required = false) String serviceSpecificationId,
                                                                                         @RequestParam(required = false) String resourceSpecificationId,
                                                                                         HttpServletRequest request) {
        LOGGER.info("Request started in getCandidateMetaData | offset={} | limit={} | serviceSpecificationId={} | resourceSpecificationId={}", offset, limit, serviceSpecificationId, resourceSpecificationId);
        String tenantId = request.getHeader(AppConstants.TENANT_ID);
        CandidateMetaData candidateMetaData = service.getCandidateMetaData(offset, limit, serviceSpecificationId, resourceSpecificationId, tenantId);
        CandidateMetaDataWrapper candidateMetaDataWrapper = new CandidateMetaDataWrapper();
        candidateMetaDataWrapper.setCandidateMetaData(candidateMetaData);
        ResponseEntity<SuccessMessage<CandidateMetaDataWrapper>> response = responseUtils.wrapSuccess(candidateMetaDataWrapper, HttpStatus.OK);
        LOGGER.info("Request completed in getCandidateMetaData | offset={} | limit={} | serviceSpecificationId={} | resourceSpecificationId={}", offset, limit, serviceSpecificationId, resourceSpecificationId);
        if (LOGGER.isDebugEnabled()) {
            LOGGER.debug("Request completed in getCandidateMetaData | offset={} | limit={} | serviceSpecificationId={} | resourceSpecificationId={} | response={}", offset, limit, serviceSpecificationId, resourceSpecificationId, objectMapper.writeValueAsString(response));

        }
        return response;
    }


    /**
     * Retrieves the main canvas metadata with pagination and query parameters
     *
     * @param offset  The offset for pagination
     * @param limit   The limit for pagination
     * @param request The HttpServletRequest containing the request information
     * @return A ResponseEntity containing the main canvas metadata wrapped in a SuccessMessage
     */
    @GetMapping(value = "/ProductOffering-data", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<SuccessMessage<SimpleProductOfferingsMetaDataWrapper>> getSimpleProductOfferingsMetaData(@RequestParam(required = false) String offset,
                                                                                                                   @RequestParam(required = false) String limit,
                                                                                                                   HttpServletRequest request) {

        SimpleProductOfferings simpleProductOfferings = service.getSimpleProductOfferingsMetaData(offset, limit);
        SimpleProductOfferingsMetaDataWrapper simpleProductOfferingsMetaDataWrapper = new SimpleProductOfferingsMetaDataWrapper();
        simpleProductOfferingsMetaDataWrapper.setSimpleProductOfferings(simpleProductOfferings);
        return responseUtils.wrapSuccess(simpleProductOfferingsMetaDataWrapper, HttpStatus.OK);
    }

    @GetMapping(value = "/offerAvailability-data", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<SuccessMessage<OfferAvailabilityWrapper>> getOfferAvailability(@RequestParam(required = false) String offset,
                                                                                         @RequestParam(required = false) String limit,
                                                                                         HttpServletRequest request) {

        String tenantId = request.getHeader(AppConstants.TENANT_ID);
        OfferAvailability offerAvailability = service.getOfferAvailability(tenantId, offset, limit);
        OfferAvailabilityWrapper offerAvailabilityWrapper = new OfferAvailabilityWrapper();
        offerAvailabilityWrapper.setOfferAvailability(offerAvailability);
        return responseUtils.wrapSuccess(offerAvailabilityWrapper, HttpStatus.OK);

    }

    /**
     * Retrieves the product offering information for the given ID and tenant ID.
     *
     * @return product offering information for the given ID
     */
    @GetMapping(value = "/getRoles", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<SuccessMessage<RolesResponseWrapper>> getRoles() {

        List<Roles> roles = service.getRoles();
        RolesResponseWrapper rolesResponseWrapper = new RolesResponseWrapper();
        rolesResponseWrapper.setRelatedParty(roles);

        return responseUtils.wrapSuccess(rolesResponseWrapper, HttpStatus.OK);
    }


    /**
     * Retrieves the product offering information for the given ID and tenant ID.
     *
     * @return product offering information for the given ID
     */
    @GetMapping(value = "/getWorkFlow", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<SuccessMessage<WorkFlowWrapper>> getWorkFlow() {

        List<WorkFlow> workFlows = service.getWorkFlow();
        WorkFlowWrapper workFlowWrapper = new WorkFlowWrapper();
        workFlowWrapper.setWorkFlow(workFlows);
        return responseUtils.wrapSuccess(workFlowWrapper, HttpStatus.OK);
    }


    /**
     * Retrieves all the Federation Workflows
     */
    @GetMapping(value = "/getFedWorkFlow", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<SuccessMessage<WorkFlowEntityWrapper>> getFedWorkFlowList(@RequestParam(required = false) String apiId,
                                                                                    @RequestParam(required = false) String apiName,
                                                                                    @RequestParam(required = false) String offset,
                                                                                    @RequestParam(required = false) String limit) {
        LOGGER.info("Request started in getFedWorkFlowList ");
        WorkFlowEntityWrapper fedWorkFlows = service.getFedWorkFlows(apiId, apiName, offset, limit);
        LOGGER.info("Request completed in getFedWorkFlowList");
        return responseUtils.wrapSuccess(fedWorkFlows, HttpStatus.OK);
    }


    /**
     * Retrieves all the MetaDataTypes for the given metaDataType and  tenant ID.
     *
     * @return all the metaDataTypes if the request parameter is not present
     */
    @GetMapping(value = "/getMetaData", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<SuccessMessage<MetaDataEntityWrapper>> getMetaData(@RequestParam(required = false) String metaDataType,
                                                                             @RequestParam(required = false) String status,
                                                                             HttpServletRequest request) {
        LOGGER.info("Request started in getMetaDataTypes");
        String tenantId = request.getHeader(AppConstants.TENANT_ID);
        MetaDataEntityWrapper metaDataTypes = metaDataManagementService.getMetaDataTypes(metaDataType, status, tenantId);
        LOGGER.info("Request completed in getMetaDataTypes ");
        return responseUtils.wrapSuccess(metaDataTypes, HttpStatus.OK);
    }


    /**
     * Retrieves all the AlgoTypes from the Database.
     */

    @SneakyThrows
    @GetMapping(value = "/getMetaData/getAlgoType", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<SuccessMessage<AlgoTypeEntityWrapper>> getAlgoType(@RequestParam(required = false) String name,
                                                                             @RequestParam(required = false) String status,
                                                                             HttpServletRequest request) {

        LOGGER.info("Request started in getAlgoTypes | request={} ", request);

        String tenantId = request.getHeader(AppConstants.TENANT_ID);
        AlgoTypeEntityWrapper algoType = metaDataManagementService.getAlgoType(name, status, tenantId);
        if (LOGGER.isDebugEnabled()) {
            LOGGER.debug("Request completed in getAlgoTypes |  response={} ", objectMapper.writeValueAsString(algoType));
        }
        return responseUtils.wrapSuccess(algoType, HttpStatus.OK);
    }


}


