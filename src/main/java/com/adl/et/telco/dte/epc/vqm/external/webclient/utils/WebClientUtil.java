package com.adl.et.telco.dte.epc.vqm.external.webclient.utils;

import org.springframework.stereotype.Component;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.Map;

@Component
public class WebClientUtil {

    /**
     * This method add query parameters to a given url string
     *
     * @param url
     * @param params
     * @return String url
     */
    public String addPathParamsToUrl(String url, Map<String, Object> params) {
        UriComponentsBuilder builder = UriComponentsBuilder.fromUriString(url);
        return builder.buildAndExpand(params).toUri().toString();
    }

    public String addQueryParamsToUrl(String url, Map<String, Object> params) {
        UriComponentsBuilder builder = UriComponentsBuilder.fromHttpUrl(url);

        params.forEach(builder::queryParam);
        return builder.build().toString();
    }


    /**
     * This method add path and query variables to a given proper url
     *
     * @param url
     * @param pathParams
     * @param queryParams
     * @return
     */
    public String buildUlr(String url, Map<String, Object> pathParams, Map<String, Object> queryParams) {
        return addQueryParamsToUrl(addPathParamsToUrl(url, pathParams), queryParams);
    }

    public String buildBaseUrl(String baseUrl) {
        return baseUrl;
    }

}
