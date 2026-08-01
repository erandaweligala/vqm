package com.adl.et.telco.dte.epc.vqm.application.utils.advice;

import com.adl.et.telco.dte.epc.vqm.application.constant.LoggingAdviceConstants;
import com.adl.et.telco.dte.epc.vqm.application.exception.ClientException;
import com.adl.et.telco.dte.epc.vqm.application.utils.advice.exception.BaseException;
import com.adl.et.telco.dte.epc.vqm.application.utils.resultenum.ResponseCodeEnum;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.slf4j.MDC;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

import javax.servlet.http.HttpServletRequest;
import java.util.Arrays;
import java.util.Objects;

import static com.adl.et.telco.dte.epc.vqm.application.constant.AppConstants.TRACE_ID;

@Component
@Slf4j
@Aspect
public class LoggingAdvice {

    /**
     * Shared mapper. Constructing an ObjectMapper builds its serializer and deserializer caches, so creating
     * one per advised call — which this aspect does for every controller, service and web client invocation —
     * was paying that cost on every request. A configured mapper is thread safe, so one instance serves all
     * of them. Deliberately not the injected Spring bean: keeping the default configuration this aspect
     * already used means the log output does not change.
     */
    private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper();

    private final HttpServletRequest servletRequest;

    public LoggingAdvice(HttpServletRequest servletRequest) {
        this.servletRequest = servletRequest;
    }

    @SneakyThrows
    @Around("@annotation(org.springframework.web.bind.annotation.GetMapping) && args(.., request)")
    public Object logGetMethod(ProceedingJoinPoint jointPoint, HttpServletRequest request) {
        return logRequest(jointPoint, request);
    }

    @SneakyThrows
    @Around("@annotation(org.springframework.web.bind.annotation.PostMapping) && args(@RequestBody body,.., request)")
    public Object logPostMethod(ProceedingJoinPoint jointPoint, HttpServletRequest request, Object body) {
        return logRequest(jointPoint, request);
    }

    @SneakyThrows
    @Around("@annotation(org.springframework.web.bind.annotation.PatchMapping) && args(@RequestBody body,.., request)")
    public Object logPatchMethod(ProceedingJoinPoint jointPoint, HttpServletRequest request, Object body) {
        return logRequest(jointPoint, request);
    }

    @SneakyThrows
    private Object logRequest(ProceedingJoinPoint joinPoint, HttpServletRequest request){
        MethodSignature methodSignature = (MethodSignature) joinPoint.getSignature();
        String className = methodSignature.getDeclaringTypeName();
        String methodName = methodSignature.getName();
        long start = System.currentTimeMillis();
        MDC.put(LoggingAdviceConstants.API_NAME, methodName);
        MDC.put(LoggingAdviceConstants.CLASS_NAME, className);
        MDC.put(LoggingAdviceConstants.METHOD_NAME, methodName);
        log.info(LoggingAdviceConstants.REQUEST_INITIATED, request.getMethod(), request.getRequestURI());
        log.debug(LoggingAdviceConstants.FULL_REQUEST, Arrays.toString(joinPoint.getArgs()));
        return logResponseAndHeader(joinPoint, start, className, methodName);
    }

    @SneakyThrows
    public Object logResponseAndHeader(ProceedingJoinPoint joinPoint, long start, String className, String methodName) {
        Object result = null;
        try {
            result = joinPoint.proceed();
            MDC.put(LoggingAdviceConstants.CLASS_NAME, className);
            MDC.put(LoggingAdviceConstants.METHOD_NAME, methodName);
            String response = OBJECT_MAPPER.writeValueAsString(result);
            // parse once and read all three values off the same document: this parsed the identical string
            // three times per request
            JSONObject parsedResponse = (JSONObject) new JSONParser().parse(response);
            JSONObject body = parsedResponse.get("body") instanceof JSONObject ? (JSONObject) parsedResponse.get("body") : null;
            String resultCode = Objects.nonNull(body) ? (String) body.get("code") : null;
            String resultDescription = Objects.nonNull(body) ? (String) body.get("message") : null;
            Long statusCodeValue = (Long) parsedResponse.get("statusCodeValue");
            long elapsedTime = System.currentTimeMillis() - start;
            log.info(LoggingAdviceConstants.REQUEST_TERMINATED, resultDescription, resultCode, statusCodeValue, elapsedTime);
            log.debug(LoggingAdviceConstants.FULL_RESPONSE, response);
            return result;
        } catch (BaseException ex) {
            MDC.put(LoggingAdviceConstants.CLASS_NAME, className);
            MDC.put(LoggingAdviceConstants.METHOD_NAME, methodName);
            long elapsedTime = System.currentTimeMillis() - start;
            log.error(LoggingAdviceConstants.EXCEPTION_REQUEST_TERMINATED,servletRequest.getHeader(TRACE_ID), ex.getMessage(), ex.getReason(), ex.getResultCode(), ex.getHttpStatus(), displayStackStraceArray(ex.getStackTraceElements()), elapsedTime);
            log.debug(LoggingAdviceConstants.EXCEPTION_STACKTRACE, Arrays.toString(ex.getStackTraceElements()));
            throw ex;
        } catch (Exception ex) {
            MDC.put(LoggingAdviceConstants.CLASS_NAME, className);
            MDC.put(LoggingAdviceConstants.METHOD_NAME, methodName);
            long elapsedTime = System.currentTimeMillis() - start;
            log.error(LoggingAdviceConstants.EXCEPTION_REQUEST_TERMINATED, servletRequest.getHeader(TRACE_ID),ex.getMessage(), ResponseCodeEnum.EXCEPTION_ADVISER_CONTROLLER.description(), ResponseCodeEnum.EXCEPTION_ADVISER_CONTROLLER.code(), HttpStatus.INTERNAL_SERVER_ERROR, displayStackStraceArray(ex.getStackTrace()), elapsedTime);
            log.debug(LoggingAdviceConstants.EXCEPTION_STACKTRACE, Arrays.toString(ex.getStackTrace()));
            throw ex;
        }
    }

