package com.adl.et.telco.dte.epc.vqm.application.controller;

import com.adl.et.telco.dte.epc.vqm.application.transport.response.SuccessMessage;
import com.adl.et.telco.dte.epc.vqm.application.utils.ResponseUtils;
import com.adl.et.telco.dte.epc.vqm.domain.boundary.ServiceCategoryService;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.servicecategory.ServiceCategoryByIdResponse;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.servicecategory.ServiceCategoryInfoResponse;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("${base-url.context}/")
public class ServiceCategoryController {

    private final ServiceCategoryService service;
    private final ResponseUtils responseUtils;
    private static final Logger LOGGER = LogManager.getLogger(ServiceCategoryController.class);

    public ServiceCategoryController(ServiceCategoryService service, ResponseUtils responseUtils) {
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

    @GetMapping(value = "/getServiceCategoryInfo", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<SuccessMessage<ServiceCategoryInfoResponse>> getServiceCategory(@RequestParam(required = false) String offset,
                                                                                            @RequestParam(required = false) String limit,
                                                                                            HttpServletRequest request){
        LOGGER.info("offset={} | limit={} getResourceCategory Request Started", offset, limit);
        ServiceCategoryInfoResponse serviceCategoryInfoResponse = service.getServiceCategoryInfo(offset,limit);
        ResponseEntity<SuccessMessage<ServiceCategoryInfoResponse>> response= responseUtils.wrapSuccess(serviceCategoryInfoResponse, HttpStatus.OK);
        LOGGER.info("offset={} | limit={} getResourceCategory Request Completed", offset, limit);
        if (LOGGER.isDebugEnabled()) {
            LOGGER.debug("offset={} | limit={} getResourceCategory Request Completed",offset,limit);
        }
        return response;
    }

    @GetMapping(value = "/getServiceCategoryById/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<SuccessMessage<ServiceCategoryByIdResponse>> getServiceCategoryById(@PathVariable("id") String id,
                                                                                                 HttpServletRequest request){
        LOGGER.info("id={} | getResourceCategoryById Request Started", id);
        ServiceCategoryByIdResponse serviceCategoryByIdResponse = service.getServiceCategoryById(id);
        ResponseEntity<SuccessMessage<ServiceCategoryByIdResponse>> response= responseUtils.wrapSuccess(serviceCategoryByIdResponse, HttpStatus.OK);
        LOGGER.info("id={} | getResourceCategoryById Request Completed", id);
        if (LOGGER.isDebugEnabled()) {
            LOGGER.debug("id={} | getResourceCategoryById Request Completed",id);
        }
        return response;
    }

}
