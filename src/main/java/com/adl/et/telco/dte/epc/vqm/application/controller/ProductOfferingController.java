package com.adl.et.telco.dte.epc.vqm.application.controller;


import com.adl.et.telco.dte.epc.vqm.application.transport.response.SuccessMessage;
import com.adl.et.telco.dte.epc.vqm.application.utils.ResponseUtils;
import com.adl.et.telco.dte.epc.vqm.domain.boundary.ProductOfferingService;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.ProductOfferingWrapper;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.life_cycle_managment.ChangeHistoryResponse;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.po.ProductOfferingInfoByIdResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("${base-url.context}/")
public class ProductOfferingController extends BaseController {


    private final ProductOfferingService productOfferingService;

    private final ResponseUtils responseUtils;

    public ProductOfferingController(ProductOfferingService productOfferingService, ResponseUtils responseUtils) {
        this.productOfferingService = productOfferingService;
        this.responseUtils = responseUtils;
    }

    @GetMapping(value = "/productOfferingList", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<SuccessMessage<ProductOfferingWrapper>> getProductOfferingList(@RequestParam(required = false) String offset,
                                                                                         @RequestParam(required = false) String limit,
                                                                                         @RequestParam(required = false) String offeringId,
                                                                                         @RequestParam(required = false) String offeringName,
                                                                                         @RequestParam(required = false) String lifecycleStatus

            , HttpServletRequest request ) {


        ProductOfferingWrapper productOffering = productOfferingService.getProductOfferingList(offset, limit, offeringId,offeringName, lifecycleStatus);
        return  responseUtils.wrapSuccess(productOffering, HttpStatus.OK);

    }
    /**
     * Retrieves the product offering information for the given ID and tenant ID.
     *
     * @param id product offering ID
     * @return product offering information for the given ID
     */
    @GetMapping(value = "/productOffering/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<SuccessMessage<ProductOfferingInfoByIdResponse>> getProductOfferingById(@PathVariable String id,
                                                                                                  @RequestParam (required = false) String specId){

        ProductOfferingInfoByIdResponse productOfferingByIdResponse = productOfferingService.getProductOfferingById(id,specId);
        return responseUtils.wrapSuccess(productOfferingByIdResponse, HttpStatus.OK);
    }

    @GetMapping(value = "offering/getChangedHistory/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<SuccessMessage<ChangeHistoryResponse>> getChangeHistory(@PathVariable String id){

        ChangeHistoryResponse changeHistoryResponse = productOfferingService.getChangeHistoryResponseByOfferingId(id);
        return  responseUtils.wrapSuccess(changeHistoryResponse, HttpStatus.OK);
    }

}
