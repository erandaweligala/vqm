package com.adl.et.telco.dte.epc.vqm.application.controller;

import com.adl.et.telco.dte.epc.vqm.application.transport.response.SuccessMessage;
import com.adl.et.telco.dte.epc.vqm.application.utils.ResponseUtils;
import com.adl.et.telco.dte.epc.vqm.domain.boundary.ProductSpecificationTemplatesService;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.getproducttemplates.GetProductSpecificationTemplatesResponse;
import com.adl.et.telco.dte.plugin.logging.services.LoggingUtils;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.SneakyThrows;
import org.slf4j.Logger;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("${base-url.context}")
public class ProductSpecificationTemplatesController {
    private final Logger logger = LoggingUtils.getLogger(ProductSpecificationTemplatesController.class);

    private final ObjectMapper objectMapper;

    private final ProductSpecificationTemplatesService productSpecificationTemplatesService;

    private final ResponseUtils responseUtils;

    public ProductSpecificationTemplatesController(ObjectMapper objectMapper, ProductSpecificationTemplatesService productSpecificationTemplatesService, ResponseUtils responseUtils) {
        this.objectMapper = objectMapper;
        this.productSpecificationTemplatesService = productSpecificationTemplatesService;
        this.responseUtils = responseUtils;
    }

    /**
     * Get the product specification templates
     *
     * @param fields fields required
     * @param isBundle Bundle presence
     * @param templateName Name of the template
     * @param id Required id
     * @return the list of product specification templates
     */
    @SneakyThrows
    @GetMapping(value = "getProductSpecifications")
    public ResponseEntity<SuccessMessage<GetProductSpecificationTemplatesResponse>> createProductSpecification(
            @RequestParam(value = "fields", required = false) String fields,
            @RequestParam(value = "isBundle", required = false) String isBundle,
            @RequestParam(value = "templateName", required = false) String templateName,
            @RequestParam(value = "id", required = false) String id,
            @RequestParam(value = "offset",required = false) String offset,
            @RequestParam(value = "limit",required = false) String limit) {

        logger.info("Request started in getProductTemplates");
        if (logger.isDebugEnabled()) {
            logger.debug("Request started in getProductTemplates | fields={},isBundle={},templateName={},id={}", fields,isBundle,templateName,id);
        }
        // call service layer
        GetProductSpecificationTemplatesResponse getProductTemplatesResponse = productSpecificationTemplatesService.getProductTemplates(fields, isBundle, templateName, id,offset,limit);
        logger.info("Request completed in getProductTemplates");
        if (logger.isDebugEnabled()) {
            logger.debug("Request completed in getProductTemplates | response={}", objectMapper.writeValueAsString(getProductTemplatesResponse));
        }
        return responseUtils.wrapSuccess(getProductTemplatesResponse, HttpStatus.OK);
    }

}
