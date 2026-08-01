package com.adl.et.telco.dte.epc.vqm.application.controller;

import com.adl.et.telco.dte.epc.vqm.application.transport.response.AttachOfferingResponse;
import com.adl.et.telco.dte.epc.vqm.application.transport.response.AttachOfferingResponseWrapper;
import com.adl.et.telco.dte.epc.vqm.application.transport.response.SuccessMessage;
import com.adl.et.telco.dte.epc.vqm.application.utils.ResponseUtils;
import com.adl.et.telco.dte.epc.vqm.domain.boundary.ProductOfferingPriceService;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.PricePlanInformationResponse;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.productofferingprice.PricePlanInfoResponseWrapper;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.util.List;


@RestController
@RequestMapping("${base-url.context}/")
public class ProductOfferingPriceController {
    private final ProductOfferingPriceService service;
    private final ResponseUtils responseUtils;

    private static final Logger LOGGER = LogManager.getLogger(ProductOfferingPriceController.class);
    public ProductOfferingPriceController(ProductOfferingPriceService service, ResponseUtils responseUtils) {
        this.service = service;
        this.responseUtils = responseUtils;
    }


    /**
     * Retrieves the price plan information for the given plan Name, plan ID, plan Type and tenant ID.
     *
     * @param planName the planName of the price plan to retrieve
     * @param request the HTTP servlet request containing the tenant ID header
     * @return a ResponseEntity containing a SuccessMessage with the retrieved PricePlanInfo and an HTTP status of OK
     */


    @GetMapping(value = "/searchPricePlan", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<SuccessMessage<PricePlanInfoResponseWrapper>> searchPricePlan(@RequestParam(required = false) String offset,
                                                                                        @RequestParam(required = false) String limit,
                                                                                        @RequestParam(required = false) String planName,
                                                                                        @RequestParam(required = false) String planId,
                                                                                        @RequestParam(required = false) String planType,
                                                                                        HttpServletRequest request){
        LOGGER.info("planName = {} | planId = {} | planType = {} Search Price Plan Request Started", planName, planId, planType);
        PricePlanInfoResponseWrapper pricePlanInfoName = service.searchPricePlan(offset, limit, planName,planId, planType);
        LOGGER.info("planName = {} | planId = {} | planType = {} Search Price Plan Request Completed", planName, planId, planType);
        return responseUtils.wrapSuccess(pricePlanInfoName, HttpStatus.OK);
    }


    /**
     * Retrieves the product specification for the given ID and tenant ID.
     *
     * @param request the HTTP servlet request
     * @param offset  the offset for pagination
     * @param limit   the limit for pagination
     * @return a ResponseEntity containing a SuccessMessage with the retrieved ProductSpecification and an HTTP status of OK
     */

    @GetMapping(value = "/getAttachOfferingList", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<SuccessMessage<AttachOfferingResponseWrapper>> getAttachOfferingListById(@RequestParam(required = false) String offset,
                                                                                               @RequestParam(required = false) String limit,
                                                                                               @RequestParam String planId,

                                                                                               HttpServletRequest request){

        List<AttachOfferingResponse> attachOfferingList = service.getAttachOfferingListById(offset,limit,planId);


        AttachOfferingResponseWrapper attachOfferingResponseWrapper = new AttachOfferingResponseWrapper();
        attachOfferingResponseWrapper.setAttachOfferingList(attachOfferingList);
        return  responseUtils.wrapSuccess(attachOfferingResponseWrapper, HttpStatus.OK);

    }



    /**
     * Retrieves the price plan information for the given product offering price ID .
     * @param id the ID of the product offering price that  retrieve the price plan info Id
     * @return a ResponseEntity containing a SuccessMessage with the retrieved PricePlanInfo, product offering price  and an HTTP status of OK
     */
    @GetMapping(value = "/getProductOfferingPrice/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<SuccessMessage<PricePlanInformationResponse>> getProductOfferingPriceById(@PathVariable String id) {



        PricePlanInformationResponse pricePlanInformationResponse = service.getProductOfferingPriceByIdResponse(id);


        return responseUtils.wrapSuccess(pricePlanInformationResponse, HttpStatus.OK);


    }


}
