package com.adl.et.telco.dte.epc.vqm.external.webclient;

import com.adl.et.telco.dte.epc.vqm.application.exception.ApiResponseException;
import com.adl.et.telco.dte.epc.vqm.application.exception.ClientException;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.*;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.productoffering.ProductOfferingPrice;
import com.adl.et.telco.dte.epc.vqm.external.webclient.utils.HttpResponse;
import com.adl.et.telco.dte.epc.vqm.external.webclient.utils.RestClient;
import com.adl.et.telco.dte.epc.vqm.external.webclient.utils.SuccessResponse;
import com.adl.et.telco.dte.epc.vqm.external.webclient.utils.WebClientUtil;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.web.client.ResourceAccessException;

import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AdapterWebClientTest {

    @Mock
    private RestClient restClient;

    @Mock
    private WebClientUtil webClientUtil;

    @Mock
    private ObjectMapper objectMapper;
    @InjectMocks
    private AdapterWebClient adapterWebClient;

    @Test
    void getCategoryWithValidParams() {
        Map<String, Object> pathParams = new HashMap<>();
        Map<String, Object> queryParams = new HashMap<>();

        String tenantId = "testTenantId";

        CategoryWrapper categoryWrapper = new CategoryWrapper();
        categoryWrapper.setCategoryList(Collections.singletonList(new Category()));
        SuccessResponse<CategoryWrapper> successResponse = new SuccessResponse<>();
        successResponse.setData(categoryWrapper);
        HttpResponse<SuccessResponse<CategoryWrapper>> expectedResponse = new HttpResponse<>();
        expectedResponse.setBody(successResponse);

        when(webClientUtil.buildUlr(any(), anyMap(), anyMap()))
                .thenReturn("testInvokeUrl");
        when(restClient.getRequest(anyString(), any(HttpHeaders.class), any(ParameterizedTypeReference.class)))
                .thenReturn(expectedResponse);

        List<Category> actualCategories = adapterWebClient.getCategory(pathParams, queryParams, tenantId);

        assertEquals(expectedResponse.getBody().getData().getCategoryList(), actualCategories);
    }




    @Test
    void getCategoryWhenApiResponseExceptionOccurs() {
        Map<String, Object> pathParams = new HashMap<>();
        Map<String, Object> queryParams = new HashMap<>();

        String tenantId = "testTenantId";

        when(webClientUtil.buildUlr(any(), anyMap(), anyMap())).thenReturn("testInvokeUrl");
        when(restClient.getRequest(anyString(), any(HttpHeaders.class), any(ParameterizedTypeReference.class)))
                .thenThrow(new ApiResponseException(
                        "testMessage",
                        "testCode",
                        HttpStatus.BAD_REQUEST,
                        new Throwable()));

        assertThrows(ClientException.class, () -> adapterWebClient.getCategory(pathParams, queryParams, tenantId));
    }

    @Test
    void getCategoryWhenResourceAccessExceptionOccurs() {
        Map<String, Object> pathParams = new HashMap<>();
        Map<String, Object> queryParams = new HashMap<>();

        String tenantId = "testTenantId";

        when(webClientUtil.buildUlr(any(), anyMap(), anyMap())).thenReturn("testInvokeUrl");
        when(restClient.getRequest(anyString(), any(HttpHeaders.class), any(ParameterizedTypeReference.class)))
                .thenThrow(new ResourceAccessException(
                        "Test Exception",
                        new IOException()));

        assertThrows(ClientException.class, () -> adapterWebClient.getCategory(pathParams, queryParams, tenantId));
    }

    // getProductTemplates Tests

    @Test
    void getProductTemplatesTest() {
        Map<String, Object> pathParams = new HashMap<>();
        Map<String, Object> queryParams = new HashMap<>();

        String tenantId = "testTenantId";

        ProductTemplatesWrapper productTemplatesWrapper = new ProductTemplatesWrapper();
        productTemplatesWrapper.setProductTemplatesList(Collections.singletonList(new ProductTemplatesDto()));
        SuccessResponse<ProductTemplatesWrapper> successResponse = new SuccessResponse<>();
        successResponse.setData(productTemplatesWrapper);
        HttpResponse<SuccessResponse<ProductTemplatesWrapper>> expectedResponse = new HttpResponse<>();
        expectedResponse.setBody(successResponse);

        when(webClientUtil.buildUlr(any(), anyMap(), anyMap()))
                .thenReturn("testInvokeUrl");
        when(restClient.getRequest(anyString(), any(HttpHeaders.class), any(ParameterizedTypeReference.class)))
                .thenReturn(expectedResponse);

        List<ProductTemplatesDto> actualCategories = adapterWebClient.getProductTemplates(pathParams, queryParams, tenantId);

        assertEquals(expectedResponse.getBody().getData().getProductTemplatesList(), actualCategories);
    }

    @Test
    void getProductTemplatesWhenApiResponseExceptionOccurs() {
        Map<String, Object> pathParams = new HashMap<>();
        Map<String, Object> queryParams = new HashMap<>();

        String tenantId = "testTenantId";

        when(webClientUtil.buildUlr(any(), anyMap(), anyMap())).thenReturn("testInvokeUrl");
        when(restClient.getRequest(anyString(), any(HttpHeaders.class), any(ParameterizedTypeReference.class)))
                .thenThrow(new ApiResponseException(
                        "testMessage",
                        "testCode",
                        HttpStatus.BAD_REQUEST,
                        new Throwable()));

        assertThrows(ClientException.class, () -> adapterWebClient.getProductTemplates(pathParams, queryParams, tenantId));
    }

    //getProductOfferingPrice Tests
    @Test
    void getProductOfferingPriceTest() {
        Map<String, Object> pathParams = new HashMap<>();
        Map<String, Object> queryParams = new HashMap<>();

        String tenantId = "testTenantId";

        ProductOfferingPriceWrapper productOfferingPriceWrapper = new ProductOfferingPriceWrapper();
        productOfferingPriceWrapper.setProductOfferingPrices(Collections.singletonList(new ProductOfferingPrice()));
        SuccessResponse<ProductOfferingPriceWrapper> successResponse = new SuccessResponse<>();
        successResponse.setData(productOfferingPriceWrapper);
        HttpResponse<SuccessResponse<ProductOfferingPriceWrapper>> expectedResponse = new HttpResponse<>();
        expectedResponse.setBody(successResponse);

        when(webClientUtil.buildUlr(any(), anyMap(), anyMap()))
                .thenReturn("testInvokeUrl");
        when(restClient.getRequest(anyString(), any(HttpHeaders.class), any(ParameterizedTypeReference.class)))
                .thenReturn(expectedResponse);

        ProductOfferingPriceWrapper productOfferingPrice = adapterWebClient.getProductOfferingPrice(pathParams, queryParams);

        assertEquals(expectedResponse.getBody().getData().getProductOfferingPrices(), productOfferingPrice.getProductOfferingPrices());
    }

    @Test
    void getProductOfferingPriceWhenApiResponseExceptionOccurs() {
        Map<String, Object> pathParams = new HashMap<>();
        Map<String, Object> queryParams = new HashMap<>();

        String tenantId = "testTenantId";

        when(webClientUtil.buildUlr(any(), anyMap(), anyMap())).thenReturn("testInvokeUrl");
        when(restClient.getRequest(anyString(), any(HttpHeaders.class), any(ParameterizedTypeReference.class)))
                .thenThrow(new ApiResponseException(
                        "testMessage",
                        "testCode",
                        HttpStatus.BAD_REQUEST,
                        new Throwable()));

        assertThrows(ClientException.class, () -> adapterWebClient.getProductOfferingPrice(pathParams, queryParams));
    }

    @Test
    void getServiceCandidateWithValidParams() {
        HashMap<String, Object> pathParams = new HashMap<>();
        HashMap<String, Object> queryParams = new HashMap<>();

        String tenantId = "testTenantId";

        ServiceCandidateWrapper serviceCandidateWrapper = new ServiceCandidateWrapper();
        serviceCandidateWrapper.setServiceCandidate(Collections.singletonList(new ServiceCandidate()));
        SuccessResponse<ServiceCandidateWrapper> successResponse = new SuccessResponse<>();
        successResponse.setData(serviceCandidateWrapper);
        HttpResponse<SuccessResponse<ServiceCandidateWrapper>> expectedResponse = new HttpResponse<>();
        expectedResponse.setBody(successResponse);

        when(webClientUtil.buildUlr(any(), anyMap(), anyMap()))
                .thenReturn("testInvokeUrl");
        when(restClient.getRequest(anyString(), any(HttpHeaders.class), any(ParameterizedTypeReference.class)))
                .thenReturn(expectedResponse);

        List<ServiceCandidate> actualServiceCandidates = adapterWebClient.getServiceCandidate(pathParams, queryParams, tenantId);

        assertEquals(expectedResponse.getBody().getData().getServiceCandidate(), actualServiceCandidates);
    }

    @Test
    void getServiceCandidateWhenApiResponseExceptionOccurs() {
        HashMap<String, Object> pathParams = new HashMap<>();
        HashMap<String, Object> queryParams = new HashMap<>();

        String tenantId = "testTenantId";

        when(webClientUtil.buildUlr(any(), anyMap(), anyMap())).thenReturn("testInvokeUrl");
        when(restClient.getRequest(anyString(), any(HttpHeaders.class), any(ParameterizedTypeReference.class)))
                .thenThrow(new ApiResponseException(
                        "testMessage",
                        "testCode",
                        HttpStatus.BAD_REQUEST,
                        new Throwable()));

        assertThrows(ClientException.class, () -> adapterWebClient.getServiceCandidate(pathParams, queryParams, tenantId));
    }

    @Test
    void getResourceCandidateWithValidParams() {
        HashMap<String, Object> pathParams = new HashMap<>();
        HashMap<String, Object> queryParams = new HashMap<>();

        String tenantId = "testTenantId";

        ResourceCandidateWrapper resourceCandidateWrapper = new ResourceCandidateWrapper();
        resourceCandidateWrapper.setResourceCandidate(Collections.singletonList(new ResourceCandidate()));
        SuccessResponse<ResourceCandidateWrapper> successResponse = new SuccessResponse<>();
        successResponse.setData(resourceCandidateWrapper);
        HttpResponse<SuccessResponse<ResourceCandidateWrapper>> expectedResponse = new HttpResponse<>();
        expectedResponse.setBody(successResponse);

        when(webClientUtil.buildUlr(any(), anyMap(), anyMap()))
                .thenReturn("testInvokeUrl");
        when(restClient.getRequest(anyString(), any(HttpHeaders.class), any(ParameterizedTypeReference.class)))
                .thenReturn(expectedResponse);

        List<ResourceCandidate> actualResourceCandidates = adapterWebClient.getResourceCandidate(pathParams, queryParams, tenantId);

        assertEquals(expectedResponse.getBody().getData().getResourceCandidate(), actualResourceCandidates);
    }

    @Test
    void getResourceCandidateWhenApiResponseExceptionOccurs() {
        HashMap<String, Object> pathParams = new HashMap<>();
        HashMap<String, Object> queryParams = new HashMap<>();

        String tenantId = "testTenantId";

        when(webClientUtil.buildUlr(any(), anyMap(), anyMap())).thenReturn("testInvokeUrl");
        when(restClient.getRequest(anyString(), any(HttpHeaders.class), any(ParameterizedTypeReference.class)))
                .thenThrow(new ApiResponseException(
                        "testMessage",
                        "testCode",
                        HttpStatus.BAD_REQUEST,
                        new Throwable()));

        assertThrows(ClientException.class, () -> adapterWebClient.getResourceCandidate(pathParams, queryParams, tenantId));
    }

    @Test
    void getResourceCandidateWhenResourceAccessExceptionOccurs() {
        HashMap<String, Object> pathParams = new HashMap<>();
        HashMap<String, Object> queryParams = new HashMap<>();

        String tenantId = "testTenantId";

        when(webClientUtil.buildUlr(any(), anyMap(), anyMap())).thenReturn("testInvokeUrl");
        when(restClient.getRequest(anyString(), any(HttpHeaders.class), any(ParameterizedTypeReference.class)))
                .thenThrow(new ResourceAccessException(
                        "Test Exception",
                        new IOException()));

        assertThrows(ClientException.class, () -> adapterWebClient.getResourceCandidate(pathParams, queryParams, tenantId));
    }






    @Test
    void getChannelWithValidParams() {
        Map<String, Object> pathParams = new HashMap<>();
        Map<String, Object> queryParams = new HashMap<>();

        String tenantId = "testTenantId";

        ChannelWrapper channelWrapper = new ChannelWrapper();
        channelWrapper.setChannelList(Collections.singletonList(new Channel()));
        SuccessResponse<ChannelWrapper> successResponse = new SuccessResponse<>();
        successResponse.setData(channelWrapper);
        HttpResponse<SuccessResponse<ChannelWrapper>> expectedResponse = new HttpResponse<>();
        expectedResponse.setBody(successResponse);

        when(webClientUtil.buildUlr(any(), anyMap(), anyMap()))
                .thenReturn("testInvokeUrl");
        when(restClient.getRequest(anyString(), any(HttpHeaders.class), any(ParameterizedTypeReference.class)))
                .thenReturn(expectedResponse);

        List<Channel> actualChannels = adapterWebClient.getChannel(pathParams, queryParams, tenantId);

        assertEquals(expectedResponse.getBody().getData().getChannelList(), actualChannels);
    }


    @Test
    void getPlaceWithValidParams() {
        Map<String, Object> pathParams = new HashMap<>();
        Map<String, Object> queryParams = new HashMap<>();

        String tenantId = "testTenantId";

        PlaceWrapper placeWrapper = new PlaceWrapper();
        placeWrapper.setPlaceList(Collections.singletonList(new Place()));
        SuccessResponse<PlaceWrapper> successResponse = new SuccessResponse<>();
        successResponse.setData(placeWrapper);
        HttpResponse<SuccessResponse<PlaceWrapper>> expectedResponse = new HttpResponse<>();
        expectedResponse.setBody(successResponse);

        when(webClientUtil.buildUlr(any(), anyMap(), anyMap()))
                .thenReturn("testInvokeUrl");
        when(restClient.getRequest(anyString(), any(HttpHeaders.class), any(ParameterizedTypeReference.class)))
                .thenReturn(expectedResponse);

        List<Place> actualPlaces = adapterWebClient.getPlace(pathParams, queryParams, tenantId);

        assertEquals(expectedResponse.getBody().getData().getPlaceList(), actualPlaces);
    }


    @Test
    void getMarketSegmentWithValidParams() {
        Map<String, Object> pathParams = new HashMap<>();
        Map<String, Object> queryParams = new HashMap<>();

        String tenantId = "testTenantId";

        MarketSegmentWrapper marketSegmentWrapper = new MarketSegmentWrapper();
        marketSegmentWrapper.setMarketSegmentList(Collections.singletonList(new MarketSegment()));
        SuccessResponse<MarketSegmentWrapper> successResponse = new SuccessResponse<>();
        successResponse.setData(marketSegmentWrapper);
        HttpResponse<SuccessResponse<MarketSegmentWrapper>> expectedResponse = new HttpResponse<>();
        expectedResponse.setBody(successResponse);

        when(webClientUtil.buildUlr(any(), anyMap(), anyMap()))
                .thenReturn("testInvokeUrl");
        when(restClient.getRequest(anyString(), any(HttpHeaders.class), any(ParameterizedTypeReference.class)))
                .thenReturn(expectedResponse);

        List<MarketSegment> actualMarketSegments = adapterWebClient.getMarketSegment(pathParams, queryParams, tenantId);

        assertEquals(expectedResponse.getBody().getData().getMarketSegmentList(), actualMarketSegments);
    }

    @Test
    void getProductOfferingListValidParams() {
        Map<String, Object> pathParams = new HashMap<>();
        Map<String, Object> queryParams = new HashMap<>();

        ProductOfferingListWrapper productOfferingListWrapper = new ProductOfferingListWrapper();
        productOfferingListWrapper.setProductOffering(Collections.singletonList(new ProductOfferingList()));
        SuccessResponse<ProductOfferingListWrapper> successResponse = new SuccessResponse<>();
        successResponse.setData(productOfferingListWrapper);
        HttpResponse<SuccessResponse<ProductOfferingListWrapper>> expectedResponse = new HttpResponse<>();
        expectedResponse.setBody(successResponse);

        when(webClientUtil.buildUlr(any(), anyMap(), anyMap()))
                .thenReturn("testInvokeUrl");
        when(restClient.getRequest(anyString(), any(HttpHeaders.class), any(ParameterizedTypeReference.class)))
                .thenReturn(expectedResponse);

        List<ProductOfferingList> actualProductOfferings = adapterWebClient.getProductOfferingList(pathParams, queryParams);

        assertEquals(expectedResponse.getBody().getData().getProductOffering(), actualProductOfferings);
    }



}