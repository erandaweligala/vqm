package com.adl.et.telco.dte.epc.vqm.application.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public class ApiResponseException extends RuntimeException {

    private final HttpStatus status;
    private final String code;

    public ApiResponseException(String message, String code, HttpStatus status, Throwable cause) {
        super(message,cause);
        this.status = status;
        this.code = code;
    }
}
