package com.adl.et.telco.dte.epc.vqm.application.controller;

import com.adl.et.telco.dte.epc.vqm.application.transport.response.SuccessMessage;
import com.adl.et.telco.dte.epc.vqm.application.utils.ResponseUtils;
import com.adl.et.telco.dte.epc.vqm.domain.boundary.ResourceCandidateService;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.resourcecandidate.ResourceCandidateByIdResponse;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.resourcecandidate.ResourceCandidateInfoResponse;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.resourcecandidate.ResourceCandidateListBySpecResponse;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("${base-url.context}/")
public class ResourceCandidateController {

    private final ResourceCandidateService service;
    private final ResponseUtils responseUtils;
    private static final Logger LOGGER = LogManager.getLogger(ResourceCandidateController.class);

    public ResourceCandidateController(ResourceCandidateService service, ResponseUtils responseUtils) {
        this.service = service;
        this.responseUtils = responseUtils;
    }
    /**
     * Retrieves the resource specification.
     *
     * @param offset for pagination
     * @param limit for pagination
     * @param request the HTTP servlet request
     * @return a ResponseEntity containing a SuccessMessage with the retrieved ResourceCandidate and an HTTP status of OK
     */

    @GetMapping(value = "/getResourceCandidateInfo", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<SuccessMessage<ResourceCandidateInfoResponse>> getResourceCandidate(@RequestParam(required = false) String offset,
                                                                                                  @RequestParam(required = false) String limit,
                                                                                                  HttpServletRequest request){
        LOGGER.info("offset={} | limit={} getResourceCandidate Request Started", offset, limit);
        ResourceCandidateInfoResponse resourceCandidateInfoResponse = service.getResourceCandidateInfo(offset,limit);
        ResponseEntity<SuccessMessage<ResourceCandidateInfoResponse>> response= responseUtils.wrapSuccess(resourceCandidateInfoResponse, HttpStatus.OK);
        LOGGER.info("offset={} | limit={} getResourceCandidate Request Completed", offset, limit);
        if (LOGGER.isDebugEnabled()) {
            LOGGER.debug("offset={} | limit={} getResourceCandidate Request Completed",offset,limit);
        }
        return response;
    }

    @GetMapping(value = "/getResourceCandidateById/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<SuccessMessage<ResourceCandidateByIdResponse>> getResourceCandidateById(@PathVariable("id") String id,
                                                                                                      HttpServletRequest request){
        LOGGER.info("id={} | getResourceCandidateById Request Started", id);
        ResourceCandidateByIdResponse resourceCandidateByIdResponse = service.getResourceCandidateById(id);
        ResponseEntity<SuccessMessage<ResourceCandidateByIdResponse>> response= responseUtils.wrapSuccess(resourceCandidateByIdResponse, HttpStatus.OK);
        LOGGER.info("id={} | getResourceCandidateById Request Completed", id);
        if (LOGGER.isDebugEnabled()) {
            LOGGER.debug("id={} | getResourceCandidateById Request Completed",id);
        }
        return response;
    }

    @GetMapping(value="getResourceCandidateData",produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<SuccessMessage<ResourceCandidateListBySpecResponse>> getServiceCandidateData(@RequestParam(required = false) String offset,
                                                                                        @RequestParam(required = false) String limit,
                                                                                        @RequestParam(required = false) String fields,
                                                                                        @RequestParam(required = false) String specName,
                                                                                        @RequestParam (required = false) String specId, HttpServletRequest request) {
        ResourceCandidateListBySpecResponse resourceCandidateListBySpecResponse =service.getResourceCandidatesList(offset, limit,specName, specId,fields);
        return responseUtils.wrapSuccess(resourceCandidateListBySpecResponse, HttpStatus.OK);

    }
}
