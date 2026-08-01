package com.adl.et.telco.dte.epc.vqm.external.webclient.utils;

import org.junit.Before;
import org.junit.Test;

import java.util.HashMap;
import java.util.Map;

import static org.junit.Assert.assertEquals;

public class WebClientUtilTest {

    private WebClientUtil webClientUtil;

    @Before
    public void setUp() {
        webClientUtil = new WebClientUtil();
    }

    @Test
    public void testAddPathParamsToUrl() {
        String url = "http://example.com/{id}";
        Map<String, Object> params = new HashMap<>();
        params.put("id", 123);
        String expected = "http://example.com/123";
        assertEquals(expected, webClientUtil.addPathParamsToUrl(url, params));
    }

    @Test
    public void testAddQueryParamsToUrl() {
        String url = "http://example.com";
        Map<String, Object> params = new HashMap<>();
        params.put("param1", "value1");
        params.put("param2", "value2");
        String expected = "http://example.com?param1=value1&param2=value2";
        assertEquals(expected, webClientUtil.addQueryParamsToUrl(url, params));
    }

    @Test
    public void testBuildUlr() {
        String baseUrl = "http://example.com/{id}";
        Map<String, Object> pathParams = new HashMap<>();
        pathParams.put("id", 123);
        Map<String, Object> queryParams = new HashMap<>();
        queryParams.put("param1", "value1");
        queryParams.put("param2", "value2");
        String expected = "http://example.com/123?param1=value1&param2=value2";
        assertEquals(expected, webClientUtil.buildUlr(baseUrl, pathParams, queryParams));
    }

    @Test
    public void testBuildBaseUrl() {
        String baseUrl = "http://example.com";
        assertEquals(baseUrl, webClientUtil.buildBaseUrl(baseUrl));
    }

}
