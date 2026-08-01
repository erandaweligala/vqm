package com.adl.et.telco.dte.epc.vqm.application.controller;

import com.adl.et.telco.dte.epc.vqm.application.transport.response.*;
import com.adl.et.telco.dte.epc.vqm.domain.boundary.MetaDataService;
import com.adl.et.telco.dte.epc.vqm.domain.boundary.ProductOfferingPriceService;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.PricePlanInfo;
import com.adl.et.telco.dte.plugin.logging.services.LoggingUtils;
import com.adl.et.telco.dte.epc.vqm.application.utils.ResponseUtils;
import com.adl.et.telco.dte.epc.vqm.domain.boundary.PricePlanTemplateService;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.priceplantemplate.PLATemplateResponse;
import org.slf4j.Logger;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import javax.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("${base-url.context}/PLATemplates")
public class PricePlanTemplateController {
    private final ResponseUtils responseUtils;
    private final PricePlanTemplateService service;

    private final MetaDataService metaDataService;

    private final ProductOfferingPriceService productOfferingPriceService;
    private final Logger logger = LoggingUtils.getLogger(PricePlanTemplateController.class);

    public PricePlanTemplateController(ResponseUtils responseUtils, PricePlanTemplateService service, MetaDataService metaDataService, ProductOfferingPriceService productOfferingPriceService) {
        this.responseUtils = responseUtils;
        this.service = service;
        this.metaDataService = metaDataService;
        this.productOfferingPriceService = productOfferingPriceService;
    }

    /**
     * Retrieves the price plan information for the given ID.
     *
     * @param id the ID of the price plan to retrieve

     * @return a ResponseEntity containing a SuccessMessage with the retrieved PricePlanInfo and an HTTP status of OK
     */

    @GetMapping(value = "/getPLATemplateById/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<SuccessMessage<PLATemplateResponse>> getPLATemplateById(@PathVariable String id){

        logger.info("id={} getPLATemplateById Request Started", id);
        PLATemplateResponse pLATemplateResponse = service.getPLATemplateById(id);

        PLATemplateWrapper pLATemplateWrapper = new PLATemplateWrapper();
        pLATemplateWrapper.setPricePlanTemplateInfo(pLATemplateResponse);

        ResponseEntity<SuccessMessage<PLATemplateResponse>> response= responseUtils.wrapSuccess(pLATemplateResponse, HttpStatus.OK);
        logger.info("id={} getPLATemplateById Request Completed", id);
        if (logger.isDebugEnabled()) {
            logger.debug("id={} getPLATemplateById Request Completed",id);
        }
        return response;
    }

    /**
     * Retrieves the price plan metadata with pagination and query parameters
     *
     * @param offset  The offset for pagination
     * @param limit   The limit for pagination
     * @param request The HttpServletRequest containing the request information
     * @return A ResponseEntity containing the price plan metadata wrapped in a SuccessMessage
     */

    @GetMapping(value = "/getPLAList", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<SuccessMessage<PLAListWrapper>> getPLAList(@RequestParam(required = false) String offset,
                                                                     @RequestParam(required = false) String limit,
                                                                     @RequestParam(required = false)  String planType,
                                                                     @RequestParam(required = false) String name,
                                                                     @RequestParam(required = false) String id,
                                                                     HttpServletRequest request){

        logger.info("id={} | name={} | priceType={} getPLAList Request Started", id, name, planType);

        PLAListResponse pLAListResponse = service.getPLAList(id, planType, name , offset, limit);

        PLAListWrapper pLAListWrapper = new PLAListWrapper();
        pLAListWrapper.setPlaTemplate(pLAListResponse);

        ResponseEntity<SuccessMessage<PLAListWrapper>> response= responseUtils.wrapSuccess(pLAListWrapper, HttpStatus.OK);
        logger.info("id={} | name={} | priceType={} getPLAList Request Completed", id, name, planType);
        if (logger.isDebugEnabled()) {
            logger.debug("id={} | name={} | priceType={} getPLAList Request Completed",id, name, planType);
        }
        return response;
    }



    /**
     * Retrieves the price plan information for the given ID and tenant ID.
     *
     * @param id the ID of the price plan to retrieve

     * @return a ResponseEntity containing a SuccessMessage with the retrieved PricePlanInfo and an HTTP status of OK
     */
    @GetMapping(value = "/getPricePlanTemplateInfo/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<SuccessMessage<PricePlanTemplateWrapper>> getPricePlanInfoById(@PathVariable String id) {
        PricePlanInfo pricePlanInfo = productOfferingPriceService.getPLAById(id);
        PricePlanTemplateWrapper pricePlanTemplateWrapper = new PricePlanTemplateWrapper();
        pricePlanTemplateWrapper.setPricePlanInformation(pricePlanInfo);
        return responseUtils.wrapSuccess(pricePlanTemplateWrapper, HttpStatus.OK);
    }


    /**
     * Retrieves the price plan metadata with pagination and query parameters
     *
     * @param offset  The offset for pagination
     * @param limit   The limit for pagination
     * @param request The HttpServletRequest containing the request information
     * @return A ResponseEntity containing the price plan metadata wrapped in a SuccessMessage
     */
    @GetMapping(value = "/rateTypes", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<SuccessMessage<RateTypeMetaDataWrapper>> getRateTypes(@RequestParam(required = false) String offset,
                                                                                @RequestParam(required = false) String limit,
                                                                                @RequestParam String priceType,
                                                                                HttpServletRequest request) {

        RateTypeResponse rateType = metaDataService.getRateType(offset, limit, priceType);
        RateTypeMetaDataWrapper rateTypeMetaDataWrapper = new RateTypeMetaDataWrapper();
        rateTypeMetaDataWrapper.setRateType(rateType);
        return responseUtils.wrapSuccess(rateTypeMetaDataWrapper, HttpStatus.OK);
    }




}
