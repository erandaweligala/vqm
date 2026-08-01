package com.adl.et.telco.dte.epc.vqm.application.controller;

import com.adl.et.telco.dte.epc.vqm.application.transport.response.ServiceSpecificationResponseWrapper;
import com.adl.et.telco.dte.epc.vqm.application.transport.response.SuccessMessage;
import com.adl.et.telco.dte.epc.vqm.application.utils.ResponseUtils;
import com.adl.et.telco.dte.epc.vqm.domain.boundary.ServiceSpecificationService;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.servicespecification.ServiceSpecificationByIdWrapper;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.servicespecification.ServiceSpecificationDto;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.servicespecification.ServiceSpecificationsResponseWrapper;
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
public class ServiceSpecificationController {

    private final ServiceSpecificationService service;

    private final ResponseUtils responseUtils;

    private static final Logger LOGGER = LogManager.getLogger(ServiceSpecificationController.class);

    public ServiceSpecificationController(ServiceSpecificationService service, ResponseUtils responseUtils) {
        this.service = service;
        this.responseUtils = responseUtils;
    }

    /**
     * Retrieves the service specification.
     *
     * @param offset  for pagination
     * @param limit   for pagination
     * @param fields  for segregation
     * @param request the HTTP servlet request
     * @return a ResponseEntity containing a SuccessMessage with the retrieved ServiceSpecification and an HTTP status of OK
     */

    @GetMapping(value = "/getServiceSpecificationInfo", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<SuccessMessage<ServiceSpecificationResponseWrapper>> getServiceSpecification(@RequestParam(required = false) String offset,
                                                                                                       @RequestParam(required = false) String limit,
                                                                                                       @RequestParam(required = false) String fields,
                                                                                                       HttpServletRequest request) {
        LOGGER.info("offset={} | limit={} | fields={} getServiceSpecification Request Started", offset, limit, fields);
        List<ServiceSpecificationDto> serviceSpecification = service.getServiceSpecification(offset, limit, fields);
        ServiceSpecificationResponseWrapper serviceSpecificationWrapper = new ServiceSpecificationResponseWrapper();
        serviceSpecificationWrapper.setServiceSpecification(serviceSpecification);
        ResponseEntity<SuccessMessage<ServiceSpecificationResponseWrapper>> response = responseUtils.wrapSuccess(serviceSpecificationWrapper, HttpStatus.OK);
        LOGGER.info("offset={} | limit={} | fields={} getServiceSpecification Request Completed", offset, limit, fields);
        if (LOGGER.isDebugEnabled()) {
            LOGGER.debug("offset={} | limit={} | fields={} getServiceSpecification Request Completed", offset, limit, fields);
        }
        return response;
    }


    @GetMapping(value = "serviceCatalog/getServiceSpecifications", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<SuccessMessage<ServiceSpecificationsResponseWrapper>> getServiceSpecifications(@RequestParam(required = false) String offset,
                                                                                                         @RequestParam(required = false) String limit,
                                                                                                         @RequestParam(required = false) String name,
                                                                                                         @RequestParam(required = false) String id,
                                                                                                         @RequestParam(required = false) String fields,
                                                                                                         HttpServletRequest request) {
        LOGGER.info("offset={} | limit={} | name={} | id={} | fields={}  getServiceSpecification Request Started", offset, limit, name, id, fields);
        ServiceSpecificationsResponseWrapper serviceSpecifications = service.getServiceSpecifications(offset, limit, name, id, fields);

        ResponseEntity<SuccessMessage<ServiceSpecificationsResponseWrapper>> response = responseUtils.wrapSuccess(serviceSpecifications, HttpStatus.OK);
        LOGGER.info("offset={} | limit={} | fields={} getServiceSpecifications Request Completed", offset, limit, fields);
        if (LOGGER.isDebugEnabled()) {
            LOGGER.debug("offset={} | limit={} | fields={} getServiceSpecifications Request Completed", offset, limit, fields);
        }
        return response;
    }


    @GetMapping(value = "serviceCatalog/getServiceSpecificationsById", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<SuccessMessage<ServiceSpecificationByIdWrapper>> getServiceSpecificationsById(@RequestParam(required = false) String offset,
                                                                                                        @RequestParam(required = false) String limit,
                                                                                                        @RequestParam(required = false) String name,
                                                                                                        @RequestParam(required = false) String id,
                                                                                                        @RequestParam(required = false) String fields,
                                                                                                        HttpServletRequest request) {
        LOGGER.info("offset={} | limit={} | name={} | id={} | fields={}  getServiceSpecificationsById Request Started", offset, limit, name, id, fields);
        ServiceSpecificationByIdWrapper serviceSpecifications = service.getServiceSpecificationsById(offset, limit, name, id, fields);

        ResponseEntity<SuccessMessage<ServiceSpecificationByIdWrapper>> response = responseUtils.wrapSuccess(serviceSpecifications, HttpStatus.OK);
        LOGGER.info("offset={} | limit={} | fields={} getServiceSpecificationsById Request Completed", offset, limit, fields);
        if (LOGGER.isDebugEnabled()) {
            LOGGER.debug("offset={} | limit={} | fields={} getServiceSpecificationsById Request Completed", offset, limit, fields);
        }
        return response;
    }


}