    @SneakyThrows
    @Around("execution(* com.adl.et.telco.dte.epc.vqm.domain.service..*(..)))")
    public Object logServiceInfo(ProceedingJoinPoint proceedingJoinPoint) {
        String className = null;
        String methodName = null;
        long start = System.currentTimeMillis();
        try {
            MethodSignature methodSignature = (MethodSignature) proceedingJoinPoint.getSignature();
            className = methodSignature.getDeclaringTypeName();
            methodName = methodSignature.getName();
            MDC.put(LoggingAdviceConstants.CLASS_NAME, className);
            MDC.put(LoggingAdviceConstants.METHOD_NAME, methodName);
            log.debug(LoggingAdviceConstants.SERVICE_INITIATED, Arrays.toString(proceedingJoinPoint.getArgs()));
            Object object = proceedingJoinPoint.proceed();
            MDC.put(LoggingAdviceConstants.CLASS_NAME, className);
            MDC.put(LoggingAdviceConstants.METHOD_NAME, methodName);
            long elapsedTime = System.currentTimeMillis() - start;
            log.info(LoggingAdviceConstants.SERVICE_TERMINATED_INFO, elapsedTime);
            // only serialize when the debug line will actually be emitted: this ran on every service call
            if (log.isDebugEnabled()) {
                log.debug(LoggingAdviceConstants.SERVICE_TERMINATED, OBJECT_MAPPER.writeValueAsString(object), elapsedTime);
            }
            return object;
        } catch (BaseException ex) {
            MDC.put(LoggingAdviceConstants.CLASS_NAME, className);
            MDC.put(LoggingAdviceConstants.METHOD_NAME, methodName);
            long elapsedTime = System.currentTimeMillis() - start;
            log.error(LoggingAdviceConstants.EXCEPTION_SERVICE_TERMINATED,servletRequest.getHeader(TRACE_ID), ex.getMessage(), ex.getReason(), ex.getResultCode(), ex.getHttpStatus(), elapsedTime);
            throw ex;
        } catch (Exception ex) {
            MDC.put(LoggingAdviceConstants.CLASS_NAME, className);
            MDC.put(LoggingAdviceConstants.METHOD_NAME, methodName);
            long elapsedTime = System.currentTimeMillis() - start;
            log.error(LoggingAdviceConstants.EXCEPTION_SERVICE_TERMINATED,servletRequest.getHeader(TRACE_ID), ex.getMessage(), ResponseCodeEnum.EXCEPTION_ADVISER_SERVICE_LAYER.description(), ResponseCodeEnum.EXCEPTION_ADVISER_SERVICE_LAYER.code(), HttpStatus.INTERNAL_SERVER_ERROR, elapsedTime);
            throw ex;
        }
    }

