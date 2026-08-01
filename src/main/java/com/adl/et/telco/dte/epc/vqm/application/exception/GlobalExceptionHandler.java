package com.adl.et.telco.dte.epc.vqm.application.exception;

import com.adl.et.telco.dte.epc.vqm.application.exception.type.BaseException;
import com.adl.et.telco.dte.epc.vqm.application.transport.response.ErrorMessage;
import com.adl.et.telco.dte.epc.vqm.application.utils.ResponseUtils;
import com.fasterxml.jackson.core.exc.InputCoercionException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.exc.InvalidFormatException;
import com.fasterxml.jackson.databind.exc.MismatchedInputException;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.core.annotation.AnnotationUtils;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.jdbc.BadSqlGrammarException;
import org.springframework.jdbc.CannotGetJdbcConnectionException;
import org.springframework.validation.FieldError;
import org.springframework.web.HttpMediaTypeNotSupportedException;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingRequestHeaderException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.servlet.NoHandlerFoundException;
import org.springframework.web.util.NestedServletException;
import springfox.documentation.service.ResponseMessage;

import javax.servlet.http.HttpServletRequest;
import java.io.InvalidClassException;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.text.ParseException;
import java.time.DateTimeException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CompletionException;
import java.util.concurrent.TimeoutException;

import static com.adl.et.telco.dte.epc.vqm.application.constant.ErrorConstants.*;


@ControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger LOGGER = LogManager.getLogger(GlobalExceptionHandler.class);

    private final ResponseUtils responseUtils;

    public GlobalExceptionHandler(ResponseUtils responseUtils) {
        this.responseUtils = responseUtils;
    }


    /**
     * Catch HttpRequestMethodNotSupportedException
     *
     * @param @{@link HttpRequestMethodNotSupportedException}
     * @param @{@link HttpServletRequest}
     * @return @{@link ErrorMessage}
     */
    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public ResponseEntity<ErrorMessage> methodNotAllowedExceptionHandler(HttpRequestMethodNotSupportedException ex,
                                                                         HttpServletRequest request) {

        return responseUtils.wrapErrors(
            Collections.singletonList(
                ErrorField.of(METHOD_NOT_ALLOWED_ERROR_CODE, null, METHOD_NOT_ALLOWED_ERROR_MESSAGE)),
            METHOD_NOT_ALLOWED_ERROR_TYPE,
            METHOD_NOT_ALLOWED_ERROR_MESSAGE,
            METHOD_NOT_ALLOWED_ERROR_CODE,
            HttpStatus.METHOD_NOT_ALLOWED);
    }


    /**
     * Catch NullPointerException
     *
     * @param @{@link NullPointerException}
     * @param @{@link HttpServletRequest}
     * @return @{@link ErrorMessage}
     */
    @ExceptionHandler(NullPointerException.class)
    public ResponseEntity<ErrorMessage> nullPointerExceptionHandler(NullPointerException ex,
                                                                    HttpServletRequest request) {
        return responseUtils.wrapErrors(
            Collections.singletonList(ErrorField.of(NULL_POINT_ERROR_CODE, null, NULL_POINT_ERROR_MESSAGE)),
            VALIDATION_ERROR_TYPE,
            NULL_POINT_ERROR_MESSAGE,
            NULL_POINT_ERROR_CODE,
            HttpStatus.INTERNAL_SERVER_ERROR);
    }



    /**
     * Catch SQLException
     *
     * @param @{@link SQLException}
     * @param @{@link HttpServletRequest}
     * @return @{@link ErrorMessage}
     */
    @ExceptionHandler(SQLException.class)
    public ResponseEntity<ErrorMessage> sqlExceptionHandler(SQLException ex, HttpServletRequest request) {
        return responseUtils.wrapErrors(
            Collections.singletonList(ErrorField.of(SQL_EXCEPTION_ERROR_CODE, null, SQL_EXCEPTION_ERROR_MESSAGE)),
            DB_ERROR_TYPE,
            SQL_EXCEPTION_ERROR_MESSAGE,
            SQL_EXCEPTION_ERROR_CODE,
            HttpStatus.INTERNAL_SERVER_ERROR);
    }

    /**
     * Catch NoHandlerFoundException
     *
     * @param @{@link NoHandlerFoundException}
     * @param @{@link HttpServletRequest}
     * @return @{@link ErrorMessage}
     */
    @ExceptionHandler(NoHandlerFoundException.class)
    public ResponseEntity<ErrorMessage> noHandlerFoundExceptionHandler(NoHandlerFoundException ex,
                                                                       HttpServletRequest request) {
        return responseUtils.wrapErrors(
            Collections.singletonList(ErrorField.of(INVALID_URL_ERROR_CODE, null, NO_HANDLER_EXCEPTION_ERROR_MESSAGE)),
            VALIDATION_ERROR_TYPE,
            NO_HANDLER_EXCEPTION_ERROR_MESSAGE,
            INVALID_URL_ERROR_CODE,
            HttpStatus.NOT_FOUND);
    }

    /**
     * Catch IllegalArgumentException
     *
     * @param @{@link IllegalArgumentException}
     * @param @{@link HttpServletRequest}
     * @return @{@link ErrorMessage}
     */
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ErrorMessage> illegalArgumentExceptionHandler(IllegalArgumentException ex,
                                                                        HttpServletRequest request) {
        return responseUtils.wrapErrors(
            Collections.singletonList(ErrorField.of(SYSTEM_ERROR_ERROR_CODE, null, SYSTEM_ERROR_MESSAGE)),
            SYSTEM_ERROR_TYPE,
            SYSTEM_ERROR_MESSAGE,
            SYSTEM_ERROR_ERROR_CODE,
            HttpStatus.INTERNAL_SERVER_ERROR);
    }

    /**
     * Catch MissingServletRequestParameterException
     *
     * @param @{@link MissingServletRequestParameterException}
     * @param @{@link HttpServletRequest}
     * @return @{@link ErrorMessage}
     */
    @ExceptionHandler(MissingServletRequestParameterException.class)
    public ResponseEntity<ErrorMessage> missingServletRequestParameterExceptionHandler(
        MissingServletRequestParameterException ex, HttpServletRequest request) {
        return responseUtils.wrapErrors(
            Collections.singletonList(ErrorField.of(NO_HANDLER_EXCEPTION_ERROR_CODE, null, ex.getMessage())),
            VALIDATION_ERROR_TYPE,
            VALIDATION_FAILURE_MESSAGE,
            NO_HANDLER_EXCEPTION_ERROR_CODE,
            HttpStatus.BAD_REQUEST);
    }


    /**
     * Catch NestedServletException
     *
     * @param @{@link NestedServletException}
     * @param @{@link HttpServletRequest}
     * @return @{@link ErrorMessage}
     */
    @ExceptionHandler(NestedServletException.class)
    public ResponseEntity<ErrorMessage> nestedServletExceptionHandler(NestedServletException ex,
                                                                      HttpServletRequest request) {

        return responseUtils.wrapErrors(
            Collections.singletonList(ErrorField.of("0002", null, DATA_TYPE_MISMATCH_MESSAGE)),
            VALIDATION_ERROR_TYPE,
            DATA_TYPE_MISMATCH_MESSAGE,
            "0002",
            HttpStatus.BAD_REQUEST);
    }


    /**
     * Catch DataIntegrityViolationException
     *
     * @param @{@link DataIntegrityViolationException}
     * @param @{@link HttpServletRequest}
     * @return @{@link ErrorMessage}
     */
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ErrorMessage> dataIntegrityViolationExceptionHandler(DataIntegrityViolationException ex,
                                                                               HttpServletRequest request) {

        return responseUtils.wrapErrors(
                Collections.singletonList(ErrorField.of(DATA_INTEGRITY_VIOLATION_CODE, null,
                        DATA_INTEGRITY_VIOLATION_MESSAGE)),
                DB_ERROR_TYPE,
                DATA_INTEGRITY_VIOLATION_MESSAGE,
                DATA_INTEGRITY_VIOLATION_CODE,
                HttpStatus.INTERNAL_SERVER_ERROR);
    }


    /**
     * Catch SQLIntegrityConstraintViolationException
     *
     * @param @{@link SQLIntegrityConstraintViolationException}
     * @param @{@link HttpServletRequest}
     * @return @{@link ErrorMessage}
     */
    @ExceptionHandler(SQLIntegrityConstraintViolationException.class)
    public ResponseEntity<ErrorMessage> sqLIntegrityConstraintViolationExceptionHandler(
        SQLIntegrityConstraintViolationException ex, HttpServletRequest request) {

        return responseUtils.wrapErrors(
                Collections.singletonList(ErrorField.of(DB_ERROR_CODE, null, DB_ERROR_MESSAGE)),
                DB_ERROR_TYPE,
                DB_ERROR_MESSAGE,
                DB_ERROR_CODE,
                HttpStatus.INTERNAL_SERVER_ERROR);
    }

    /**
     * Catch MissingRequestHeaderException
     *
     * @param @{@link SQLIntegrityConstraintViolationException}
     * @param @{@link HttpServletRequest}
     * @return @{@link ErrorMessage}
     */
    @ExceptionHandler(MissingRequestHeaderException.class)
    public ResponseEntity<ErrorMessage> missingRequestHeaderExceptionHandler(MissingRequestHeaderException ex,
                                                                             HttpServletRequest request) {
        return responseUtils.wrapErrors(
            Collections.singletonList(ErrorField.of("0002", null, ex.getMessage())),
            VALIDATION_ERROR_TYPE,
            MISSING_REQUEST_HEADER_MESSAGE,
            "0002",
            HttpStatus.BAD_REQUEST);

    }



    /**
     * Catch MethodArgumentNotValidException
     *
     * @param @{@link MethodArgumentNotValidException}
     * @param @{@link HttpServletRequest}
     * @return @{@link ErrorMessage}
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorMessage> methodArgumentNotValidExceptionHandler(MethodArgumentNotValidException ex,
                                                                               HttpServletRequest request) {
        List<ErrorField> errorFields = new ArrayList<>();
        for (FieldError error : ex.getBindingResult().getFieldErrors()) {
            String defaultMessage = error.getDefaultMessage();
            if (Objects.isNull(defaultMessage)) {
                break;
            }
            final String[] mValues = defaultMessage.split("::");
            final String exp = mValues.length == 0 ?  mValues[0].split(":")[0] : null;
            ErrorField errorField = new ErrorField();
            errorField.setCode(mValues.length > 0 ? mValues[0] :VALIDATION_ERROR_CODE);
            errorField.setField(error.getField());
            errorField.setMessage(mValues.length > 1 ? mValues[1] : exp);
            errorFields.add(errorField);
        }
        return responseUtils.wrapErrors(
            errorFields,
            VALIDATION_ERROR_TYPE,
            VALIDATION_FAILURE_MESSAGE,
            VALIDATION_FAILURE_CODE,
            HttpStatus.BAD_REQUEST);

    }

    /**
     * Catch MethodArgumentTypeMismatchException
     *
     * @param @{@link MethodArgumentTypeMismatchException}
     * @param @{@link HttpServletRequest}
     * @return @{@link ErrorMessage}
     */
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<ErrorMessage> methodArgumentTypeMismatchExceptionHandler(
        MethodArgumentTypeMismatchException ex, HttpServletRequest request) {

        return responseUtils.wrapErrors(
                Collections.singletonList(ErrorField.of(ARGUMENT_TYPE_MIS_MATCH_ERROR_CODE, ex.getName(),
                        "Given argument type mis match required type " + ex
                                .getRequiredType())),
                VALIDATION_ERROR_TYPE,
                VALIDATION_FAILURE_MESSAGE,
                VALIDATION_ERROR_CODE,
                HttpStatus.BAD_REQUEST);

    }


    /**
     * Catch HttpMessageNotReadableException
     *
     * @param @{@link HttpMessageNotReadableException}
     * @param @{@link HttpServletRequest}
     * @return @{@link ErrorMessage}
     */
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErrorMessage> httpMessageNotReadableExceptionHandler(HttpMessageNotReadableException ex,
                                                                               HttpServletRequest request) {
        String[] errors = ex.getLocalizedMessage().split(":");
        String msg = errors.length > 1 ? errors[0] : MESSAGE_NOT_READABLE_MESSAGE;
        String field = null;
        String code = "0002";
        if (msg.equals(REQUEST_BODY_MISSING_MSG)) {
            code = REQUEST_BODY_MISSING_CODE;
        }

        Throwable cause = ex.getCause();
        if (cause instanceof InvalidFormatException) {
            InvalidFormatException mie = (InvalidFormatException) cause;
            if (mie.getPath() != null && !mie.getPath().isEmpty()) {
                code = JSON_PARSE_ERROR_CODE;
                field = mie.getPath().get(mie.getPath().size() - 1).getFieldName();
                msg = JSON_PARSE_ERROR_MSG + field + " is not a valid `" + mie.getTargetType().getSimpleName() + "` type";
            }

        } else if (cause instanceof MismatchedInputException) {
            MismatchedInputException mie = (MismatchedInputException) cause;
            if (mie.getPath() != null && !mie.getPath().isEmpty()) {
                code = JSON_PARSE_ERROR_CODE;
                field = mie.getPath().get(mie.getPath().size() - 1).getFieldName();
                msg = JSON_PARSE_ERROR_MSG + field + " is not a valid `" + mie.getTargetType().getSimpleName() + "` type";
            }
        } else if (Objects.nonNull(ex.getCause()) && ex.getCause().getCause() instanceof InputCoercionException) {
            JsonMappingException exception = (JsonMappingException) cause;
            InputCoercionException mie = (InputCoercionException) ex.getCause().getCause();
            code = INVALID_RANGE_ERROR_CODE;
            field = exception.getPath().get(exception.getPath().size() - 1).getFieldName();
            msg = "Invalid range for " + mie.getTargetType().getSimpleName() + " data type";

        }
        return responseUtils.wrapErrors(
                Collections.singletonList(
                        ErrorField.of(code, field, msg)),
                VALIDATION_ERROR_TYPE,
                VALIDATION_FAILURE_MESSAGE,
                VALIDATION_FAILURE_CODE,
                HttpStatus.BAD_REQUEST);
    }

    /**
     * Catch BadSqlGrammarException
     *
     * @param @{@link BadSqlGrammarException}
     * @param @{@link HttpServletRequest}
     * @return @{@link ErrorMessage}
     */
    @ExceptionHandler(BadSqlGrammarException.class)
    public ResponseEntity<ErrorMessage> badSqlGrammarExceptionHandler(BadSqlGrammarException ex,
                                                                      HttpServletRequest request) {
        return responseUtils.wrapErrors(
            Collections.singletonList(ErrorField.of(SQL_EXCEPTION_ERROR_CODE, null, SQL_EXCEPTION_ERROR_MESSAGE)),
            DB_ERROR_TYPE,
            SQL_EXCEPTION_ERROR_MESSAGE,
            SQL_EXCEPTION_ERROR_CODE,
            HttpStatus.INTERNAL_SERVER_ERROR);
    }


    /**
     * Catch Global Exceptions
     *
     * @param @{@link Exception}
     * @param @{@link HttpServletRequest}
     * @return @{@link ResponseMessage}
     */
    @ExceptionHandler(CompletionException.class)
    public ResponseEntity<ErrorMessage> resourceAccessExceptionHandler(Exception ex, HttpServletRequest request) {
        return responseUtils.wrapErrors(
            Collections.singletonList(ErrorField.of("0002", null, ex.getMessage())),
            SYSTEM_ERROR_TYPE,
            THREAD_ERROR_MESSAGE,
            "0002",
            HttpStatus.INTERNAL_SERVER_ERROR);
    }

    /**
     * Catch InterruptedException
     *
     * @param @{@link Exception}
     * @param @{@link InterruptedException}
     * @return @{@link ErrorMessage}
     */

    @ExceptionHandler(InterruptedException.class)
    public ResponseEntity<ErrorMessage> interruptedExceptionExceptionHandler(InterruptedException ex,
                                                                             HttpServletRequest request) {
        return responseUtils.wrapErrors(
            Collections.singletonList(ErrorField.of("0002", null, ex.getMessage())),
            SYSTEM_ERROR_TYPE,
            THREAD_ERROR_MESSAGE,
            "0002",
            HttpStatus.INTERNAL_SERVER_ERROR);
    }

    /**
     * Catch InterruptedException
     *
     * @param @{@link Exception}
     * @param @{@link InterruptedException}
     * @return @{@link ErrorMessage}
     */

    @ExceptionHandler(CannotGetJdbcConnectionException.class)
    public ResponseEntity<ErrorMessage> cannotGetJdbcConnectionExceptionHandler(CannotGetJdbcConnectionException ex,
                                                                                HttpServletRequest request) {
        return responseUtils.wrapErrors(
            Collections.singletonList(ErrorField.of("0002", null, ex.getMessage())),
            SYSTEM_ERROR_TYPE,
            JDBC_CONNECTION_ERROR_MESSAGE,
            "0002",
            HttpStatus.INTERNAL_SERVER_ERROR);
    }


    /**
     * Catch ParseException
     *
     * @param @{@link ParseException}
     * @param @{@link HttpServletRequest}
     * @return @{@link ErrorMessage}
     */

    @ExceptionHandler(ParseException.class)
    public ResponseEntity<ErrorMessage> parseExceptionHandler(ParseException ex, HttpServletRequest request) {
        return responseUtils.wrapErrors(
            Collections.singletonList(ErrorField.of("0002", null, ex.getMessage())),
            SYSTEM_ERROR_TYPE,
            DATA_TYPE_MISMATCH_MESSAGE,
            "0002",
            HttpStatus.BAD_REQUEST);
    }

    /**
     * Catch ParseException
     *
     * @param @{@link Exception}
     * @param @{@link ParseException}
     * @return @{@link ErrorMessage}
     */

    @ExceptionHandler(DateTimeException.class)
    public ResponseEntity<ErrorMessage> dateTimeExceptionHandler(DateTimeException ex, HttpServletRequest request) {
        return responseUtils.wrapErrors(
            Collections.singletonList(ErrorField.of("0002", null, ex.getMessage())),
            SYSTEM_ERROR_TYPE,
            DATA_TYPE_MISMATCH_MESSAGE,
            "0002",
            HttpStatus.INTERNAL_SERVER_ERROR);
    }


    /**
     * catch InvalidClassException
     *
     * @param @{@link InvalidClassException}
     * @param request
     * @return
     */
    @ExceptionHandler(InvalidClassException.class)
    public ResponseEntity<ErrorMessage> invalidClassExceptionHandler(InvalidClassException ex,
                                                                     HttpServletRequest request) {
        return responseUtils.wrapErrors(
            Collections.singletonList(ErrorField.of("0002", null, ex.getMessage())),
            SYSTEM_ERROR_TYPE,
            DATA_TYPE_MISMATCH_MESSAGE,
            "0002",
            HttpStatus.INTERNAL_SERVER_ERROR);
    }


    /**
     * Catch BaseException and every application exception derived from it.
     *
     * <p>Without this handler these fall through to {@link #globalExceptionHandler} and the code and message
     * the service reported are replaced by the generic ones, so the caller is told nothing about what actually
     * failed. The status comes from the {@link org.springframework.web.bind.annotation.ResponseStatus}
     * declared on the concrete subclass.</p>
     *
     * @param ex      @{@link BaseException}
     * @param request @{@link HttpServletRequest}
     * @return @{@link ErrorMessage}
     */
    @ExceptionHandler(BaseException.class)
    public ResponseEntity<ErrorMessage> baseExceptionHandler(BaseException ex, HttpServletRequest request) {
        LOGGER.error("BaseException : code={} | message={}", ex.getCode(), ex.getMessage(), ex);

        ResponseStatus responseStatus = AnnotationUtils.findAnnotation(ex.getClass(), ResponseStatus.class);
        HttpStatus status = Objects.nonNull(responseStatus) ? responseStatus.value() : HttpStatus.INTERNAL_SERVER_ERROR;
        String code = Objects.nonNull(ex.getCode()) ? ex.getCode() : GLOBAL_ERROR_CODE;
        String message = Objects.nonNull(ex.getMessage()) ? ex.getMessage() : GLOBAL_ERROR_MESSAGE;

        return responseUtils.wrapErrors(
                Collections.singletonList(ErrorField.of(code, null, message)),
                SYSTEM_ERROR_TYPE,
                message,
                code,
                status);
    }


    /**
     * Catch Global Exceptions
     *
     * @param @{@link Exception}
     * @param @{@link HttpServletRequest}
     * @return @{@link ErrorMessage}
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorMessage> globalExceptionHandler(Exception ex, HttpServletRequest request) {
        return responseUtils.wrapErrors(
                Collections.singletonList(
                        ErrorField.of(GLOBAL_ERROR_CODE, null, GLOBAL_ERROR_MESSAGE)),
                GLOBAL_ERROR_TYPE,
                GLOBAL_ERROR_MESSAGE,
                GLOBAL_ERROR_CODE,
                HttpStatus.INTERNAL_SERVER_ERROR);
    }

    /**
     * Catch HttpMediaTypeNotSupportedException
     *
     * @param @{@link HttpMediaTypeNotSupportedException}
     * @param @{@link HttpServletRequest}
     * @return @{@link ErrorMessage}
     */
    @ExceptionHandler(HttpMediaTypeNotSupportedException.class)
    public ResponseEntity<ErrorMessage> handleHttpMediaTypeNotSupportedExceptionHandler(HttpMediaTypeNotSupportedException ex, HttpServletRequest request) {
        return responseUtils.wrapErrors(
                Collections.singletonList(ErrorField.of(MEDIA_TYPE_NOT_SUPPORTED_CODE, null, MEDIA_TYPE_NOT_SUPPORTED_MSG)),
                VALIDATION_ERROR_TYPE,
                MEDIA_TYPE_NOT_SUPPORTED_MSG,
                MEDIA_TYPE_NOT_SUPPORTED_CODE,
                HttpStatus.BAD_REQUEST);
    }

    /**
     * Catch AsyncExecutorException
     *
     * @param ex      @{@link AsyncExecutorException}
     * @param request @{@link HttpServletRequest}
     * @return @{@link ErrorMessage}
     */
    @ExceptionHandler(AsyncExecutorException.class)
    public ResponseEntity<ErrorMessage> asyncExecutorExceptionHandler(AsyncExecutorException ex,
                                                                      HttpServletRequest request) {

        final Throwable cause = ex.getCause();
        ErrorField errorField = new ErrorField();

        if (cause instanceof TimeoutException) {
            errorField.setCode(TIMEOUT_EXCEPTION_MESSAGE_CODE);
            errorField.setMessage(TIMEOUT_EXCEPTION_MESSAGE);
        } else if (cause instanceof InterruptedException) {
            errorField.setCode(INTERRUPTED_EXCEPTION_CODE);
            errorField.setMessage(INTERRUPTED_EXCEPTION_MESSAGE);
        } else if (cause instanceof CancellationException) {
            errorField.setCode(CANCELLATION_EXCEPTION_CODE);
            errorField.setMessage(CANCELLATION_EXCEPTION_MESSAGE);
        }
        return responseUtils.wrapErrors(
                Collections.singletonList(errorField),
                EXECUTION_ERROR_TYPE,
                EXECUTION_ERROR_MESSAGE,
                EXECUTION_ERROR_CODE,
                HttpStatus.INTERNAL_SERVER_ERROR);
    }

    /**
     * @param ex
     * @param request
     * @return
     */
    @ExceptionHandler(ApiResponseException.class)
    public ResponseEntity<ErrorMessage> apiResponseExceptionHandler(ApiResponseException ex,
                                                                    HttpServletRequest request) {
        LOGGER.error("ApiResponseException : traceId={}|{}", "", ex);

        return  responseUtils.wrapErrors(
                Collections.singletonList(ErrorField.of(ex.getCode(),null,ex.getMessage())),
                ex.getCode(),
                VALIDATION_ERROR_TYPE,
                ex.getMessage(),
                ex.getStatus());
    }

    /**
     * Catch ClientException
     *
     * @param @{@link ClientException}
     * @param @{@link HttpServletRequest}
     * @return @{@link ErrorMessage}
     */
    @ExceptionHandler(ClientException.class)
    public ResponseEntity<ErrorMessage> clientExceptionHandler(ClientException ex,
                                                               HttpServletRequest request) {
        LOGGER.error("clientExceptionHandler : traceId={}|{}", "12244", ex);
        return responseUtils.wrapErrors(
                Collections.singletonList(ex.getErrors()),
                ex.getType(),
                ex.getMessage(),
                ex.getCode(),
                ex.getStatus());
    }

}
