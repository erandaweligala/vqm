/**
 * Copyrights 2020 Axiata Digital Labs Pvt Ltd.
 * All Rights Reserved.
 *
 * These material are unpublished, proprietary, confidential source
 * code of Axiata Digital Labs Pvt Ltd (ADL) and constitute a TRADE
 * SECRET of ADL.
 *
 * ADL retains all title to and intellectual property rights in these
 * materials.
 *
 */
package com.adl.et.telco.dte.epc.vqm.application.exception.type;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

/**
 * Root of the application's own error hierarchy.
 *
 * <p>Unchecked so that a service can report a domain failure without every interface between it and the
 * controller having to declare the exception — the alternative was smuggling a checked exception past the
 * compiler with {@code @SneakyThrows}, which hid the failure from readers of the signature. Handled centrally
 * by {@code GlobalExceptionHandler}, which maps it to the {@link ResponseStatus} declared on the concrete
 * subclass.</p>
 */
@ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
public class BaseException extends RuntimeException {
    private String code;

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public BaseException(String message) {

        super(message);
    }

    public BaseException(String message, String code) {

        super(message);
        this.code = code;
    }
}
