package com.adl.et.telco.dte.epc.vqm.application.controller;

import com.adl.et.telco.dte.epc.vqm.application.utils.DateTimeUtils;
import com.adl.et.telco.dte.epc.vqm.domain.boundary.ExportProductOfferingService;
import com.adl.et.telco.dte.plugin.logging.services.LoggingUtils;
import lombok.SneakyThrows;
import org.slf4j.Logger;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import static com.adl.et.telco.dte.epc.vqm.application.constant.AppConstants.ID;
import static com.adl.et.telco.dte.epc.vqm.application.constant.AppConstants.JSON;

@RestController
@RequestMapping("${base-url.context}")
public class ProductOfferingExportController {

    private final Logger logger = LoggingUtils.getLogger(ProductOfferingExportController.class);

    private final ExportProductOfferingService exportProductOfferingService;

    public ProductOfferingExportController(ExportProductOfferingService exportProductOfferingService) {
        this.exportProductOfferingService = exportProductOfferingService;
    }

    /**
     * export product offering data to json model
     *
     * @param offeringId the offeringId of product offering
     * @return success response
     */
    @SneakyThrows
    @GetMapping("/export/productOffering/{id}")
    public ResponseEntity<byte[]> exportProductOffering(@PathVariable(ID) String offeringId,
                                                          @RequestParam(value = "name", required = false) String name) {
        logger.info("Request started in exportProductOffering | offeringId={}", offeringId);
        byte[] jsonFile = exportProductOfferingService.exportProductOffering(offeringId, name);

        // Set the content type for the response
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        String fileName = DateTimeUtils.getTimestampToString() + "_" + offeringId + JSON;
        headers.setContentDispositionFormData("attachment", fileName);
        logger.info("Request completed in exportProductOffering | offeringId={}", offeringId);
        return ResponseEntity.ok()
                .headers(headers)
                .contentLength(jsonFile.length)
                .body(jsonFile);
    }
}
