package com.adl.et.telco.dte.epc.vqm.application.exception;



import lombok.Getter;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@Getter
@ResponseStatus(HttpStatus.UNPROCESSABLE_ENTITY)
public class ClientException extends RuntimeException{

    private final transient ErrorField errors;
    private final HttpStatus status;
    private final String message;
    private final String code;
    private final String type;

    public <T> ClientException(String message, String code, String type, ErrorField errors, HttpStatus status, Throwable t) {
        super(t);
        this.errors = errors;
        this.status = status;
        this.message = message;
        this.code = code;
        this.type = type;
    }
    /**
     * Client Exception
     *
     * @param message   Message
     * @param code      Code
     * @param errors    Errors
     * @param status    Status
     * @param <T>       Target Type
     */
    public <T> ClientException(String message, String type, String code, ErrorField errors, HttpStatus status) {
        this.errors = errors;
        this.status = status;
        this.message = message;
        this.code = code;
        this.type = type;
    }
}
