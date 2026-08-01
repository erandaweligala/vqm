package com.adl.et.telco.dte.epc.vqm.external.webclient.utils;

import com.adl.et.telco.dte.epc.vqm.application.constant.AppConstants;
import com.adl.et.telco.dte.plugin.logging.services.LoggingUtils;
import org.slf4j.Logger;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.util.ObjectUtils;
import org.springframework.web.client.RestTemplate;

import javax.servlet.http.HttpServletRequest;

@Component
public class RestClient {

    public static final String CONTENT_TYPE = "Content-Type";
    private final RestTemplate restTemplate;
    private final HttpServletRequest servletRequest;
    private Logger logger = LoggingUtils.getLogger(RestClient.class);


    public RestClient(RestTemplate restTemplate, HttpServletRequest servletRequest) {
        this.restTemplate = restTemplate;
        this.servletRequest = servletRequest;
    }

    /**
     * rest template post request
     * @param url  url
     * @param requestBody requestBody
     * @param headers headers
     * @param responseType responseType
     * @param <T>
     * @return http response
     */
    public <T> HttpResponse<T> postRequest(String url, Object requestBody, HttpHeaders headers, Class<T> responseType) {

        headers = addHeaders(headers);

        HttpEntity<Object> requestEntity = new HttpEntity<>(requestBody, headers);

        ResponseEntity<T> response = restTemplate.exchange(url, HttpMethod.POST, requestEntity, responseType);
        return createResponse(response);
    }

    /**
     * rest template post request with ParameterizedTypeReference
     * @param url url
     * @param requestBody requestBody
     * @param headers headers
     * @param responseType responseType
     * @param <T>
     * @return http response
     */
    public <T> HttpResponse<T> postRequest(String url, Object requestBody, HttpHeaders headers, ParameterizedTypeReference<T> responseType) {
        headers = addHeaders(headers);

        HttpEntity<Object> requestEntity = new HttpEntity<>(requestBody, headers);

        ResponseEntity<T> response = restTemplate.exchange(url, HttpMethod.POST, requestEntity, responseType);

        return createResponse(response);
    }

    /**
     * rest template patch request
     * @param url url
     * @param requestBody requestBody
     * @param headers headers
     * @param responseType responseType
     * @param <T>
     * @return http response
     */
    public <T> HttpResponse<T> patchRequest(String url, Object requestBody, HttpHeaders headers, ParameterizedTypeReference<T> responseType) {
        headers = addHeaders(headers);
        HttpEntity<Object> requestEntity = new HttpEntity<>(requestBody, headers);

        ResponseEntity<T> response =  restTemplate.exchange(url, HttpMethod.PATCH, requestEntity, responseType);

        return createResponse(response);
    }

    /**
     * rest template get request
     * @param url url
     * @param headers headers
     * @param responseType responseType
     * @param <T>
     * @return http response
     */
    public <T> HttpResponse<T> getRequest(String url, HttpHeaders headers, ParameterizedTypeReference<T> responseType) {
        headers = addHeaders(headers);
        HttpEntity<Object> requestEntity = new HttpEntity<>(headers);

        ResponseEntity<T> response = restTemplate.exchange(url, HttpMethod.GET, requestEntity, responseType);

        return createResponse(response);

    }

    /**
     * rest template put request with ParameterizedTypeReference
     * @param url url
     * @param requestBody requestBody
     * @param headers headers
     * @param responseType responseType
     * @param <T>
     * @return http response
     */
    public <T> HttpResponse<T> putRequest(String url, Object requestBody, HttpHeaders headers, ParameterizedTypeReference<T> responseType) {
        headers = addHeaders(headers);

        HttpEntity<Object> requestEntity = new HttpEntity<>(requestBody, headers);

        ResponseEntity<T> response = restTemplate.exchange(url, HttpMethod.PUT, requestEntity, responseType);

        return createResponse(response);
    }

    private <T> HttpResponse<T> createResponse(ResponseEntity<T> responseEntity) {

        HttpResponse<T> formattedResponse = new HttpResponse<>();

        formattedResponse.setStatus(responseEntity.getStatusCode());
        formattedResponse.setHeaders(responseEntity.getHeaders());
        formattedResponse.setBody(responseEntity.getBody());

        return formattedResponse;
    }

    private HttpHeaders addHeaders(HttpHeaders headers) {
        logger.info("catalogId:{}", servletRequest.getHeader(AppConstants.CATALOG_ID));
        if (headers == null) {
            headers = new HttpHeaders();
        }
        if (ObjectUtils.isEmpty(headers.getContentType())) {
            headers.setContentType(MediaType.APPLICATION_JSON);
        }
        if (!headers.containsKey(AppConstants.TENANT_ID)) {
            headers.add(AppConstants.TENANT_ID, servletRequest.getHeader(AppConstants.TENANT_ID));
        }
        if (!headers.containsKey(AppConstants.CATALOG_ID)){
            headers.add(AppConstants.CATALOG_ID, servletRequest.getHeader(AppConstants.CATALOG_ID));
        }
        headers.add(AppConstants.TRACE_ID, servletRequest.getHeader(AppConstants.TRACE_ID));
        return headers;
    }

}

