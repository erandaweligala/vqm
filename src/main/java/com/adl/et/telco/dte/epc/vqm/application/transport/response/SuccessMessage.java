package com.adl.et.telco.dte.epc.vqm.application.transport.response;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@Builder
public class SuccessMessage<T>{
    private String code;
    private String message;
    private String timestamp;
    private String traceId;
    private T data;
}

