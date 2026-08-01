package com.adl.et.telco.dte.epc.vqm.application.utils;

import com.adl.et.telco.dte.epc.vqm.application.transport.response.ErrorMessage;
import com.adl.et.telco.dte.epc.vqm.application.transport.response.SuccessMessage;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

import javax.servlet.http.HttpServletRequest;
import java.util.Collections;
import java.util.Date;


@Component
public class ResponseUtils {
    private static final String SUCCESS_MESSAGE = "success";
    private static final String SUCCESS = "0000";
    private static final String ERROR = "error";

    private final HttpServletRequest servletRequest;

    public ResponseUtils(HttpServletRequest servletRequest) {
        this.servletRequest = servletRequest;
    }

    public <T> ResponseEntity<SuccessMessage<T>> wrapSuccess(T value, HttpStatus httpStatus) {
        SuccessMessage.SuccessMessageBuilder<T> builder = SuccessMessage.builder();
        SuccessMessage<T> successMessage = builder
                .code(SUCCESS)
                .data(value)
                .traceId(servletRequest.getHeader("traceId"))
                .message(SUCCESS_MESSAGE)
                .timestamp(DateTimeUtils.format(new Date()))
                .build();
        return ResponseEntity.status(httpStatus).body(successMessage);
    }


    /**
     * wrap error message
     *
     * @param value
     * @param type
     * @param globalMessage
     * @param httpStatus
     * @return @{@link ResponseEntity<ErrorMessage>}
     */
    public ResponseEntity<ErrorMessage> wrapErrors(Object value, String type, String globalMessage, String errorCode,
                                                   HttpStatus httpStatus) {
        ErrorMessage errorMessage = ErrorMessage
                .builder()
                .code(errorCode)
                .type(type)
                .message(globalMessage)
                .traceId(servletRequest.getHeader("traceId"))
                .data(Collections.singletonMap(ERROR, value))
                .timestamp(DateTimeUtils.format(new Date()))
                .build();
        return new ResponseEntity<>(errorMessage, httpStatus);
    }

    public ResponseEntity<SuccessMessage<byte[]>> wrapSuccessForDownloadFile(byte[] value) {
        SuccessMessage.SuccessMessageBuilder<byte[]> builder = SuccessMessage.builder();
        SuccessMessage<byte[]> successMessage = builder
                .code(SUCCESS)
                .data(value)
                .message(SUCCESS_MESSAGE)
                .timestamp(DateTimeUtils.format(new Date()))
                .build();
        // Set the content type for the response
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setContentDispositionFormData("attachment", "data.json");
        return ResponseEntity.ok()
                .headers(headers)
                .contentLength(value.length)
                .body(successMessage);
    }
}