    @SneakyThrows
    @Around("execution(* com.adl.et.telco.dte.epc.vqm.external.webclient..*(..)))")
    public Object logClientInfo(ProceedingJoinPoint proceedingJoinPoint) {
        String className = null;
        String methodName = null;
        long start = System.currentTimeMillis();
        try {
            MethodSignature methodSignature = (MethodSignature) proceedingJoinPoint.getSignature();
            className = methodSignature.getDeclaringTypeName();
            methodName = methodSignature.getName();
            MDC.put(LoggingAdviceConstants.CLASS_NAME, className);
            MDC.put(LoggingAdviceConstants.METHOD_NAME, methodName);
            log.debug(LoggingAdviceConstants.HTTP_CLIENT_INITIATED, Arrays.toString(proceedingJoinPoint.getArgs()));
            Object object = proceedingJoinPoint.proceed();
            MDC.put(LoggingAdviceConstants.CLASS_NAME, className);
            MDC.put(LoggingAdviceConstants.METHOD_NAME, methodName);
            long elapsedTime = System.currentTimeMillis() - start;
            log.info(LoggingAdviceConstants.HTTP_CLIENT_TERMINATED_INFO, elapsedTime);
            // only serialize when the debug line will actually be emitted: this ran on every client call
            if (log.isDebugEnabled()) {
                log.debug(LoggingAdviceConstants.HTTP_CLIENT_TERMINATED, OBJECT_MAPPER.writeValueAsString(object), elapsedTime);
            }
            return object;
        } catch (ClientException ex) {
            MDC.put(LoggingAdviceConstants.CLASS_NAME, className);
            MDC.put(LoggingAdviceConstants.METHOD_NAME, methodName);
            long elapsedTime = System.currentTimeMillis() - start;
            log.error(LoggingAdviceConstants.EXCEPTION_HTTP_CLIENT_TERMINATED,servletRequest.getHeader(TRACE_ID), ex.getMessage(), ex.getType(), ex.getCode(), ex.getStatus(), elapsedTime);
            throw ex;
        }
    }

    @SneakyThrows
    @Around("args(.., request) && execution(* com.adl.et.telco.dte.epc.vqm.application.controller..*(..))")
    public Object logFileResourceDownloadController(ProceedingJoinPoint jointPoint, HttpServletRequest request) {
        MethodSignature methodSignature = (MethodSignature) jointPoint.getSignature();
        String className = methodSignature.getDeclaringTypeName();
        String methodName = methodSignature.getName();
        long start = System.currentTimeMillis();
        MDC.put(LoggingAdviceConstants.API_NAME, methodName);
        MDC.put(LoggingAdviceConstants.CLASS_NAME, className);
        MDC.put(LoggingAdviceConstants.METHOD_NAME, methodName);
        log.info(LoggingAdviceConstants.REQUEST_INITIATED, request.getMethod(), request.getRequestURI());
        log.debug(LoggingAdviceConstants.FULL_REQUEST, Arrays.toString(jointPoint.getArgs()));
        Object result = null;
        try {
            result = jointPoint.proceed();
            String resultCode = "n/a";
            String resultDescription = "n/a";
            Long statusCodeValue = Long.valueOf(((ResponseEntity<?>) result).getStatusCodeValue());
            long elapsedTime = System.currentTimeMillis() - start;
            log.debug(LoggingAdviceConstants.FULL_RESPONSE, "FileResource");
            log.info(LoggingAdviceConstants.REQUEST_TERMINATED, resultDescription, resultCode, statusCodeValue, elapsedTime);
            return result;
        } catch (BaseException ex) {
            long elapsedTime = System.currentTimeMillis() - start;
            log.debug(LoggingAdviceConstants.EXCEPTION_STACKTRACE, Arrays.toString(ex.getStackTraceElements()));
            log.error(LoggingAdviceConstants.EXCEPTION_REQUEST_TERMINATED,servletRequest.getHeader(TRACE_ID), ex.getMessage(), ex.getReason(), ex.getResultCode(), ex.getHttpStatus(), displayStackStraceArray(ex.getStackTraceElements()), elapsedTime);
            throw ex;
        } catch (Exception ex) {
            long elapsedTime = System.currentTimeMillis() - start;
            log.debug(LoggingAdviceConstants.EXCEPTION_STACKTRACE, Arrays.toString(ex.getStackTrace()));
            log.error(LoggingAdviceConstants.EXCEPTION_REQUEST_TERMINATED,servletRequest.getHeader(TRACE_ID), ex.getMessage(), ResponseCodeEnum.EXCEPTION_ADVISER_CONTROLLER.description(), ResponseCodeEnum.EXCEPTION_ADVISER_CONTROLLER.code(), HttpStatus.INTERNAL_SERVER_ERROR, displayStackStraceArray(ex.getStackTrace()), elapsedTime);
            throw ex;
        }
    }

    public String displayStackStraceArray(StackTraceElement[] stackTraceElements) {
        StringBuilder stringBuilder = new StringBuilder();
        if (stackTraceElements != null) {
            for (StackTraceElement elem : stackTraceElements) {
                if (elem.getClassName().startsWith(LoggingAdviceConstants.PACKAGE_ROOT) && elem.getLineNumber() > 0) {
                    stringBuilder.append(elem.toString());
                    break;
                }
            }
        }
        return stringBuilder.toString();
    }

}
