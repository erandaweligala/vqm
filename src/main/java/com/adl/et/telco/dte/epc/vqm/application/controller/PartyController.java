package com.adl.et.telco.dte.epc.vqm.application.controller;

import com.adl.et.telco.dte.epc.vqm.application.transport.response.RelatedPartyResponseWrapper;
import com.adl.et.telco.dte.epc.vqm.application.transport.response.SuccessMessage;
import com.adl.et.telco.dte.epc.vqm.application.utils.ResponseUtils;
import com.adl.et.telco.dte.epc.vqm.domain.boundary.PartyService;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("${base-url.context}/")
public class PartyController {

    private final PartyService service;
    private final ResponseUtils responseUtils;
    private static final Logger LOGGER = LogManager.getLogger(PartyController.class);

    public PartyController(PartyService service, ResponseUtils responseUtils) {
        this.service = service;
        this.responseUtils = responseUtils;
    }

    /**
     * Retrieves the relatedParty metaData.
     *
     * @param offset  for pagination
     * @param limit   for pagination
     * @return a ResponseEntity containing a SuccessMessage with the retrieved RelatedPartyMetaData and an HTTP status of OK
     */

    @GetMapping(value = "/getRelatedParty", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<SuccessMessage<RelatedPartyResponseWrapper>> getRelatedPartyMetaData(@RequestParam(required = false) String offset,
                                                                                               @RequestParam(required = false) String limit,
                                                                                               @RequestParam(required = false, name = "relatedPartyName") String name) {
        LOGGER.info("offset={} | limit={} getRelatedPartyMetaData Request Started", offset, limit);
        RelatedPartyResponseWrapper relatedPartyResponseWrapper = service.getRelatedPartyMetaData(offset, limit,name);
        ResponseEntity<SuccessMessage<RelatedPartyResponseWrapper>> response = responseUtils.wrapSuccess(relatedPartyResponseWrapper, HttpStatus.OK);
        LOGGER.info("offset={} | limit={} getRelatedPartyMetaData Request Completed", offset, limit);
        if (LOGGER.isDebugEnabled()) {
            LOGGER.debug("offset={} | limit={} getRelatedPartyMetaData Request Completed", offset, limit);
        }
        return response;
    }
}
