package com.adl.et.telco.dte.epc.vqm.external.webclient.utils;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;

@Getter
@Setter
@ToString
public class HttpResponse<T> {

    private T body;
    private HttpStatus status;
    private HttpHeaders headers;


}