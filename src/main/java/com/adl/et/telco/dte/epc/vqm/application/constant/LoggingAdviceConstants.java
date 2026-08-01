package com.adl.et.telco.dte.epc.vqm.application.constant;

public class LoggingAdviceConstants {
    public static final String API_NAME = "API-Name";
    public static final String CLASS_NAME = "Class-Name";
    public static final String METHOD_NAME = "Method-Name";
    public static final String PACKAGE_ROOT = "com.adl.et.telco.crm.securerequesthandler";
    public static final String REQUEST_INITIATED = "VQM_REQUEST_INITIATED|REQUEST_METHOD : {}|REQUEST_URI : {}";
    public static final String FULL_REQUEST = "VQM_FULL_REQUEST|CONTROLLER_REQUEST : {}";
    public static final String FULL_RESPONSE = "VQM_FULL_RESPONSE|CONTROLLER_RESPONSE : {}";
    public static final String REQUEST_TERMINATED = "VQM_REQUEST_TERMINATED|RESPONSE_MESSAGE : {}|RESPONSE_CODE : {}|HTTP_STATUS : {}|{} ms";
    public static final String EXCEPTION_REQUEST_TERMINATED = "VQM_EXCEPTION|REQUEST_TERMINATED|TRACE_ID : {}|ERROR_MESSAGE : {}|ERROR_REASON : {}|ERROR_CODE : {}|HTTP_STATUS : {}|ERROR_STACKTRACE : {}|{} ms";
    public static final String EXCEPTION_STACKTRACE = "VQM_EXCEPTION|STACKTRACE : {}";
    public static final String SERVICE_INITIATED = "VQM_SERVICE_INITIATED|REQUEST_ARGS : {}";
    public static final String SERVICE_TERMINATED = "VQM_SERVICE_TERMINATED|RESPONSE_BODY : {}|{} ms";
    public static final String SERVICE_TERMINATED_INFO = "VQM_SERVICE_TERMINATED|{} ms";
    public static final String EXCEPTION_SERVICE_TERMINATED = "VQM_EXCEPTION|SERVICE_TERMINATED|TRACE_ID : {}|ERROR_MESSAGE : {}|ERROR_REASON : {}|ERROR_CODE : {}|HTTP_STATUS : {}|{} ms";
    public static final String HTTP_CLIENT_INITIATED = "VQM_HTTP_CLIENT_INITIATED|REQUEST_ARGS : {}";
    public static final String HTTP_CLIENT_TERMINATED = "VQM_HTTP_CLIENT_TERMINATED|RESPONSE_BODY : {}|{} ms";
    public static final String HTTP_CLIENT_TERMINATED_INFO = "VQM_HTTP_CLIENT_TERMINATED|{} ms";
    public static final String EXCEPTION_HTTP_CLIENT_TERMINATED = "VQM_EXCEPTION|HTTP_CLIENT_TERMINATED|TRACE_ID : {}|ERROR_MESSAGE : {}|ERROR_REASON : {}|ERROR_CODE : {}|HTTP_STATUS : {}|{} ms";
    private LoggingAdviceConstants() {

    }
}
