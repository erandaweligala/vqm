package com.adl.et.telco.dte.epc.vqm.application.controller;

import com.adl.et.telco.dte.epc.vqm.application.transport.response.SuccessMessage;
import com.adl.et.telco.dte.epc.vqm.application.utils.ResponseUtils;
import com.adl.et.telco.dte.epc.vqm.domain.boundary.ServiceCandidateService;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.service_candidate.ServiceCandidateByIdWrapper;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.service_candidate.ServiceCandidateData;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;

@RequestMapping("${base-url.context}/")
@RestController

public class ServiceCandidateController extends BaseController {

    private final ServiceCandidateService serviceCandidateService;
    private final ResponseUtils responseUtils;


    public ServiceCandidateController(ServiceCandidateService serviceCandidateService, ResponseUtils responseUtils) {
        this.serviceCandidateService = serviceCandidateService;
        this.responseUtils = responseUtils;
    }
    /**
     *
     * @param offset for pagination
     * @param limit for pagination
     * @param fields for segregation
     * @param request the HTTP servlet request
     * @param specName of the candidate
     * @param specId of the candidate
     * @return a ResponseEntity containing a SuccessMessage with the retrieved ServiceCandidateList and an HTTP status of OK
     */
    @GetMapping(value="getServiceCandidateData",produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<SuccessMessage<ServiceCandidateData>> getServiceCandidateData(@RequestParam(required = false) String offset,
                                                                                        @RequestParam(required = false) String limit,
                                                                                        @RequestParam(required = false) String fields,
                                                                                        @RequestParam(required = false) String specName,
                                                                                        @RequestParam (required = false) String specId, HttpServletRequest request) {
        ServiceCandidateData serviceCandidateData=serviceCandidateService.getServiceCandidatesList(offset, limit,specName, specId,fields);
        return responseUtils.wrapSuccess(serviceCandidateData, HttpStatus.OK);

    }

    @GetMapping(value = "getServiceCandidate/{id}",produces=MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<SuccessMessage<ServiceCandidateByIdWrapper>> getServiceCandidateById(@PathVariable String id,HttpServletRequest request){
        ServiceCandidateByIdWrapper serviceCandidateByIdWrapper= serviceCandidateService.getServiceCandidateById(id);
        return responseUtils.wrapSuccess(serviceCandidateByIdWrapper, HttpStatus.OK);

    }




}
