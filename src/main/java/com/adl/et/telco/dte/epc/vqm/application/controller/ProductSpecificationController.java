package com.adl.et.telco.dte.epc.vqm.application.controller;

import com.adl.et.telco.dte.epc.vqm.application.constant.AppConstants;
import com.adl.et.telco.dte.epc.vqm.application.transport.response.SuccessMessage;
import com.adl.et.telco.dte.epc.vqm.application.utils.ResponseUtils;
import com.adl.et.telco.dte.epc.vqm.domain.boundary.ProductSpecificationService;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.ProductSpecification;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.productspec.ProductSpecificationResponse;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import javax.servlet.http.HttpServletRequest;


@RestController
@RequestMapping("${base-url.context}/")
public class ProductSpecificationController extends BaseController{
    private final ProductSpecificationService service;
    private final ResponseUtils responseUtils;
    private static final Logger logger = LogManager.getLogger(ProductSpecificationController.class);

    public ProductSpecificationController(ProductSpecificationService service, ResponseUtils responseUtils) {
        this.service = service;
        this.responseUtils = responseUtils;
    }

    /**
     * Retrieves the product specification for the given ID and tenant ID.
     *
     * @param id the ID of the product specification to retrieve
     * @param request the HTTP servlet request
     * @return a ResponseEntity containing a SuccessMessage with the retrieved ProductSpecification and an HTTP status of OK
     */
    @GetMapping(value = "/getProductSpecificationInfo/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<SuccessMessage<ProductSpecification>> getProductSpecificationById(@PathVariable String id,
                                                                                           HttpServletRequest request){
        String tenantId = request.getHeader(AppConstants.TENANT_ID);
        ProductSpecification productSpecification = service.getProductSpecificationById(id, tenantId);
        return responseUtils.wrapSuccess(productSpecification, HttpStatus.OK);
    }




    @GetMapping(value = "/getProductSpecificationById/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<SuccessMessage<ProductSpecificationResponse>> getProductSpecificationTemplateById(@PathVariable String id,
                                                                                                            HttpServletRequest request){
        logger.info("Request started in getProductSpecificationById");
        if (logger.isDebugEnabled()) {
            logger.debug("Request started in getProductSpecificationById | id={}", id);
        }
        ProductSpecificationResponse productSpecification = service.getProductSpecificationTemplateById(id);
        logger.info("Request completed in getProductSpecificationById");
        if (logger.isDebugEnabled()) {
            logger.debug("Request completed in getProductSpecificationById | response={}", productSpecification);
        }
        return responseUtils.wrapSuccess(productSpecification, HttpStatus.OK);
    }
}
