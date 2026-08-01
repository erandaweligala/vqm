package com.adl.et.telco.dte.epc.vqm.application.controller;

import com.adl.et.telco.dte.epc.vqm.application.transport.response.SuccessMessage;
import com.adl.et.telco.dte.epc.vqm.application.utils.ResponseUtils;
import com.adl.et.telco.dte.epc.vqm.domain.boundary.ResourceSpecificationService;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.resourcespecification.ResourceSpecificationByIdResponse;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.resourcespecification.ResourceSpecificationResponse;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("${base-url.context}/")
public class ResourceSpecificationController {
    private final ResourceSpecificationService service;
    private final ResponseUtils responseUtils;
    private static final Logger LOGGER = LogManager.getLogger(ResourceSpecificationController.class);

    public ResourceSpecificationController(ResourceSpecificationService service, ResponseUtils responseUtils) {
        this.service = service;
        this.responseUtils = responseUtils;
    }
    /**
     * Retrieves the resource specification.
     *
     * @param offset for pagination
     * @param limit for pagination
     * @param fields for segregation
     * @param request the HTTP servlet request
     * @return a ResponseEntity containing a SuccessMessage with the retrieved ResourceSpecification and an HTTP status of OK
     */

    @GetMapping(value = "/getResourceSpecificationInfo", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<SuccessMessage<ResourceSpecificationResponse>> getResourceSpecification(@RequestParam(required = false) String offset,
                                                                                                  @RequestParam(required = false) String limit,
                                                                                                  HttpServletRequest request){
        LOGGER.info("offset={} | limit={} getResourceSpecification Request Started", offset, limit);
        ResourceSpecificationResponse resourceSpecificationResponse = service.getResourceSpecification(offset,limit);
        ResponseEntity<SuccessMessage<ResourceSpecificationResponse>> response= responseUtils.wrapSuccess(resourceSpecificationResponse, HttpStatus.OK);
        LOGGER.info("offset={} | limit={} getResourceSpecification Request Completed", offset, limit);
        if (LOGGER.isDebugEnabled()) {
            LOGGER.debug("offset={} | limit={} getResourceSpecification Request Completed",offset,limit);
        }
        return response;
    }

    @GetMapping(value = "/getResourceSpecificationById/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<SuccessMessage<ResourceSpecificationByIdResponse>> getResourceSpecificationById(@PathVariable("id") String id,
                                                                                                          HttpServletRequest request){
        LOGGER.info("id={} | getResourceSpecificationById Request Started", id);
        ResourceSpecificationByIdResponse resourceSpecificationByIdResponse = service.getResourceSpecificationById(id);
        ResponseEntity<SuccessMessage<ResourceSpecificationByIdResponse>> response= responseUtils.wrapSuccess(resourceSpecificationByIdResponse, HttpStatus.OK);
        LOGGER.info("id={} | getResourceSpecificationById Request Completed", id);
        if (LOGGER.isDebugEnabled()) {
            LOGGER.debug("id={} | getResourceSpecificationById Request Completed",id);
        }
        return response;
    }
}
