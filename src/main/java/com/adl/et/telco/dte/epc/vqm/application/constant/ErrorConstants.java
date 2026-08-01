package com.adl.et.telco.dte.epc.vqm.application.constant;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class ErrorConstants {
    /* Error Messages */
    public static final String NULL_POINT_ERROR_MESSAGE = "Null Pointer Exception Occurred";
    public static final String GLOBAL_ERROR_MESSAGE = "Global Exception Occurred";
    public static final String JDBC_CONNECTION_ERROR_MESSAGE = "JDBC Connection Exception Occurred";
    public static final String SQL_EXCEPTION_ERROR_MESSAGE = "Database error";
    public static final String NO_HANDLER_EXCEPTION_ERROR_MESSAGE = "Invalid URL";
    public static final String METHOD_NOT_ALLOWED_ERROR_MESSAGE = "Method Not Allowed";
    public static final String VALIDATION_FAILURE_MESSAGE = "Validation failure(s)";
    public static final String DATA_TYPE_MISMATCH_MESSAGE = "Data type mismatch";
    public static final String MISSING_REQUEST_HEADER_MESSAGE = "Missing request header";
    public static final String MESSAGE_NOT_READABLE_MESSAGE = "Http message not readable";
    public static final String THREAD_ERROR_MESSAGE = "Thread error occurred";
    public static final String SYSTEM_ERROR_MESSAGE = "System error occurred";
    public static final String DB_ERROR_MESSAGE = "Database error";
    public static final String DATA_INTEGRITY_VIOLATION_MESSAGE = "Data Integrity Violation";
    public static final String TIMEOUT_EXCEPTION_MESSAGE = "TimeoutException Occurred In Async Executor";
    public static final String INTERRUPTED_EXCEPTION_MESSAGE = "InterruptedException Occurred In Async Executor";
    public static final String CANCELLATION_EXCEPTION_MESSAGE = "CancellationException Occurred In Async Executor";
    public static final String EXECUTION_ERROR_MESSAGE = "Execution error";
    public static final String REQUEST_BODY_MISSING_MSG = "Required request body is missing";
    public static final String JSON_PARSE_ERROR_MSG = "JSON parse error,";
    public static final String MEDIA_TYPE_NOT_SUPPORTED_MSG = "Media type is not supported";
    public static final String ERROR_GETTING_CATEGORY = "Error getting category";
    public static final String ERROR_GETTING_PRODUCT_TEMPLATES = "Error getting product templates";
    public static final String ERROR_GETTING_PRODUCT_OFFERING_PRICE = "Error getting product offering price";
    public static final String ERROR_GETTING_SERVICE_CANDIDATE = "Error getting service candidate";
    public static final String ERROR_GETTING_RESOURCE_CANDIDATE = "Error getting resource candidate";
    public static final String ERROR_GETTING_SERVICE_CANDIDATE_BY_ID = "Error getting resource candidate by id";
    public static final String ERROR_GETTING_PRICING_LOGIC_ALGORITHM = "Error getting pricing logic algorithm";

    public static final String ERROR_GETTING_FEDERATION_WORKFLOW = "Error getting federation WorkFlow";
    public static final String ERROR_GETTING_PRODUCT_SPECIFICATION = "Error getting product Specification";
    public static final String ERROR_GETTING_RESOURCE_CANDIDATE_BY_INFO = "Error getting resource candidate by info";
    public static final String ERROR_GETTING_RESOURCE_SPECIFICATION = "Error getting resource Specification";
    public static final String ERROR_GETTING_RESOURCE_SPECIFICATION_BY_ID = "Error getting resource Specification by id";
    public static final String ERROR_GETTING_RELATED_PARTY = "Error getting related party metadata";
    public static final String ERROR_GETTING_PRODUCT_OFFERING_PRICE_BY_ID = "Error getting product offering price by id";
    public static final String ERROR_GETTING_PRODUCT_OFFERING_LIST = "Error getting product offering list";
    public static final String ERROR_GETTING_ATTACH_OFFERING_LIST = "Error getting attach offering list";
    public static final String ERROR_GETTING_CATALOG_INFO = "Error getting catalog info";
    public static final String ERROR_GETTING_PRODUCT_OFFERING_BY_ID = "Error getting product offering by id";
    public static final String ERROR_GETTING_PRODUCT_OFFERING = "Error getting product offering";
    public static final String ERROR_GETTING_PRODUCT_OFFERING_PRICE_PLAN = "Error getting product offering price plan";
    public static final String ERROR_GETTING_SERVICE_CANDIDATE_LIST = "Error getting service candidate list";
    public static final String ERROR_GETTING_CHANNEL = "Error getting channel";
    public static final String ERROR_GETTING_PLACE = "Error getting place";
    public static final String ERROR_GETTING_MARKET_SEGMENT = "Error getting market segment";
    public static final String SERVICE_SPECIFICATION_NOT_FOUND = "Service Specification Not Found";
    public static final String SERVICE_CANDIDATE_NOT_FOUND_MESSAGE = "Service Candidate Not Found";
    public static final String ERROR_GETTING_VALUE_TYPES = "Error getting value types";


    /* Error Types */
    public static final String GLOBAL_ERROR_TYPE = "Global";
    public static final String VALIDATION_ERROR_TYPE = "Validation";
    public static final String SYSTEM_ERROR_TYPE = "System";
    public static final String DB_ERROR_TYPE = "DB";
    public static final String EXECUTION_ERROR_TYPE = "Execution";
    public static final String METHOD_NOT_ALLOWED_ERROR_TYPE = "Not Allowed";
    public static final String ADAPTER_API_CALL_FAILED = "ADAPTER API CALL FAILED";

    public static final String WORKFLOW_ENGINE_CALL_FAILED ="WORKFLOW ENGINE CALL FAILED";

    /* Error Codes */
    public static final String COMMON_API_RESPONSE_EXCEPTION_CODE = "2001";
    public static final String VALIDATION_ERROR_CODE = "0001";
    public static final String NULL_POINT_ERROR_CODE = "0001";
    public static final String INVALID_URL_ERROR_CODE = "0025";
    public static final String NO_HANDLER_EXCEPTION_ERROR_CODE = "0002";
    public static final String METHOD_NOT_ALLOWED_ERROR_CODE = "0023";
    public static final String SYSTEM_ERROR_ERROR_CODE = "0006";
    public static final String GLOBAL_ERROR_CODE = "0006";
    public static final String SQL_EXCEPTION_ERROR_CODE = "0007";
    public static final String DB_ERROR_CODE = "0007";
    public static final String VALIDATION_FAILURE_CODE = "0999";
    public static final String INVALID_RANGE_ERROR_CODE = "0026";
    public static final String ARGUMENT_TYPE_MIS_MATCH_ERROR_CODE = "0027";
    public static final String DATA_INTEGRITY_VIOLATION_CODE = "0028";
    public static final String REQUEST_BODY_MISSING_CODE = "0018";
    public static final String MEDIA_TYPE_NOT_SUPPORTED_CODE = "0019";
    public static final String JSON_PARSE_ERROR_CODE = "0021";
    public static final String TIMEOUT_EXCEPTION_MESSAGE_CODE = "0040";
    public static final String INTERRUPTED_EXCEPTION_CODE = "0041";
    public static final String CANCELLATION_EXCEPTION_CODE = "0042";
    public static final String EXECUTION_ERROR_CODE = "0039";
    public static final String ERROR_GETTING_CATEGORY_CODE = "2017";
    public static final String ERROR_GETTING_PRODUCT_TEMPLATE_CODE = "2021";
    public static final String ERROR_GETTING_PRODUCT_OFFERING_PRICE_CODE = "2020";
    public static final String ERROR_GETTING_SERVICE_CANDIDATE_CODE = "2027";
    public static final String ERROR_GETTING_RESOURCE_CANDIDATE_CODE = "2038";
    public static final String ERROR_GETTING_RESOURCE_CANDIDATE_BY_INFO_CODE = "2053";
    public static final String ERROR_GETTING_PRICING_LOGIC_ALGORITHM_CODE = "2046";
    public static final String ERROR_GETTING_PRODUCT_OFFERING_LIST_CODE = "2016";
    public static final String ERROR_GETTING_ATTACH_OFFERING_LIST_CODE = "2044";
    public static final String ERROR_GETTING_CATALOG_INFO_CODE = "2045";
    public static final String ERROR_GETTING_PRODUCT_SPECIFICATION_CODE = "2039";
    public static final String ERROR_GETTING_PRODUCT_SPECIFICATION_BY_ID_CODE = "2052";
    public static final String ERROR_GETTING_RESOURCE_SPECIFICATION_CODE = "2048";
    public static final String ERROR_GETTING_RELATED_PARTY_CODE = "2025";
    public static final String ERROR_GETTING_CHANNEL_CODE = "2041";
    public static final String ERROR_GETTING_PLACE_CODE = "2040";
    public static final String ERROR_GETTING_MARKET_SEGMENT_CODE = "2042";
    public static final String ERROR_GETTING_PRODUCT_OFFERING_CODE = "2043";
    public static final String ERROR_GETTING_PRODUCT_OFFERING_BY_ID_CODE ="2047";
    public static final String ERROR_GETTING_PRODUCT_OFFERING_PRICE_PLAN_CODE = "2019";
    public static final String ERROR_GETTING_SERVICE_CANDIDATE_LIST_CODE = "2050";

    public static final String ERROR_GETTING_SERVICE_CANDIDATE_BY_ID_CODE = "2051";

    public static final String ERROR_GETTING_VALUE_TYPES_CODE = "2018";

    public static final String ERROR_GETTING_FEDERATION_WORKFLOW_CODE ="2049";

    public static final String SERVICE_SPECIFICATION_NOT_FOUND_ERROR_CODE = "2029";

    public static final String SERVICE_CANDIDATE_NOT_FOUND_ERROR_CODE ="2060";

    public static final String SERVICE_CANDIDATE_NOT_FOUND ="2061";


    public static final String ERROR_GETTING_PRODUCT_OFFERING_PRICE_BY_ID_CODE = "2024";

}
