package com.adl.et.telco.dte.epc.vqm.application.controller;

import com.adl.et.telco.dte.epc.vqm.application.transport.response.SuccessMessage;
import com.adl.et.telco.dte.epc.vqm.application.utils.ResponseUtils;
import com.adl.et.telco.dte.epc.vqm.domain.boundary.GetValueTypesInterface;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.ProductSpecCharacteristicValue;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.schema.CharacteristicsValueWrapper;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.schema.ValueTypeWrapper;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("${base-url.context}/")
public class ValueTypesController extends BaseController {

    private final GetValueTypesInterface getValueTypesInterface;

    private final ResponseUtils responseUtils;

    private static final Logger LOGGER = LogManager.getLogger(ValueTypesController.class);

    public ValueTypesController(GetValueTypesInterface getValueTypesInterface, ResponseUtils responseUtils) {
        this.getValueTypesInterface = getValueTypesInterface;
        this.responseUtils = responseUtils;
    }

    @GetMapping(value = "/schema/value-type", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<SuccessMessage<ValueTypeWrapper>> getValueTypes(@RequestHeader HttpHeaders httpHeader,
                                                                          @RequestParam(required = false) String schemaType,
                                                                          HttpServletRequest request) {

        LOGGER.info("Request started in getValueTypes | httpHeader={} | request={}", httpHeader, request);

        List<Map<String, Object>> valueTypes = getValueTypesInterface.getValueTypes(schemaType);
        ValueTypeWrapper valueTypeWrapper = new ValueTypeWrapper();
        valueTypeWrapper.setValueTypes(valueTypes);

        return responseUtils.wrapSuccess(valueTypeWrapper, HttpStatus.OK);
    }

    @GetMapping(value = "/schema/getValueTypeByName", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<SuccessMessage<CharacteristicsValueWrapper>> getValueTypeByName(@RequestHeader HttpHeaders httpHeader,
                                                                                          @RequestParam(required = false) String valueType,
                                                                                          HttpServletRequest request) {

        LOGGER.info("Request started in getValueTypeByName | httpHeader={} | request={}", httpHeader, request);
        // call service
        List<ProductSpecCharacteristicValue> valueTypes = getValueTypesInterface.getSchemaValuesFromObjectType(valueType);
        // create response
        CharacteristicsValueWrapper characteristicsValueWrapper = new CharacteristicsValueWrapper();
        characteristicsValueWrapper.setProductSpecCharacteristicValue(valueTypes);
        // return response
        LOGGER.info("Request completed in getValueTypeByName | httpHeader={} | request={}", httpHeader, request);
        return responseUtils.wrapSuccess(characteristicsValueWrapper, HttpStatus.OK);
    }
}
