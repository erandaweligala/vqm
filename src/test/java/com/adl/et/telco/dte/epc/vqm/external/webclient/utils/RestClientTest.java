package com.adl.et.telco.dte.epc.vqm.external.webclient.utils;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.*;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;

import javax.servlet.http.HttpServletRequest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class RestClientTest {

    @Mock
    private RestTemplate restTemplate;

    @Mock
    private HttpServletRequest servletRequest;

    @InjectMocks
    private RestClient restClient;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.initMocks(this);
        System.out.println("############################################################################0%");
    }

    @Test
    void testPostRequest() {
        String url = "https://idte.axiatadigitallabs.com/api";
        Object requestBody = new Object();
        MultiValueMap<String, String> headers=new LinkedMultiValueMap<>();
        headers.add("Header1", "Test Http Header 1");
        headers.add("Header2", "Test Http Header 2");
        headers.add("Header3", "Test Http Header 3");
        headers.add("Header4", "Test Http Header 4");
        headers.add("Header5", "Test Http Header 5");
        HttpHeaders httpHeaders=new HttpHeaders(headers);
        httpHeaders.setContentType(MediaType.APPLICATION_JSON);
        when(servletRequest.getHeader(anyString())).thenReturn("value");
        ResponseEntity<String> responseEntity=new ResponseEntity<>("Mock response body",headers, HttpStatus.valueOf(202));
        when(restTemplate.exchange(anyString(), eq(HttpMethod.POST), any(HttpEntity.class), eq(String.class)))
                .thenReturn(responseEntity);

        HttpResponse<String> response = restClient.postRequest(url, requestBody, httpHeaders, String.class);

        assertEquals(responseEntity.getStatusCode(), response.getStatus());
        System.out.println("######################Test 1 Post Request Method#############################\n"+"Response Body:-"+response.getBody()+"\nResponse Status:-"+response.getStatus()
                +"\nResponse Code:-"+responseEntity.getStatusCodeValue()+"\nResponse Http Headers:-"+response.getHeaders()+"\n########################################################################20%");
        assertEquals(responseEntity.getBody(), response.getBody());
        assertEquals(responseEntity.getHeaders(), response.getHeaders());

        verify(servletRequest, times(4)).getHeader(anyString());
        verify(restTemplate, times(1)).exchange(anyString(), eq(HttpMethod.POST), any(HttpEntity.class), eq(String.class));
    }

    @Test
    void testPostRequestTwo() {
        when(servletRequest.getHeader(anyString())).thenReturn("value");
        String url = "https://idte.axiatadigitallabs.com/api";
        MultiValueMap<String, String> headers=new LinkedMultiValueMap<>();
        headers.add("Header1", "Test Http Header 1");
        headers.add("Header2", "Test Http Header 2");
        headers.add("Header3", "Test Http Header 3");
        headers.add("Header4", "Test Http Header 4");
        headers.add("Header5", "Test Http Header 5");
        HttpHeaders httpHeaders=new HttpHeaders(headers);
        Object requestBody = new Object();
        ParameterizedTypeReference<String> responseType = new ParameterizedTypeReference<String>() {};
        ResponseEntity<String> responseEntity=new ResponseEntity<>("Mock response body",headers, HttpStatus.valueOf(201));
        when(restTemplate.exchange(
                eq(url),
                eq(HttpMethod.POST),
                any(HttpEntity.class),
                eq(responseType)))
                .thenReturn(responseEntity);

        HttpResponse<String> response = restClient.postRequest(url, requestBody, httpHeaders, responseType);

        assertEquals(responseEntity.getStatusCode(), response.getStatus());
        System.out.println("######################Test 2 Post Request Method#############################\n"+"Response Body:-"+response.getBody()+"\nResponse Status:-"+response.getStatus()
                +"\nResponse Code:-"+responseEntity.getStatusCodeValue()+"\nResponse Http Headers:-"+response.getHeaders()+"\n########################################################################40%");
        assertEquals(responseEntity.getBody(), response.getBody());
        assertEquals(responseEntity.getHeaders(), response.getHeaders());

        verify(servletRequest, times(4)).getHeader(anyString());
        verify(restTemplate, times(1)).exchange(
                eq(url),
                eq(HttpMethod.POST),
                any(HttpEntity.class),
                eq(responseType));
    }

    @Test
    void testPatchRequest() {
        String url = "https://idte.axiatadigitallabs.com/api";
        MultiValueMap<String, String> headers=new LinkedMultiValueMap<>();
        headers.add("Header1", "Test Http Header 1");
        headers.add("Header2", "Test Http Header 2");
        headers.add("Header3", "Test Http Header 3");
        headers.add("Header4", "Test Http Header 4");
        headers.add("Header5", "Test Http Header 5");
        HttpHeaders httpHeaders=new HttpHeaders(headers);
        Object requestBody = new Object();
        ParameterizedTypeReference<String> responseType = new ParameterizedTypeReference<String>() {};
        //ResponseEntity<String> mockResponseEntity = ResponseEntity.ok().body("Mock response body");
        ResponseEntity<String> responseEntity=new ResponseEntity<>("Mock response body",headers, HttpStatus.valueOf(200));
        when(restTemplate.exchange(
                eq(url),
                eq(HttpMethod.PATCH),
                any(HttpEntity.class),
                eq(responseType)))
                .thenReturn(responseEntity);
        HttpResponse<String> response = restClient.patchRequest(url, requestBody, httpHeaders, responseType);
        assertEquals(responseEntity.getStatusCode(), response.getStatus());
        System.out.println("######################Test 3 Path Request Method#############################\n"+"Response Body:-"+response.getBody()+"\nResponse Status:-"+response.getStatus()
                +"\nResponse Code:-"+responseEntity.getStatusCodeValue()+"\nResponse Http Headers:-"+response.getHeaders()+"\n########################################################################60%");
        assertEquals(responseEntity.getBody(), response.getBody());
        assertEquals(responseEntity.getHeaders(), response.getHeaders());
    }

    @Test
    void testGetRequest() {
        String url = "https://idte.axiatadigitallabs.com/api";
        MultiValueMap<String, String> headers=new LinkedMultiValueMap<>();
        headers.add("Header1", "Test Http Header 1");
        headers.add("Header2", "Test Http Header 2");
        headers.add("Header3", "Test Http Header 3");
        headers.add("Header4", "Test Http Header 4");
        headers.add("Header5", "Test Http Header 5");
        HttpHeaders httpHeaders=new HttpHeaders(headers);
        ParameterizedTypeReference<String> responseType = new ParameterizedTypeReference<String>() {};
        ResponseEntity<String> responseEntity=new ResponseEntity<>("Mock response body",headers, HttpStatus.valueOf(200));
        when(restTemplate.exchange(
                eq(url),
                eq(HttpMethod.GET),
                any(HttpEntity.class),
                eq(responseType)))
                .thenReturn(responseEntity);
        HttpResponse<String> response = restClient.getRequest(url, httpHeaders, responseType);
        assertEquals(responseEntity.getStatusCode(), response.getStatus());
        System.out.println("######################Test 4 Get Request Method#############################\n"+"Response Body:-"+response.getBody()+"\nResponse Status:-"+response.getStatus()
                +"\nResponse Code:-"+responseEntity.getStatusCodeValue()+"\nResponse Http Headers:-"+response.getHeaders()+"\n########################################################################80%");
        assertEquals(responseEntity.getBody(), response.getBody());
        assertEquals(responseEntity.getHeaders(), response.getHeaders());
    }

    @Test
    void testPutRequest() {
        String url = "https://idte.axiatadigitallabs.com/api";
        MultiValueMap<String, String> headers=new LinkedMultiValueMap<>();
        headers.add("Header1", "Test Http Header 1");
        headers.add("Header2", "Test Http Header 2");
        headers.add("Header3", "Test Http Header 3");
        headers.add("Header4", "Test Http Header 4");
        headers.add("Header5", "Test Http Header 5");
        HttpHeaders httpHeaders=new HttpHeaders(headers);
        Object requestBody = new Object();
        ParameterizedTypeReference<String> responseType = new ParameterizedTypeReference<String>() {};
        ResponseEntity<String> responseEntity=new ResponseEntity<>("Mock response body",headers, HttpStatus.valueOf(200));
        when(restTemplate.exchange(
                eq(url),
                eq(HttpMethod.PUT),
                any(HttpEntity.class),
                eq(responseType)))
                .thenReturn(responseEntity);
        HttpResponse<String> response = restClient.putRequest(url,requestBody, httpHeaders, responseType);
        assertEquals(responseEntity.getStatusCode(), response.getStatus());
        System.out.println("######################Test 5 Put Request Method#############################\n"+"Response Body:-"+response.getBody()+"\nResponse Status:-"+response.getStatus()
                +"\nResponse Code:-"+responseEntity.getStatusCodeValue()+"\nResponse Http Headers:-"+response.getHeaders()+"\n########################################################################90%");
        assertEquals(responseEntity.getBody(), response.getBody());
        assertEquals(responseEntity.getHeaders(), response.getHeaders());

    }
    @Test
    void testHeadersWithNull() {
        String url = "https://idte.axiatadigitallabs.com/api";
        HttpHeaders httpHeaders=null;
        Object requestBody = new Object();
        ParameterizedTypeReference<String> responseType = new ParameterizedTypeReference<String>() {};
        ResponseEntity<String> responseEntity=new ResponseEntity<>("Mock response body",null, HttpStatus.valueOf(226));
        when(restTemplate.exchange(
                eq(url),
                eq(HttpMethod.PUT),
                any(HttpEntity.class),
                eq(responseType)))
                .thenReturn(responseEntity);
        HttpResponse<String> response = restClient.putRequest(url,requestBody, null, responseType);
        assertEquals(responseEntity.getStatusCode(), response.getStatus());
        System.out.println("######################Test 6 Headers With Null Method#############################\n"+"Response Body:-"+response.getBody()+"\nResponse Status:-"+response.getStatus()
                +"\nResponse Code:-"+responseEntity.getStatusCodeValue()+"\nResponse Http Headers:-"+response.getHeaders()+"\n########################################################################100%");
        assertEquals(responseEntity.getBody(), response.getBody());
        assertEquals(responseEntity.getHeaders(), response.getHeaders());

    }
}
