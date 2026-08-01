package com.adl.et.telco.dte.epc.vqm.application.transport.response;


import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@Builder
public class ErrorMessage {
    private String message;
    private String code;
    private String type;
    private String traceId;
    private String timestamp;
    private Object data;

}
