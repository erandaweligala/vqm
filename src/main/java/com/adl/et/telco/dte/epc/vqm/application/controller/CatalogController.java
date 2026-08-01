package com.adl.et.telco.dte.epc.vqm.application.controller;

import com.adl.et.telco.dte.epc.vqm.application.transport.response.CatalogInfoResponse;
import com.adl.et.telco.dte.epc.vqm.application.transport.response.CatalogInfoResponseWrapper;
import com.adl.et.telco.dte.epc.vqm.application.transport.response.SuccessMessage;
import com.adl.et.telco.dte.epc.vqm.application.utils.ResponseUtils;
import com.adl.et.telco.dte.epc.vqm.domain.boundary.MetaDataService;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.CatalogInfoWrapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import javax.servlet.http.HttpServletRequest;
import java.util.List;

@RestController
@RequestMapping("${base-url.context}/")
public class CatalogController extends BaseController{
    private final MetaDataService service;
    private final ResponseUtils responseUtils;

    public CatalogController(MetaDataService service, ResponseUtils responseUtils) {
        this.service = service;
        this.responseUtils = responseUtils;
    }

    /**
     * Retrieves the catalog Info
     * @param id
     * @param limit
     * @param offset
     * @param request the HTTP servlet request
     * @return a ResponseEntity containing a SuccessMessage with the retrieved catalogInfo and an HTTP status of OK
     */

    @GetMapping(value = "/getCatalogInfo", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<SuccessMessage<CatalogInfoWrapper>> getCatalogInfoById(@RequestParam(required = false) String offset,
                                                                                         @RequestParam(required = false) String limit,
                                                                                         @RequestParam(required = false) String id,
                                                                                         HttpServletRequest request){

        CatalogInfoWrapper catalogInfoWrapper = service.getCatalogInfoById(offset,limit,id);
        return  responseUtils.wrapSuccess(catalogInfoWrapper, HttpStatus.OK);

    }
    }
