package com.adl.et.telco.dte.epc.vqm.application.controller;

import com.adl.et.telco.dte.epc.vqm.application.transport.response.CheckUniqueNameWrapper;
import com.adl.et.telco.dte.epc.vqm.application.transport.response.SuccessMessage;
import com.adl.et.telco.dte.epc.vqm.application.utils.ResponseUtils;
import com.adl.et.telco.dte.epc.vqm.domain.boundary.CheckUniqueNameService;
import com.adl.et.telco.dte.plugin.logging.services.LoggingUtils;
import org.slf4j.Logger;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("${base-url.context}")
public class CheckUniqueNameController {

    private final Logger logger = LoggingUtils.getLogger(CheckUniqueNameController.class);

    private final ResponseUtils responseUtils;

    private final CheckUniqueNameService checkUniqueNameService;

    public CheckUniqueNameController(ResponseUtils responseUtils, CheckUniqueNameService checkUniqueNameService) {
        this.responseUtils = responseUtils;
        this.checkUniqueNameService = checkUniqueNameService;
    }

    /**
     * checkUniqueName
     *
     * @param name name
     * @param type type
     * @return CheckUniqueNameWrapper
     */
    @GetMapping(value = "/getExistByName")
    public ResponseEntity<SuccessMessage<CheckUniqueNameWrapper>> checkUniqueName(@RequestParam("name") String name,
                                                                                  @RequestParam("type") String type) {
        logger.info("Request started in checkUniqueName | name={} | type={}", name, type);
        // call service
        CheckUniqueNameWrapper checkUniqueNameWrapper = checkUniqueNameService.checkUniqueName(name, type);
        // return response
        logger.info("Request completed in checkUniqueName | name={} | type={}", name, type);
        return responseUtils.wrapSuccess(checkUniqueNameWrapper, HttpStatus.OK);
    }


    @GetMapping(value = "/getExistByName/update")
    public ResponseEntity<SuccessMessage<CheckUniqueNameWrapper>> checkUniqueNameUpdate(@RequestParam("id") String id,
                                                                                    @RequestParam("name") String name,
                                                                                  @RequestParam("type") String type) {
        logger.info("Request started in checkUniqueName | name={} | type={}", name, type);
        // call service
        CheckUniqueNameWrapper checkUniqueNameWrapper = checkUniqueNameService.checkUniqueNameUpdate(id,name, type);
        // return response
        logger.info("Request completed in checkUniqueName | name={} | type={}", name, type);
        return responseUtils.wrapSuccess(checkUniqueNameWrapper, HttpStatus.OK);
    }
}
