package com.adl.et.telco.dte.epc.vqm.external.webclient.utils;

import lombok.Data;

@Data
public class SuccessResponse<T> {

    private String code;
    private String message;
    private String totalCount;
    private T data;
}
