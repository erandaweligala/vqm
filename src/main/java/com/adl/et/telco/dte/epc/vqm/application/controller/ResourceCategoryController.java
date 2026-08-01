package com.adl.et.telco.dte.epc.vqm.application.controller;

import com.adl.et.telco.dte.epc.vqm.application.transport.response.SuccessMessage;
import com.adl.et.telco.dte.epc.vqm.application.utils.ResponseUtils;
import com.adl.et.telco.dte.epc.vqm.domain.boundary.ResourceCategoryService;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.resourcecategory.ResourceCategoryByIdResponse;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.resourcecategory.ResourceCategoryInfoResponse;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("${base-url.context}/")
public class ResourceCategoryController {

    private final ResourceCategoryService service;
    private final ResponseUtils responseUtils;
    private static final Logger LOGGER = LogManager.getLogger(ResourceCategoryController.class);

    public ResourceCategoryController(ResourceCategoryService service, ResponseUtils responseUtils) {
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

    @GetMapping(value = "/getResourceCategoryInfo", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<SuccessMessage<ResourceCategoryInfoResponse>> getResourceCategory(@RequestParam(required = false) String offset,
                                                                                                          @RequestParam(required = false) String limit,
                                                                                                          HttpServletRequest request){
        LOGGER.info("offset={} | limit={} getResourceCategory Request Started", offset, limit);
        ResourceCategoryInfoResponse resourceCategoryInfoResponse = service.getResourceCategoryInfo(offset,limit);
        ResponseEntity<SuccessMessage<ResourceCategoryInfoResponse>> response= responseUtils.wrapSuccess(resourceCategoryInfoResponse, HttpStatus.OK);
        LOGGER.info("offset={} | limit={} getResourceCategory Request Completed", offset, limit);
        if (LOGGER.isDebugEnabled()) {
            LOGGER.debug("offset={} | limit={} getResourceCategory Request Completed",offset,limit);
        }
        return response;
    }

    @GetMapping(value = "/getResourceCategoryById/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<SuccessMessage<ResourceCategoryByIdResponse>> getResourceCandidateById(@PathVariable("id") String id,
                                                                                                 HttpServletRequest request){
        LOGGER.info("id={} | getResourceCategoryById Request Started", id);
        ResourceCategoryByIdResponse resourceCategoryByIdResponse = service.getResourceCategoryById(id);
        ResponseEntity<SuccessMessage<ResourceCategoryByIdResponse>> response= responseUtils.wrapSuccess(resourceCategoryByIdResponse, HttpStatus.OK);
        LOGGER.info("id={} | getResourceCategoryById Request Completed", id);
        if (LOGGER.isDebugEnabled()) {
            LOGGER.debug("id={} | getResourceCategoryById Request Completed",id);
        }
        return response;
    }
}
