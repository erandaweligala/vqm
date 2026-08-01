package com.adl.et.telco.dte.epc.vqm.external.webclient;

import com.adl.et.telco.dte.epc.vqm.application.constant.AppConstants;
import com.adl.et.telco.dte.epc.vqm.application.constant.ErrorConstants;
import com.adl.et.telco.dte.epc.vqm.application.exception.ApiResponseException;
import com.adl.et.telco.dte.epc.vqm.application.exception.ClientException;
import com.adl.et.telco.dte.epc.vqm.application.exception.ErrorField;
import com.adl.et.telco.dte.epc.vqm.application.transport.response.RelatedPartyWrapper;
import com.adl.et.telco.dte.epc.vqm.application.transport.response.ServiceSpecificationWrapper;
import com.adl.et.telco.dte.epc.vqm.domain.boundary.AdapterClientInterface;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.*;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.getproducttemplates.ProductSpecificationTemplatesWrapper;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.productoffering.ProductOfferingInfo;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.productoffering.Wrapper;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.productofferingprice.PricePlanInfoPlanNameWrapper;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.resourcecandidate.ResourceCandidateByIdWrapper;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.resourcecandidate.ResourceCandidateDTOWrapper;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.resourcecategory.ResourceCategoryByIdWrapper;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.resourcecategory.ResourceCategoryInfoWrapper;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.schema.ValueTypeClientResponseWrapper;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.service_candidate.ServiceCandidateByIdDTO;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.service_candidate.ServiceCandidateDTOWrapper;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.servicecategory.ServiceCategoryByIdWrapper;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.servicecategory.ServiceCategoryInfoWrapper;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.servicespecification.ServiceSpecification;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.work_flow_management.Process;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.work_flow_management.ProcessListWrapper;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.work_flow_management.ProcessWrapper;
import com.adl.et.telco.dte.epc.vqm.domain.meta_data.WorkFlowEntityWrapper;
import com.adl.et.telco.dte.epc.vqm.external.webclient.utils.HttpResponse;
import com.adl.et.telco.dte.epc.vqm.external.webclient.utils.RestClient;
import com.adl.et.telco.dte.epc.vqm.external.webclient.utils.SuccessResponse;
import com.adl.et.telco.dte.epc.vqm.external.webclient.utils.WebClientUtil;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.SneakyThrows;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.client.ResourceAccessException;

import java.util.*;

import static com.adl.et.telco.dte.epc.vqm.application.constant.AppConstants.*;


@Component
public class AdapterWebClient implements AdapterClientInterface {

    public static final Logger LOGGER = LogManager.getLogger(AdapterWebClient.class);
    public static final String RESOURCE_ACCESS_EXCEPTION_OCCURS_IN_GET_SERVICE_SPECIFICATION_API = "ResourceAccessException occurs in getServiceSpecification API ";
    public static final String API_RESPONSE_EXCEPTION_OCCURS_IN_GET_SERVICE_SPECIFICATION_API = "ApiResponseException occurs in getServiceSpecification API ";

    @Value("${adapter.ms.getCategory.url}")
    private String getCategoryUrl;

    @Value("${adapter.ms.getCategoryInfo.url}")
    private String getGetCategoryInfoUrl;


    @Value("${adapter.ms.getProductTemplates.url}")
    private String getProductTemplatesUrl;

    @Value("${adapter.ms.getProductTemplatesSpec.url}")
    private String getProductTemplatesSpecUrl;


    @Value("${adapter.ms.getProductOfferingPrice.url}")
    private String getProductOfferingPriceUrl;

    @Value("${adapter.ms.getServiceCandidate.url}")
    private String getServiceCandidateUrl;

    @Value("${adapter.ms.getServiceCandidatesList.url}")
    private String getGetServiceCandidatesListUrl;

    @Value("${adapter.ms.getResourceCandidatesList.url}")
    private String getGetResourceCandidatesListUrl;

    @Value("${adapter.ms.getServiceCandidateById.url}")
    private String getServiceCandidateByIdUrl;

    @Value("${adapter.ms.getResourceCandidate.url}")
    private String getResourceCandidateUrl;

    @Value("${adapter.ms.getProductSpecification.url}")
    private String getProductSpecificationUrl;

    @Value("${adapter.ms.getProductOfferingList.url}")
    private String getProductOfferingListUrl;

    @Value("${adapter.ms.getAttachOfferingList.url}")
    private String getAttachOfferingListUrl;

    @Value("${adapter.ms.getCatalogInfo.url}")
    private String getCatalogInfoUrl;

    @Value("${adapter.ms.getProductOffering.url}")
    private String getProductOfferingUrl;

    @Value("${adapter.ms.getProductOfferingById.url}")
    private String getProductOfferingByIdUrl;

    @Value("${adapter.ms.getProductSpecificationById.url}")
    private String getProductSpecificationByIdUrl;

    @Value("${adapter.ms.getPlaces.url}")
    private String getPlaceUrl;

    @Value("${adapter.ms.getChannels.url}")
    private String getChannelUrl;

    @Value("${adapter.ms.getMarketSegments.url}")
    private String getMarketSegmentUrl;

    @Value("${adapter.ms.getPricePlanInfo.url}")
    private String getPricePlanInfoUrl;

    @Value("${adapter.ms.searchPricePlanInfo.url}")
    private String searchPricePlanInfoUrl;

    @Value("${adapter.ms.getProductOfferingPriceById.url}")
    private String getGetProductOfferingPriceByIdUrl;

    @Value("${adapter.ms.getServiceSpecifications.url}")
    private String getServiceSpecificationsUrl;

    @Value("${adapter.ms.getResourceSpecifications.url}")
    private String getResourceSpecificationsUrl;

    @Value("${adapter.ms.getResourceCandidateInfo.url}")
    private String getResourceCandidateInfoUrl;

    @Value("${adapter.ms.getResourceCategoryInfo.url}")
    private String getResourceCategoryInfoUrl;

    @Value("${adapter.ms.getResourceCandidateById.url}")
    private String getResourceCandidateByIdUrl;

    @Value("${adapter.ms.getResourceCategoryById.url}")
    private String getResourceCategoryByIdUrl;

    @Value("${adapter.ms.getResourceSpecificationById.url}")
    private String getResourceSpecificationByIdUrl;
    @Value("${adapter.ms.getRelatedPartyMetaData.url}")
    private String getRelatedPartyMetaDataUrl;

    @Value("${adapter.ms.getValueTypes.url}")
    private String getValueTypesUrl;

    @Value("${adapter.ms.getProcessById.url}")
    String getProcessByIdUri;

    @Value("${adapter.ms.getAllProcess.url}")
    String getAllProcessUri;

    @Value("${wrf.get.fedWorkFlow}")
    String getFedWorkFlowUri;

    @Value("${adapter.ms.getServiceCategoryById.url}")
    private String getServiceCategoryByIdUrl;

    @Value("${adapter.ms.getServiceCategoryInfo.url}")
    private String getServiceCategoryInfoUrl;

    private final RestClient restClient;
    private final WebClientUtil webClientUtil;
    private final ObjectMapper objectMapper;

    public AdapterWebClient(RestClient restClient, WebClientUtil webClientUtil, ObjectMapper objectMapper) {
        this.restClient = restClient;
        this.webClientUtil = webClientUtil;
        this.objectMapper = objectMapper;
    }


    /**
     * Retrieves a list of categories based on the specified path parameters and query parameters.
     *
     * @param pathParams  The path parameters to be included in the request URL.
     * @param queryParams The query parameters to be included in the request URL.
     * @return A list of Category objects
     */
    @SneakyThrows
    public List<Category> getCategory(final Map<String, Object> pathParams, final Map<String, Object> queryParams, String tenantId) {

        HttpResponse<SuccessResponse<CategoryWrapper>> response;
        ParameterizedTypeReference<SuccessResponse<CategoryWrapper>> responseType = new ParameterizedTypeReference<>() {
        };

        HttpHeaders headers = new HttpHeaders();
        headers.add(AppConstants.TENANT_ID, tenantId);

        String invokeUrl = webClientUtil.buildUlr(getCategoryUrl, pathParams, queryParams);
        try {
            response = restClient.getRequest(
                    invokeUrl,
                    headers,
                    responseType
            );

        } catch (ApiResponseException ex) {
            LOGGER.error("ApiResponseException occur when calling getCategory", ex);
            String message = filterOutExceptionMessage(ex);
            throw new ClientException(message, ErrorConstants.COMMON_API_RESPONSE_EXCEPTION_CODE, ErrorConstants.ADAPTER_API_CALL_FAILED, ErrorField.of(null, null, ErrorConstants.ERROR_GETTING_CATEGORY), ex.getStatus(), ex);
        } catch (ResourceAccessException ex) {
            LOGGER.error("ApiResponseException occur when calling getCategory", ex);
            throw new ClientException(ErrorConstants.ERROR_GETTING_CATEGORY, ErrorConstants.ERROR_GETTING_CATEGORY_CODE, ErrorConstants.ADAPTER_API_CALL_FAILED, ErrorField.of(ErrorConstants.ERROR_GETTING_CATEGORY_CODE, null, ErrorConstants.ERROR_GETTING_CATEGORY), HttpStatus.INTERNAL_SERVER_ERROR, ex);
        }

        return response.getBody().getData().getCategoryList();
    }


    /**
     * Retrieves a list of categories based on the specified  query parameters.
     * The list will be retrieved according to the given id in the request parameter
     *
     * @param queryParams The query parameters to be included in the request URL.
     * @return A list of Category Info object
     */

    @SneakyThrows
    public CategoryInfoWrapper getCategoryInfo(final Map<String, Object> pathParams, final Map<String, Object> queryParams) {

        HttpResponse<SuccessResponse<CategoryInfoWrapper>> response;
        ParameterizedTypeReference<SuccessResponse<CategoryInfoWrapper>> responseType = new ParameterizedTypeReference<>() {
        };


        String invokeUrl = webClientUtil.buildUlr(getGetCategoryInfoUrl, pathParams, queryParams);
        try {
            response = restClient.getRequest(
                    invokeUrl,
                    null,
                    responseType
            );

        } catch (ApiResponseException ex) {
            LOGGER.error("ApiResponseException occur when calling getCategory", ex);
            String message = filterOutExceptionMessage(ex);
            throw new ClientException(message, ErrorConstants.COMMON_API_RESPONSE_EXCEPTION_CODE, ErrorConstants.ADAPTER_API_CALL_FAILED, ErrorField.of(null, null, ErrorConstants.ERROR_GETTING_CATEGORY), ex.getStatus(), ex);
        } catch (ResourceAccessException ex) {
            LOGGER.error("ApiResponseException occur when calling getCategory", ex);
            throw new ClientException(ErrorConstants.ERROR_GETTING_CATEGORY, ErrorConstants.ERROR_GETTING_CATEGORY_CODE, ErrorConstants.ADAPTER_API_CALL_FAILED, ErrorField.of(ErrorConstants.ERROR_GETTING_CATEGORY_CODE, null, ErrorConstants.ERROR_GETTING_CATEGORY), HttpStatus.INTERNAL_SERVER_ERROR, ex);
        }

        return response.getBody().getData();
    }


    /**
     * Retrieves a list of product templates based on the specified path parameters and query parameters
     *
     * @param pathParams  The path parameters to be included in the request URL
     * @param queryParams The query parameters to be included in the request URL
     * @return A list of ProductTemplatesDto objects
     */
    @SneakyThrows
    public List<ProductTemplatesDto> getProductTemplates(final Map<String, Object> pathParams, final Map<String, Object> queryParams, String tenantId) {

        HttpResponse<SuccessResponse<ProductTemplatesWrapper>> response;
        ParameterizedTypeReference<SuccessResponse<ProductTemplatesWrapper>> responseType = new ParameterizedTypeReference<>() {
        };

        HttpHeaders headers = new HttpHeaders();
        headers.add(AppConstants.TENANT_ID, tenantId);

        String invokeUrl = webClientUtil.buildUlr(getProductTemplatesUrl, pathParams, queryParams);
        try {
            response = restClient.getRequest(
                    invokeUrl,
                    headers,
                    responseType
            );

        } catch (ApiResponseException ex) {
            LOGGER.error("ApiResponseException occur when calling getProductTemplates", ex);
            String message = filterOutExceptionMessage(ex);
            throw new ClientException(message, ErrorConstants.COMMON_API_RESPONSE_EXCEPTION_CODE, ErrorConstants.ADAPTER_API_CALL_FAILED, ErrorField.of(null, null, ErrorConstants.ERROR_GETTING_PRODUCT_TEMPLATES), ex.getStatus(), ex);
        } catch (ResourceAccessException ex) {
            LOGGER.error("ApiResponseException occur when calling getProductTemplates", ex);
            throw new ClientException(ErrorConstants.ERROR_GETTING_PRODUCT_TEMPLATES, ErrorConstants.ERROR_GETTING_PRODUCT_TEMPLATE_CODE, ErrorConstants.ADAPTER_API_CALL_FAILED, ErrorField.of(ErrorConstants.ERROR_GETTING_PRODUCT_TEMPLATE_CODE, null, ErrorConstants.ERROR_GETTING_PRODUCT_TEMPLATES), HttpStatus.INTERNAL_SERVER_ERROR, ex);
        }

        return response.getBody().getData().getProductTemplatesList();
    }


    /**
     * Retrieves a list of product offering price based on the specified path parameters and query parameters
     *
     * @param pathParams  The path parameters to be included in the request URL
     * @param queryParams The query parameters to be included in the request URL
     * @return A list of ProductOfferingPrice objects
     */
    @SneakyThrows
    public ProductOfferingPriceWrapper getProductOfferingPrice(final Map<String, Object> pathParams, final Map<String, Object> queryParams) {
        LOGGER.info("client call started in getProductOfferingPrice");
        if (LOGGER.isDebugEnabled()) {
            LOGGER.info("client call completed in getProductOfferingPrice | pathParams={} | queryParams={}", objectMapper.writeValueAsString(pathParams), objectMapper.writeValueAsString(queryParams));
        }
        HttpResponse<SuccessResponse<ProductOfferingPriceWrapper>> response;
        ParameterizedTypeReference<SuccessResponse<ProductOfferingPriceWrapper>> responseType = new ParameterizedTypeReference<>() {
        };
        ProductOfferingPriceWrapper productOfferingPriceWrapper = new ProductOfferingPriceWrapper();
        HttpHeaders headers = new HttpHeaders();
        String invokeUrl = webClientUtil.buildUlr(getProductOfferingPriceUrl, pathParams, queryParams);
        LOGGER.info("client call started in getProductOfferingPrice | invokeUrl={}", invokeUrl);
        try {
            response = restClient.getRequest(
                    invokeUrl,
                    headers,
                    responseType
            );
        } catch (ApiResponseException ex) {
            LOGGER.error("ApiResponseException occur when calling getProductOfferingPrice", ex);
            String message = filterOutExceptionMessage(ex);
            throw new ClientException(message, ErrorConstants.COMMON_API_RESPONSE_EXCEPTION_CODE, ErrorConstants.ADAPTER_API_CALL_FAILED, ErrorField.of(null, null, ErrorConstants.ERROR_GETTING_PRODUCT_OFFERING_PRICE), ex.getStatus(), ex);
        } catch (ResourceAccessException ex) {
            LOGGER.error("ResourceAccessException occur when calling getProductOfferingPrice", ex);
            throw new ClientException(ErrorConstants.ERROR_GETTING_PRODUCT_OFFERING_PRICE, ErrorConstants.ERROR_GETTING_PRODUCT_OFFERING_PRICE_CODE, ErrorConstants.ADAPTER_API_CALL_FAILED, ErrorField.of(ErrorConstants.ERROR_GETTING_PRODUCT_OFFERING_PRICE_CODE, null, ErrorConstants.ERROR_GETTING_PRODUCT_OFFERING_PRICE), HttpStatus.INTERNAL_SERVER_ERROR, ex);
        }
        LOGGER.info("Client call completed in getProductOfferingPrice");
        productOfferingPriceWrapper.setProductOfferingPrices(response.getBody().getData().getProductOfferingPrices());
        productOfferingPriceWrapper.setCount(response.getBody().getTotalCount());
        return productOfferingPriceWrapper;
    }


    /**
     * Retrieves a list of service candidates based on the specified path parameters and query parameters
     *
     * @param pathParams  The path parameters to be included in the request URL
     * @param queryParams The query parameters to be included in the request URL
     * @return A list of ServiceCandidate objects
     */
    @SneakyThrows
    @Override
    public List<ServiceCandidate> getServiceCandidate(HashMap<String, Object> pathParams, Map<String, Object> queryParams, String tenantId) {
        LOGGER.info("client call started in getServiceCandidate | tenantId={}", tenantId);
        if (LOGGER.isDebugEnabled()) {
            LOGGER.debug("client call started in getServiceCandidate | tenantId={} | pathParams={} | queryParams={}", tenantId, Objects.nonNull(pathParams) ? objectMapper.writeValueAsString(pathParams) : null, Objects.nonNull(queryParams) ? objectMapper.writeValueAsString(queryParams) : null);
        }
        HttpResponse<SuccessResponse<ServiceCandidateWrapper>> response;
        ParameterizedTypeReference<SuccessResponse<ServiceCandidateWrapper>> responseType = new ParameterizedTypeReference<>() {
        };

        HttpHeaders headers = new HttpHeaders();
        headers.add(AppConstants.TENANT_ID, tenantId);

        String invokeUrl = webClientUtil.buildUlr(getServiceCandidateUrl, pathParams, queryParams);
        try {
            LOGGER.info("client call started in getServiceCandidate | tenantId={} | invokeUrl={}", tenantId, invokeUrl);
            response = restClient.getRequest(
                    invokeUrl,
                    headers,
                    responseType
            );
            LOGGER.info("getServiceCandidate client call finished | response={}", response);
        } catch (ApiResponseException ex) {
            LOGGER.error("ApiResponseException occur when calling getServiceCandidate", ex);
            String message = filterOutExceptionMessage(ex);
            throw new ClientException(message, ErrorConstants.COMMON_API_RESPONSE_EXCEPTION_CODE, ErrorConstants.ADAPTER_API_CALL_FAILED, ErrorField.of(null, null, ErrorConstants.ERROR_GETTING_SERVICE_CANDIDATE), ex.getStatus(), ex);
        } catch (ResourceAccessException ex) {
            LOGGER.error("ApiResponseException occur when calling getServiceCandidate", ex);
            throw new ClientException(ErrorConstants.ERROR_GETTING_SERVICE_CANDIDATE, ErrorConstants.ERROR_GETTING_SERVICE_CANDIDATE_CODE, ErrorConstants.ADAPTER_API_CALL_FAILED, ErrorField.of(ErrorConstants.ERROR_GETTING_SERVICE_CANDIDATE_CODE, null, ErrorConstants.ERROR_GETTING_SERVICE_CANDIDATE), HttpStatus.INTERNAL_SERVER_ERROR, ex);
        }

        return response.getBody().getData().getServiceCandidate();
    }


    /**
     * Retrieves a list of resource candidates based on the specified path parameters and query parameters
     *
     * @param pathParams  The path parameters to be included in the request URL
     * @param queryParams The query parameters to be included in the request URL
     * @param tenantId    the ID of the tenant
     * @return A list of ResourceCandidate objects
     */
    @SneakyThrows
    @Override
    public List<ResourceCandidate> getResourceCandidate(HashMap<String, Object> pathParams, Map<String, Object> queryParams, String tenantId) {
        LOGGER.info("client call started in getResourceCandidate | tenantId={}", tenantId);
        if (LOGGER.isDebugEnabled()) {
            LOGGER.debug("client call started in getResourceCandidate | tenantId={} | pathParams={} | queryParams={}", tenantId, Objects.nonNull(pathParams) ? objectMapper.writeValueAsString(pathParams) : null, Objects.nonNull(queryParams) ? objectMapper.writeValueAsString(queryParams) : null);
        }
        HttpResponse<SuccessResponse<ResourceCandidateWrapper>> response;
        ParameterizedTypeReference<SuccessResponse<ResourceCandidateWrapper>> responseType = new ParameterizedTypeReference<>() {
        };

        HttpHeaders headers = new HttpHeaders();
        headers.add(AppConstants.TENANT_ID, tenantId);

        String invokeUrl = webClientUtil.buildUlr(getResourceCandidateUrl, pathParams, queryParams);
        try {
            LOGGER.info("client call started in getResourceCandidate | tenantId={} | invokeUrl={}", tenantId, invokeUrl);
            response = restClient.getRequest(
                    invokeUrl,
                    headers,
                    responseType
            );
            LOGGER.info("getResourceCandidate client call finished | response={}", response);
        } catch (ApiResponseException ex) {
            LOGGER.error("ApiResponseException occur when calling getResourceCandidate", ex);
            String message = filterOutExceptionMessage(ex);
            throw new ClientException(message, ErrorConstants.COMMON_API_RESPONSE_EXCEPTION_CODE, ErrorConstants.ADAPTER_API_CALL_FAILED, ErrorField.of(null, null, ErrorConstants.ERROR_GETTING_RESOURCE_CANDIDATE), ex.getStatus(), ex);
        } catch (ResourceAccessException ex) {
            LOGGER.error("ApiResponseException occur when calling getResourceCandidate", ex);
            throw new ClientException(ErrorConstants.ERROR_GETTING_RESOURCE_CANDIDATE, ErrorConstants.ERROR_GETTING_RESOURCE_CANDIDATE_CODE, ErrorConstants.ADAPTER_API_CALL_FAILED, ErrorField.of(ErrorConstants.ERROR_GETTING_RESOURCE_CANDIDATE_CODE, null, ErrorConstants.ERROR_GETTING_RESOURCE_CANDIDATE), HttpStatus.INTERNAL_SERVER_ERROR, ex);
        }

        return response.getBody().getData().getResourceCandidate();
    }


    /**
     * Retrieves a ProductSpecification object based on the specified path parameters and query parameters
     *
     * @param pathParams  The path parameters to be included in the request URL
     * @param queryParams The query parameters to be included in the request URL
     * @param tenantId    the ID of the tenant
     * @return A ProductSpecification object
     */


    @Override
    public ProductSpecificationDto getProductSpecification(Map<String, Object> pathParams, Map<String, Object> queryParams, String tenantId) {
        HttpResponse<SuccessResponse<ProductSpecificationWrapper>> response;
        ParameterizedTypeReference<SuccessResponse<ProductSpecificationWrapper>> responseType = new ParameterizedTypeReference<>() {
        };

        HttpHeaders headers = new HttpHeaders();
        headers.add(AppConstants.TENANT_ID, tenantId);

        String invokeUrl = webClientUtil.buildUlr(getProductSpecificationUrl, pathParams, queryParams);

        try {
            response = restClient.getRequest(
                    invokeUrl,
                    headers,
                    responseType
            );

        } catch (ApiResponseException ex) {
            LOGGER.error("ApiResponseException occur when calling getProductSpecification", ex);
            String message = filterOutExceptionMessage(ex);
            throw new ClientException(message, ErrorConstants.COMMON_API_RESPONSE_EXCEPTION_CODE, ErrorConstants.ADAPTER_API_CALL_FAILED, ErrorField.of(null, null, ErrorConstants.ERROR_GETTING_PRODUCT_SPECIFICATION), ex.getStatus(), ex);
        } catch (ResourceAccessException ex) {
            LOGGER.error("ApiResponseException occur when calling getProductSpecification", ex);
            throw new ClientException(ErrorConstants.ERROR_GETTING_PRODUCT_SPECIFICATION, ErrorConstants.ERROR_GETTING_PRODUCT_SPECIFICATION_CODE, ErrorConstants.ADAPTER_API_CALL_FAILED, ErrorField.of(ErrorConstants.ERROR_GETTING_PRODUCT_SPECIFICATION_CODE, null, ErrorConstants.ERROR_GETTING_PRODUCT_SPECIFICATION), HttpStatus.INTERNAL_SERVER_ERROR, ex);
        }

        return response.getBody().getData().getProductSpecification();
    }

    @SneakyThrows
    public List<ProductOfferingList> getProductOfferingList(final Map<String, Object> pathParams, final Map<String, Object> queryParams) {

        HttpResponse<SuccessResponse<ProductOfferingListWrapper>> response;
        ParameterizedTypeReference<SuccessResponse<ProductOfferingListWrapper>> responseType = new ParameterizedTypeReference<>() {
        };

        HttpHeaders headers = new HttpHeaders();


        String invokeUrl = webClientUtil.buildUlr(getProductOfferingListUrl, pathParams, queryParams);
        try {
            response = restClient.getRequest(
                    invokeUrl,
                    headers,
                    responseType
            );

            LOGGER.info("Response before return: {}", response.getBody());

        } catch (ApiResponseException ex) {
            LOGGER.error("ApiResponseException occur when calling getProductOfferingList", ex);
            String message = filterOutExceptionMessage(ex);
            throw new ClientException(message, ErrorConstants.COMMON_API_RESPONSE_EXCEPTION_CODE, ErrorConstants.ADAPTER_API_CALL_FAILED, ErrorField.of(null, null, ErrorConstants.ERROR_GETTING_PRODUCT_OFFERING_LIST), ex.getStatus(), ex);
        } catch (ResourceAccessException ex) {
            throw new ClientException(ErrorConstants.ERROR_GETTING_PRODUCT_OFFERING_LIST, ErrorConstants.ERROR_GETTING_PRODUCT_OFFERING_LIST_CODE, ErrorConstants.ADAPTER_API_CALL_FAILED, ErrorField.of(ErrorConstants.ERROR_GETTING_PRODUCT_OFFERING_LIST_CODE, null, ErrorConstants.ERROR_GETTING_PRODUCT_OFFERING_LIST), HttpStatus.INTERNAL_SERVER_ERROR, ex);
        }

        return response.getBody().getData().getProductOffering();
    }


    @SneakyThrows
    public List<Place> getPlace(final Map<String, Object> pathParams, final Map<String, Object> queryParams, String tenantId) {

        HttpHeaders httpHeaders = new HttpHeaders();
        httpHeaders.add(AppConstants.TENANT_ID, tenantId);

        HttpResponse<SuccessResponse<PlaceWrapper>> response;
        ParameterizedTypeReference<SuccessResponse<PlaceWrapper>> responseType = new ParameterizedTypeReference<>() {
        };

        String invokeUrl = webClientUtil.buildUlr(getPlaceUrl, pathParams, queryParams);
        try {
            response = restClient.getRequest(
                    invokeUrl,
                    httpHeaders,
                    responseType
            );

        } catch (ApiResponseException ex) {
            LOGGER.error("ApiResponseException occur when calling getPlace", ex);
            String message = filterOutExceptionMessage(ex);
            throw new ClientException(message, ErrorConstants.COMMON_API_RESPONSE_EXCEPTION_CODE, ErrorConstants.ADAPTER_API_CALL_FAILED, ErrorField.of(null, null, ErrorConstants.ERROR_GETTING_PLACE), ex.getStatus(), ex);
        } catch (ResourceAccessException ex) {
            LOGGER.error("ApiResponseException occur when calling getPlace", ex);
            throw new ClientException(ErrorConstants.ERROR_GETTING_PLACE, ErrorConstants.ERROR_GETTING_PLACE_CODE, ErrorConstants.ADAPTER_API_CALL_FAILED, ErrorField.of(ErrorConstants.ERROR_GETTING_PLACE_CODE, null, ErrorConstants.ERROR_GETTING_PLACE), HttpStatus.INTERNAL_SERVER_ERROR, ex);
        }


        return response.getBody().getData().getPlaceList();
    }


    @SneakyThrows
    public List<Channel> getChannel(final Map<String, Object> pathParams, final Map<String, Object> queryParams, String tenantId) {

        HttpHeaders httpHeaders = new HttpHeaders();
        httpHeaders.add(AppConstants.TENANT_ID, tenantId);

        HttpResponse<SuccessResponse<ChannelWrapper>> response;
        ParameterizedTypeReference<SuccessResponse<ChannelWrapper>> responseType = new ParameterizedTypeReference<>() {
        };

        String invokeUrl = webClientUtil.buildUlr(getChannelUrl, pathParams, queryParams);
        try {
            response = restClient.getRequest(
                    invokeUrl,
                    httpHeaders,
                    responseType
            );

        } catch (ApiResponseException ex) {
            LOGGER.error("ApiResponseException occur when calling getChannel", ex);
            String message = filterOutExceptionMessage(ex);
            throw new ClientException(message, ErrorConstants.COMMON_API_RESPONSE_EXCEPTION_CODE, ErrorConstants.ADAPTER_API_CALL_FAILED, ErrorField.of(null, null, ErrorConstants.ERROR_GETTING_CHANNEL), ex.getStatus(), ex);
        } catch (ResourceAccessException ex) {
            LOGGER.error("ApiResponseException occur when calling getChannel", ex);
            throw new ClientException(ErrorConstants.ERROR_GETTING_CHANNEL, ErrorConstants.ERROR_GETTING_CHANNEL_CODE, ErrorConstants.ADAPTER_API_CALL_FAILED, ErrorField.of(ErrorConstants.ERROR_GETTING_CHANNEL_CODE, null, ErrorConstants.ERROR_GETTING_CHANNEL), HttpStatus.INTERNAL_SERVER_ERROR, ex);
        }


        return response.getBody().getData().getChannelList();
    }

    @SneakyThrows
    public List<MarketSegment> getMarketSegment(final Map<String, Object> pathParams, final Map<String, Object> queryParams, String tenantId) {

        HttpHeaders httpHeaders = new HttpHeaders();
        httpHeaders.add(AppConstants.TENANT_ID, tenantId);

        HttpResponse<SuccessResponse<MarketSegmentWrapper>> response;
        ParameterizedTypeReference<SuccessResponse<MarketSegmentWrapper>> responseType = new ParameterizedTypeReference<>() {
        };

        String invokeUrl = webClientUtil.buildUlr(getMarketSegmentUrl, pathParams, queryParams);
        try {
            response = restClient.getRequest(
                    invokeUrl,
                    httpHeaders,
                    responseType
            );

        } catch (ApiResponseException ex) {
            LOGGER.error("ApiResponseException occur when calling getMarketSegment", ex);
            String message = filterOutExceptionMessage(ex);
            throw new ClientException(message, ErrorConstants.COMMON_API_RESPONSE_EXCEPTION_CODE, ErrorConstants.ADAPTER_API_CALL_FAILED, ErrorField.of(null, null, ErrorConstants.ERROR_GETTING_MARKET_SEGMENT), ex.getStatus(), ex);
        } catch (ResourceAccessException ex) {
            LOGGER.error("ApiResponseException occur when calling getMarketSegment", ex);
            throw new ClientException(ErrorConstants.ERROR_GETTING_MARKET_SEGMENT, ErrorConstants.ERROR_GETTING_MARKET_SEGMENT_CODE, ErrorConstants.ADAPTER_API_CALL_FAILED, ErrorField.of(ErrorConstants.ERROR_GETTING_MARKET_SEGMENT_CODE, null, ErrorConstants.ERROR_GETTING_MARKET_SEGMENT), HttpStatus.INTERNAL_SERVER_ERROR, ex);
        }

        return response.getBody().getData().getMarketSegmentList();
    }


    @SneakyThrows
    public ProductOfferingDtoWrapper getProductOfferingsDto(final Map<String, Object> pathParams, final Map<String, Object> queryParams) {

        HttpResponse<SuccessResponse<ProductOfferingDtoWrapper>> response;
        ParameterizedTypeReference<SuccessResponse<ProductOfferingDtoWrapper>> responseType = new ParameterizedTypeReference<>() {
        };

        String invokeUrl = webClientUtil.buildUlr(getProductOfferingUrl, pathParams, queryParams);
        try {
            response = restClient.getRequest(
                    invokeUrl,
                    null,
                    responseType
            );

        } catch (ApiResponseException ex) {
            LOGGER.error("ApiResponseException occur when calling getProductOffering", ex);
            String message = filterOutExceptionMessage(ex);
            throw new ClientException(message, ErrorConstants.COMMON_API_RESPONSE_EXCEPTION_CODE, ErrorConstants.ADAPTER_API_CALL_FAILED, ErrorField.of(null, null, ErrorConstants.ERROR_GETTING_PRODUCT_OFFERING), ex.getStatus(), ex);
        } catch (ResourceAccessException ex) {
            LOGGER.error("ApiResponseException occur when calling getProductOffering", ex);
            throw new ClientException(ErrorConstants.ERROR_GETTING_PRODUCT_OFFERING, ErrorConstants.ERROR_GETTING_PRODUCT_OFFERING_CODE, ErrorConstants.ADAPTER_API_CALL_FAILED, ErrorField.of(ErrorConstants.ERROR_GETTING_PRODUCT_OFFERING_CODE, null, ErrorConstants.ERROR_GETTING_PRODUCT_OFFERING), HttpStatus.INTERNAL_SERVER_ERROR, ex);
        }

        return response.getBody().getData();
    }

    /**
     * Retrieves the attachOffering for the given ID and tenant ID.
     *
     * @param pathParams  The path parameters to be included in the request URL
     * @param queryParams The query parameters to be included in the request URL
     * @return the AttachOfferingList object containing the retrieved price plan information
     */

    @Override
    public List<AttachOfferingList> getAttachOfferingListDto(Map<String, Object> pathParams, Map<String, Object> queryParams) {
        HttpResponse<SuccessResponse<AttachOfferingListWrapper>> response;
        ParameterizedTypeReference<SuccessResponse<AttachOfferingListWrapper>> responseType = new ParameterizedTypeReference<>() {
        };

        String invokeUrl = webClientUtil.buildUlr(getAttachOfferingListUrl, pathParams, queryParams);

        try {
            response = restClient.getRequest(
                    invokeUrl,
                    null,
                    responseType
            );

        } catch (ApiResponseException ex) {
            LOGGER.error("ApiResponseException occur when calling getAttachOfferingListDto", ex);
            String message = filterOutExceptionMessage(ex);
            throw new ClientException(message, ErrorConstants.COMMON_API_RESPONSE_EXCEPTION_CODE, ErrorConstants.ADAPTER_API_CALL_FAILED, ErrorField.of(null, null, ErrorConstants.ERROR_GETTING_ATTACH_OFFERING_LIST), ex.getStatus(), ex);
        } catch (ResourceAccessException ex) {
            LOGGER.error("ApiResponseException occur when calling getAttachOfferingListDto", ex);
            throw new ClientException(ErrorConstants.ERROR_GETTING_ATTACH_OFFERING_LIST, ErrorConstants.ERROR_GETTING_ATTACH_OFFERING_LIST_CODE, ErrorConstants.ADAPTER_API_CALL_FAILED, ErrorField.of(ErrorConstants.ERROR_GETTING_ATTACH_OFFERING_LIST_CODE, null, ErrorConstants.ERROR_GETTING_ATTACH_OFFERING_LIST), HttpStatus.INTERNAL_SERVER_ERROR, ex);
        }

        return response.getBody().getData().getAttachOfferingList();
    }


    /**
     * Retrieves catalogInfo
     *
     * @param pathParams  The path parameters to be included in the request URL
     * @param queryParams The query parameters to be included in the request URL
     * @return the catalogInfoList containing the retrieved catalogInfo
     */
    @Override
    public CatalogInfoDtoWrapper getCatalogInfoDto(Map<String, Object> pathParams, Map<String, Object> queryParams) {
        CatalogInfoDtoWrapper catalogInfoDtoWrapper = new CatalogInfoDtoWrapper();
        HttpResponse<SuccessResponse<CatalogInfoDtoWrapper>> response;
        ParameterizedTypeReference<SuccessResponse<CatalogInfoDtoWrapper>> responseType = new ParameterizedTypeReference<>() {
        };

        String invokeUrl = webClientUtil.buildUlr(getCatalogInfoUrl, pathParams, queryParams);

        try {
            response = restClient.getRequest(
                    invokeUrl,
                    null,
                    responseType
            );

        } catch (ApiResponseException ex) {
            LOGGER.error("ApiResponseException occur when calling getCatalogInfoDto", ex);
            String message = filterOutExceptionMessage(ex);
            throw new ClientException(message, ErrorConstants.COMMON_API_RESPONSE_EXCEPTION_CODE, ErrorConstants.ADAPTER_API_CALL_FAILED, ErrorField.of(null, null, ErrorConstants.ERROR_GETTING_CATALOG_INFO), ex.getStatus(), ex);
        } catch (ResourceAccessException ex) {
            LOGGER.error("ApiResponseException occur when calling getCatalogInfoDto", ex);
            throw new ClientException(ErrorConstants.ERROR_GETTING_CATALOG_INFO, ErrorConstants.ERROR_GETTING_CATALOG_INFO_CODE, ErrorConstants.ADAPTER_API_CALL_FAILED, ErrorField.of(ErrorConstants.ERROR_GETTING_CATALOG_INFO_CODE, null, ErrorConstants.ERROR_GETTING_CATALOG_INFO), HttpStatus.INTERNAL_SERVER_ERROR, ex);
        }
        catalogInfoDtoWrapper.setCatalogInfoList(response.getBody().getData().getCatalogInfoList());
        catalogInfoDtoWrapper.setTotalCount(response.getBody().getTotalCount());
        return catalogInfoDtoWrapper;
    }


    /**
     * Retrieves the price plan information for the given ID.
     *
     * @param pathParams  The path parameters to be included in the request URL
     * @param queryParams The query parameters to be included in the request URL
     * @return the PricePlanInfo object containing the retrieved price plan information
     */
    @Override
    public PriceLogicAlgorithm getPLAById(Map<String, Object> pathParams, Map<String, Object> queryParams) {
        LOGGER.info("client call started in getPLAById");
        HttpResponse<SuccessResponse<PriceLogicAlgorithmWrapper>> response;
        ParameterizedTypeReference<SuccessResponse<PriceLogicAlgorithmWrapper>> responseType = new ParameterizedTypeReference<>() {
        };

        String invokeUrl = webClientUtil.buildUlr(getPricePlanInfoUrl, pathParams, queryParams);

        try {
            LOGGER.info("client call started in getPLAById | invokeUrl={}", invokeUrl);
            response = restClient.getRequest(
                    invokeUrl,
                    null,
                    responseType
            );

        } catch (ApiResponseException ex) {
            LOGGER.error("ApiResponseException occur when calling getPLAById", ex);
            String message = filterOutExceptionMessage(ex);
            throw new ClientException(message, ErrorConstants.COMMON_API_RESPONSE_EXCEPTION_CODE, ErrorConstants.ADAPTER_API_CALL_FAILED, ErrorField.of(null, null, ErrorConstants.ERROR_GETTING_PRICING_LOGIC_ALGORITHM), ex.getStatus(), ex);
        } catch (ResourceAccessException ex) {
            LOGGER.error("ResourceAccessException occur when calling getPLAById ", ex);
            throw new ClientException(ErrorConstants.ERROR_GETTING_PRICING_LOGIC_ALGORITHM, ErrorConstants.ERROR_GETTING_PRICING_LOGIC_ALGORITHM_CODE, ErrorConstants.ADAPTER_API_CALL_FAILED, ErrorField.of(ErrorConstants.ERROR_GETTING_PRICING_LOGIC_ALGORITHM_CODE, null, ErrorConstants.ERROR_GETTING_PRICING_LOGIC_ALGORITHM), HttpStatus.INTERNAL_SERVER_ERROR, ex);
        }
        LOGGER.info("Client call completed in getPLAById");
        return response.getBody().getData().getPricePlanInfo();
    }

    /**
     * Retrieves the product offering information for the given ID
     *
     * @param pathParams Product offering ID
     * @return product offering information for the given ID
     */
    @SneakyThrows
    public ProductOfferingInfo getProductOfferingById(Map<String, Object> pathParams) {
        LOGGER.info("Client call started getProductOfferingById");
        if (LOGGER.isDebugEnabled()) {
            LOGGER.info("Client call started getProductOfferingById | pathParams{}", objectMapper.writeValueAsString(pathParams));
        }
        HttpResponse<SuccessResponse<Wrapper>> response;
        ParameterizedTypeReference<SuccessResponse<Wrapper>> responseType = new ParameterizedTypeReference<>() {
        };

        String invokeUrl = webClientUtil.addPathParamsToUrl(getProductOfferingByIdUrl, pathParams);
        LOGGER.info("Client call started getProductOfferingById | url={}", invokeUrl);
        try {
            response = restClient.getRequest(
                    invokeUrl,
                    null,
                    responseType
            );

        } catch (ApiResponseException ex) {
            LOGGER.error("ApiResponseException occur when calling getProductOfferingById", ex);
            String message = filterOutExceptionMessage(ex);
            throw new ClientException(message, ErrorConstants.COMMON_API_RESPONSE_EXCEPTION_CODE, ErrorConstants.ADAPTER_API_CALL_FAILED, ErrorField.of(null, null, ErrorConstants.ERROR_GETTING_PRODUCT_OFFERING_BY_ID), ex.getStatus(), ex);
        } catch (ResourceAccessException ex) {
            LOGGER.error("ResourceAccessException occur in getProductOfferingById", ex);
            throw new ClientException(ErrorConstants.ERROR_GETTING_PRODUCT_OFFERING_BY_ID, ErrorConstants.ERROR_GETTING_PRODUCT_OFFERING_BY_ID_CODE, ErrorConstants.ADAPTER_API_CALL_FAILED, ErrorField.of(ErrorConstants.ERROR_GETTING_PRODUCT_OFFERING_BY_ID_CODE, null, ErrorConstants.ERROR_GETTING_PRODUCT_OFFERING_BY_ID), HttpStatus.INTERNAL_SERVER_ERROR, ex);
        }
        return response.getBody().getData().getProductOfferingInfo();
    }


    /**
     * Retrieves the product offering price information for the given ID.
     *
     * @param pathParams  The path parameters to be included in the request URL
     * @param queryParams The query parameters to be included in the request URL
     * @return the ProductOfferingPriceInfo object containing the retrieved product offering price information
     */
    @SneakyThrows
    @Override
    public ProductOfferingPriceInfo getProductOfferingPriceById(Map<String, Object> pathParams, Map<String, Object> queryParams) {
        LOGGER.info("Client call started in getProductOfferingPriceById");
        if (LOGGER.isDebugEnabled() && Objects.nonNull(pathParams) && Objects.nonNull(queryParams)) {
            LOGGER.debug("Client call started in getProductOfferingPriceById | pathParams={} | queryParams={}", objectMapper.writeValueAsString(pathParams), objectMapper.writeValueAsString(queryParams));
        }
        HttpResponse<SuccessResponse<ProductOfferingPriceInfoWrapper>> response;
        ParameterizedTypeReference<SuccessResponse<ProductOfferingPriceInfoWrapper>> responseType = new ParameterizedTypeReference<>() {
        };
        String invokeUrl = webClientUtil.buildUlr(getGetProductOfferingPriceByIdUrl, pathParams, queryParams);
        LOGGER.info("Client call started in getProductOfferingPriceById | invokeUrl={}", invokeUrl);
        try {
            response = restClient.getRequest(
                    invokeUrl,
                    null,
                    responseType
            );
        }  catch (ApiResponseException ex) {
            LOGGER.error("ApiResponseException occur when calling getProductOfferingById", ex);
            String message = filterOutExceptionMessage(ex);
            throw new ClientException(message, ErrorConstants.COMMON_API_RESPONSE_EXCEPTION_CODE, ErrorConstants.ADAPTER_API_CALL_FAILED, ErrorField.of(null, null, ErrorConstants.ERROR_GETTING_PRODUCT_OFFERING_BY_ID), ex.getStatus(), ex);
        } catch (ResourceAccessException ex) {
            LOGGER.error("ResourceAccessException occur in getProductOfferingById", ex);
            throw new ClientException(ErrorConstants.ERROR_GETTING_PRODUCT_OFFERING_BY_ID, ErrorConstants.ERROR_GETTING_PRODUCT_OFFERING_BY_ID_CODE, ErrorConstants.ADAPTER_API_CALL_FAILED, ErrorField.of(ErrorConstants.ERROR_GETTING_PRODUCT_OFFERING_BY_ID_CODE, null, ErrorConstants.ERROR_GETTING_PRODUCT_OFFERING_BY_ID), HttpStatus.INTERNAL_SERVER_ERROR, ex);
        }
        LOGGER.info("Client call completed in getProductOfferingPriceById");
        return response.getBody().getData().getProductOfferingPriceInfo();
    }

    /**
     * Retrieves the price plan information for the given plan Name, plan Id and .
     *
     * @param pathParams  The path parameters to be included in the request URL
     * @param queryParams The query parameters to be included in the request URL
     * @return the PricePlanInfo object containing the retrieved price plan information
     */

    @Override
    public PricePlanInfoPlanNameWrapper searchPricePlan(final Map<String, Object> pathParams, final Map<String, Object> queryParams) {
        LOGGER.info("Adapter Web Client for Search Price Plan Started");
        HttpHeaders httpHeaders = new HttpHeaders();

        HttpResponse<SuccessResponse<PricePlanInfoPlanNameWrapper>> response;
        ParameterizedTypeReference<SuccessResponse<PricePlanInfoPlanNameWrapper>> responseType = new ParameterizedTypeReference<>() {
        };

        String invokeUrl = webClientUtil.buildUlr(searchPricePlanInfoUrl, pathParams, queryParams);

        try {
            response = restClient.getRequest(
                    invokeUrl,
                    httpHeaders,
                    responseType
            );

        } catch (ApiResponseException ex) {
            LOGGER.error("ApiResponseException occur when calling searchPricePlan", ex);
            String message = filterOutExceptionMessage(ex);
            throw new ClientException(message, ErrorConstants.COMMON_API_RESPONSE_EXCEPTION_CODE, ErrorConstants.ADAPTER_API_CALL_FAILED, ErrorField.of(null, null, ErrorConstants.ERROR_GETTING_PRODUCT_OFFERING_PRICE_PLAN), ex.getStatus(), ex);
        } catch (ResourceAccessException ex) {
            LOGGER.error("ApiResponseException occur when calling searchPricePlan", ex);
            throw new ClientException(ErrorConstants.ERROR_GETTING_PRODUCT_OFFERING_PRICE_PLAN, ErrorConstants.ERROR_GETTING_PRODUCT_OFFERING_PRICE_PLAN_CODE, ErrorConstants.ADAPTER_API_CALL_FAILED, ErrorField.of(ErrorConstants.ERROR_GETTING_PRODUCT_OFFERING_PRICE_PLAN_CODE, null, ErrorConstants.ERROR_GETTING_PRODUCT_OFFERING_PRICE_PLAN), HttpStatus.INTERNAL_SERVER_ERROR, ex);
        }

        return response.getBody().getData();
    }

    /**
     * Retrieves a ServiceSpecification object based on the specified query parameters
     *
     * @param pathParams  The path parameters to be included in the request URL
     * @param queryParams The query parameters to be included in the request URL
     * @return A ServiceSpecification object
     */

    @SneakyThrows
    public List<ServiceSpecification> getServiceSpecification(final Map<String, Object> pathParams, final Map<String, Object> queryParams) {
        LOGGER.info("client call started in getServiceSpecification");
        HttpResponse<SuccessResponse<ServiceSpecificationWrapper>> response;
        ParameterizedTypeReference<SuccessResponse<ServiceSpecificationWrapper>> responseType = new ParameterizedTypeReference<>() {
        };
        String invokeUrl = webClientUtil.buildUlr(getServiceSpecificationsUrl, pathParams, queryParams);
        LOGGER.info("client call started in getServiceSpecification | invokeUrl={}", invokeUrl);
        try {
            response = restClient.getRequest(
                    invokeUrl,
                    null,
                    responseType
            );
        } catch (ApiResponseException ex) {
            LOGGER.error("ApiResponseException occur when calling getServiceSpecification", ex);
            String message = filterOutExceptionMessage(ex);
            throw new ClientException(message, ErrorConstants.COMMON_API_RESPONSE_EXCEPTION_CODE, ErrorConstants.ADAPTER_API_CALL_FAILED, ErrorField.of(null, null, ErrorConstants.ERROR_GETTING_PRODUCT_SPECIFICATION), ex.getStatus(), ex);
        } catch (ResourceAccessException ex) {
            LOGGER.error("ApiResponseException occur when calling getServiceSpecification", ex);
            LOGGER.error(RESOURCE_ACCESS_EXCEPTION_OCCURS_IN_GET_SERVICE_SPECIFICATION_API, ex);
            throw new ClientException(ErrorConstants.ERROR_GETTING_PRODUCT_SPECIFICATION, ErrorConstants.ERROR_GETTING_PRODUCT_SPECIFICATION_CODE, ErrorConstants.ADAPTER_API_CALL_FAILED, ErrorField.of(ErrorConstants.ERROR_GETTING_PRODUCT_SPECIFICATION_CODE, null, ErrorConstants.ERROR_GETTING_PRODUCT_SPECIFICATION), HttpStatus.INTERNAL_SERVER_ERROR, ex);
        }
        LOGGER.info("client call completed in getServiceSpecification");
        return response.getBody().getData().getServiceSpecification();
    }


    /**
     * Retrieves a ServiceSpecification object based on the specified query parameters
     *
     * @param pathParams  The path parameters to be included in the request URL
     * @param queryParams The query parameters to be included in the request URL
     * @return A ServiceSpecification object
     */

    @SneakyThrows
    public ServiceSpecificationWrapper getServiceSpecifications(final Map<String, Object> pathParams, final Map<String, Object> queryParams) {
        LOGGER.info("client call started in getServiceSpecification");
        HttpResponse<SuccessResponse<ServiceSpecificationWrapper>> response;
        ParameterizedTypeReference<SuccessResponse<ServiceSpecificationWrapper>> responseType = new ParameterizedTypeReference<>() {
        };
        String invokeUrl = webClientUtil.buildUlr(getServiceSpecificationsUrl, pathParams, queryParams);
        LOGGER.info("client call started in getServiceSpecification | invokeUrl={}", invokeUrl);
        try {
            response = restClient.getRequest(
                    invokeUrl,
                    null,
                    responseType
            );
        } catch (ApiResponseException ex) {
            LOGGER.error("ApiResponseException occur when calling getServiceSpecification", ex);
            String message = filterOutExceptionMessage(ex);
            throw new ClientException(message, ErrorConstants.COMMON_API_RESPONSE_EXCEPTION_CODE, ErrorConstants.ADAPTER_API_CALL_FAILED, ErrorField.of(null, null, ErrorConstants.ERROR_GETTING_PRODUCT_SPECIFICATION), ex.getStatus(), ex);
        } catch (ResourceAccessException ex) {
            LOGGER.error("ApiResponseException occur when calling getServiceSpecification", ex);
            LOGGER.error(RESOURCE_ACCESS_EXCEPTION_OCCURS_IN_GET_SERVICE_SPECIFICATION_API, ex);
            throw new ClientException(ErrorConstants.ERROR_GETTING_PRODUCT_SPECIFICATION, ErrorConstants.ERROR_GETTING_PRODUCT_SPECIFICATION_CODE, ErrorConstants.ADAPTER_API_CALL_FAILED, ErrorField.of(ErrorConstants.ERROR_GETTING_PRODUCT_SPECIFICATION_CODE, null, ErrorConstants.ERROR_GETTING_PRODUCT_SPECIFICATION), HttpStatus.INTERNAL_SERVER_ERROR, ex);
        }
        LOGGER.info("client call completed in getServiceSpecification");
        ServiceSpecificationWrapper serviceSpecificationWrapper = new ServiceSpecificationWrapper();
        serviceSpecificationWrapper.setServiceSpecification(response.getBody().getData().getServiceSpecification());
        serviceSpecificationWrapper.setTotalCount(response.getBody().getTotalCount());
        return serviceSpecificationWrapper;
    }

    /**
     * Retrieves a ResourceSpecification object based on the specified query parameters
     *
     * @param pathParams  The path parameters to be included in the request URL
     * @param queryParams The query parameters to be included in the request URL
     * @return A ResourceSpecification object
     */

    @Override
    public ResourceSpecificationWrapper getResourceSpecification(Map<String, Object> pathParams, Map<String, Object> queryParams) {
        LOGGER.info("Adapter Web Client for getServiceSpecification Started");

        HttpResponse<SuccessResponse<ResourceSpecificationWrapper>> response;
        ParameterizedTypeReference<SuccessResponse<ResourceSpecificationWrapper>> responseType = new ParameterizedTypeReference<>() {
        };

        String invokeUrl = webClientUtil.buildUlr(getResourceSpecificationsUrl, pathParams, queryParams);
        try {
            LOGGER.info("invokeUrl={} | client call started in getServiceSpecification", invokeUrl);
            response = restClient.getRequest(
                    invokeUrl,
                    null,
                    responseType
            );
        } catch (ApiResponseException ex) {
            LOGGER.error("ApiResponseException occur when calling getResourceSpecification", ex);
            String message = filterOutExceptionMessage(ex);
            throw new ClientException(message, ErrorConstants.COMMON_API_RESPONSE_EXCEPTION_CODE, ErrorConstants.ADAPTER_API_CALL_FAILED, ErrorField.of(null, null, ErrorConstants.ERROR_GETTING_RESOURCE_SPECIFICATION), ex.getStatus(), ex);
        } catch (ResourceAccessException ex) {
            LOGGER.error("Resource Access Exception is occur in getServiceSpecification API ", ex);
            throw new ClientException(ErrorConstants.ERROR_GETTING_RESOURCE_SPECIFICATION, ErrorConstants.ERROR_GETTING_RESOURCE_SPECIFICATION_CODE, ErrorConstants.ADAPTER_API_CALL_FAILED, ErrorField.of(ErrorConstants.ERROR_GETTING_RESOURCE_SPECIFICATION_CODE, null, ErrorConstants.ERROR_GETTING_RESOURCE_SPECIFICATION), HttpStatus.INTERNAL_SERVER_ERROR, ex);
        }

        ResourceSpecificationWrapper resourceSpecificationDtoWrapper = new ResourceSpecificationWrapper();
        resourceSpecificationDtoWrapper.setResourceSpecification(response.getBody().getData().getResourceSpecification());
        resourceSpecificationDtoWrapper.setTotalCount(response.getBody().getTotalCount());
        return resourceSpecificationDtoWrapper;
    }

    @Override
    public ProductSpecificationTemplatesWrapper getProductTemplatesSpec(String fields, String isBundle, String templateName, String id, String offset, String limit) {
        HttpResponse<SuccessResponse<ProductSpecificationTemplatesWrapper>> response;
        ParameterizedTypeReference<SuccessResponse<ProductSpecificationTemplatesWrapper>> responseType = new ParameterizedTypeReference<>() {
        };

        ProductSpecificationTemplatesWrapper productSpecificationTemplatesWrapper = new ProductSpecificationTemplatesWrapper();
        Map<String, Object> queryParams = new HashMap<>();

        Optional.ofNullable(fields).ifPresent(value -> queryParams.put(AppConstants.FIELDS, value));
        Optional.ofNullable(isBundle).ifPresent(value -> queryParams.put(AppConstants.IS_BUNDLE, value));
        Optional.ofNullable(templateName).ifPresent(value -> queryParams.put(AppConstants.TEMPLATE_NAME, value));
        Optional.ofNullable(id).ifPresent(value -> queryParams.put(ID, value));
        Optional.ofNullable(offset).ifPresent(value -> queryParams.put(AppConstants.OFFSET, value));
        Optional.ofNullable(limit).ifPresent(value -> queryParams.put(AppConstants.LIMIT, value));

        String invokeUrl = webClientUtil.addQueryParamsToUrl(getProductTemplatesSpecUrl, queryParams);
        try {
            response = restClient.getRequest(
                    invokeUrl,
                    null,
                    responseType
            );

        } catch (ApiResponseException ex) {
            LOGGER.error("ApiResponseException occur when calling getProductTemplates", ex);
            String message = filterOutExceptionMessage(ex);
            throw new ClientException(message, ErrorConstants.COMMON_API_RESPONSE_EXCEPTION_CODE, ErrorConstants.ADAPTER_API_CALL_FAILED, ErrorField.of(null, null, ErrorConstants.ERROR_GETTING_PRODUCT_TEMPLATES), ex.getStatus(), ex);
        } catch (ResourceAccessException ex) {
            LOGGER.error("ApiResponseException occur when calling getProductTemplates", ex);
            throw new ClientException(ErrorConstants.ERROR_GETTING_PRODUCT_TEMPLATES, ErrorConstants.ERROR_GETTING_PRODUCT_TEMPLATE_CODE, ErrorConstants.ADAPTER_API_CALL_FAILED, ErrorField.of(ErrorConstants.ERROR_GETTING_PRODUCT_TEMPLATE_CODE, null, ErrorConstants.ERROR_GETTING_PRODUCT_TEMPLATES), HttpStatus.INTERNAL_SERVER_ERROR, ex);
        }

        productSpecificationTemplatesWrapper.setCount(response.getBody().getTotalCount());
        productSpecificationTemplatesWrapper.setProductSpecification(response.getBody().getData().getProductSpecification());
        return productSpecificationTemplatesWrapper;
    }

    @Override
    public Object getValueTypes(Map<String, Object> pathParams, Map<String, Object> queryParams) {
        try {
            LOGGER.info("client call started in getValueTypes");
            if (LOGGER.isDebugEnabled() && Objects.nonNull(pathParams) && Objects.nonNull(queryParams)) {
                LOGGER.debug("client call started in getValueTypes | pathParams{} | queryParams{}", pathParams, queryParams);
            }
            String invokeUrl = webClientUtil.buildUlr(getValueTypesUrl, pathParams, queryParams);
            LOGGER.info("client call started in getValueTypes | invokeUrl={}", invokeUrl);
            ParameterizedTypeReference<SuccessResponse<ValueTypeClientResponseWrapper>> responseType = new ParameterizedTypeReference<>() {
            };
            HttpResponse<SuccessResponse<ValueTypeClientResponseWrapper>> response = restClient.getRequest(invokeUrl, null, responseType);
            LOGGER.info("client call completed getValueTypes");
            return response.getBody().getData().getValueTypes();
        } catch (ApiResponseException ex) {
            LOGGER.error("ApiResponseException occur when calling getValueTypes", ex);
            String message = filterOutExceptionMessage(ex);
            throw new ClientException(message, ErrorConstants.COMMON_API_RESPONSE_EXCEPTION_CODE, ErrorConstants.ADAPTER_API_CALL_FAILED, ErrorField.of(null, null, ErrorConstants.ERROR_GETTING_VALUE_TYPES), ex.getStatus(), ex);
        } catch (ResourceAccessException ex) {
            LOGGER.error("ApiResponseException occur when calling getValueTypes", ex);
            throw new ClientException(ErrorConstants.ERROR_GETTING_VALUE_TYPES, ErrorConstants.ERROR_GETTING_VALUE_TYPES_CODE, ErrorConstants.ADAPTER_API_CALL_FAILED, ErrorField.of(ErrorConstants.ERROR_GETTING_VALUE_TYPES_CODE, null, ErrorConstants.ERROR_GETTING_VALUE_TYPES), HttpStatus.INTERNAL_SERVER_ERROR, ex);
        }
    }

    /**
     * Retrieves a RelatedParty object based on the specified query parameters
     *
     * @param pathParams  The path parameters to be included in the request URL
     * @param queryParams The query parameters to be included in the request URL
     * @return A RelatedParty object
     */

    @Override
    public RelatedPartyWrapper getRelatedParty(Map<String, Object> pathParams, Map<String, Object> queryParams) {
        LOGGER.info("client call started in getRelatedParty");
        HttpResponse<SuccessResponse<RelatedPartyWrapper>> response;
        ParameterizedTypeReference<SuccessResponse<RelatedPartyWrapper>> responseType = new ParameterizedTypeReference<>() {
        };
        String invokeUrl = webClientUtil.buildUlr(getRelatedPartyMetaDataUrl, pathParams, queryParams);
        try {
            LOGGER.info("client call started in getRelatedParty | invokeUrl={}", invokeUrl);
            response = restClient.getRequest(
                    invokeUrl,
                    null,
                    responseType
            );
        } catch (ApiResponseException ex) {
            LOGGER.error("ApiResponseException occur when calling getRelatedParty", ex);
            String message = filterOutExceptionMessage(ex);
            throw new ClientException(message, ErrorConstants.COMMON_API_RESPONSE_EXCEPTION_CODE, ErrorConstants.ADAPTER_API_CALL_FAILED, ErrorField.of(null, null, ErrorConstants.ERROR_GETTING_RELATED_PARTY), ex.getStatus(), ex);
        } catch (ResourceAccessException ex) {
            LOGGER.error("ApiResponseException occur when calling getRelatedParty", ex);
            throw new ClientException(ErrorConstants.ERROR_GETTING_RELATED_PARTY, ErrorConstants.ERROR_GETTING_RELATED_PARTY_CODE, ErrorConstants.ADAPTER_API_CALL_FAILED, ErrorField.of(ErrorConstants.ERROR_GETTING_RELATED_PARTY_CODE, null, ErrorConstants.ERROR_GETTING_RELATED_PARTY), HttpStatus.INTERNAL_SERVER_ERROR, ex);
        }
        LOGGER.info("client call completed in getRelatedParty");
        RelatedPartyWrapper relatedPartyWrapper = new RelatedPartyWrapper();
        relatedPartyWrapper.setTotalCount(response.getBody().getTotalCount());
        relatedPartyWrapper.setRelatedParty(response.getBody().getData().getRelatedParty());
        return relatedPartyWrapper;
    }

    @Override
    public com.adl.et.telco.dte.epc.vqm.domain.entities.dto.productspec.ProductSpecification getProductSpecificationTemplateById(Map<String, Object> pathParams) {
        HttpResponse<SuccessResponse<com.adl.et.telco.dte.epc.vqm.domain.entities.dto.productspec.ProductSpecificationWrapper>> response;
        ParameterizedTypeReference<SuccessResponse<com.adl.et.telco.dte.epc.vqm.domain.entities.dto.productspec.ProductSpecificationWrapper>> responseType = new ParameterizedTypeReference<>() {
        };


        String invokeUrl = webClientUtil.addPathParamsToUrl(getProductSpecificationByIdUrl, pathParams);

        try {
            response = restClient.getRequest(
                    invokeUrl,
                    null,
                    responseType
            );

        } catch (ApiResponseException ex) {
            LOGGER.error("ApiResponseException occur when calling getProductSpecification", ex);
            String message = filterOutExceptionMessage(ex);
            throw new ClientException(message, ErrorConstants.COMMON_API_RESPONSE_EXCEPTION_CODE, ErrorConstants.ADAPTER_API_CALL_FAILED, ErrorField.of(null, null, ErrorConstants.ERROR_GETTING_PRODUCT_SPECIFICATION), ex.getStatus(), ex);
        } catch (ResourceAccessException ex) {
            LOGGER.error("ApiResponseException occur when calling getProductSpecification", ex);
            throw new ClientException(ErrorConstants.ERROR_GETTING_PRODUCT_SPECIFICATION, ErrorConstants.ERROR_GETTING_PRODUCT_SPECIFICATION_CODE, ErrorConstants.ADAPTER_API_CALL_FAILED, ErrorField.of(ErrorConstants.ERROR_GETTING_PRODUCT_SPECIFICATION_CODE, null, ErrorConstants.ERROR_GETTING_PRODUCT_SPECIFICATION), HttpStatus.INTERNAL_SERVER_ERROR, ex);
        }

        return response.getBody().getData().getProductSpecification();
    }

    @SneakyThrows
    public Process getProcessById(final Map<String, Object> pathParams, final Map<String, Object> queryParams) {

        LOGGER.info("client call started in getPLAById");
        HttpResponse<SuccessResponse<ProcessWrapper>> response;
        ParameterizedTypeReference<SuccessResponse<ProcessWrapper>> responseType = new ParameterizedTypeReference<>() {
        };

        String invokeUrl = webClientUtil.buildUlr(getProcessByIdUri, pathParams, queryParams);

        try {
            LOGGER.info("client call started in getProcessByIdUri | invokeUrl={}", invokeUrl);
            response = restClient.getRequest(
                    invokeUrl,
                    null,
                    responseType
            );

        } catch (ApiResponseException ex) {
            LOGGER.error("ApiResponseException occur when calling getProcessById", ex);
            String message = filterOutExceptionMessage(ex);
            throw new ClientException(message, ErrorConstants.COMMON_API_RESPONSE_EXCEPTION_CODE, ErrorConstants.ADAPTER_API_CALL_FAILED, ErrorField.of(null, null, ErrorConstants.ERROR_GETTING_PRICING_LOGIC_ALGORITHM), ex.getStatus(), ex);
        } catch (ResourceAccessException ex) {
            LOGGER.error("ApiResponseException occur when calling getProcessById", ex);
            throw new ClientException(ErrorConstants.ERROR_GETTING_PRICING_LOGIC_ALGORITHM, ErrorConstants.ERROR_GETTING_PRICING_LOGIC_ALGORITHM_CODE, ErrorConstants.ADAPTER_API_CALL_FAILED, ErrorField.of(ErrorConstants.ERROR_GETTING_PRICING_LOGIC_ALGORITHM_CODE, null, ErrorConstants.ERROR_GETTING_PRICING_LOGIC_ALGORITHM), HttpStatus.INTERNAL_SERVER_ERROR, ex);
        }
        LOGGER.info("Client call completed in getProcessByIdUri");
        return response.getBody().getData().getProcess();
    }

    @SneakyThrows
    public ProcessListWrapper getAllProcess(final Map<String, Object> pathParams, final Map<String, Object> queryParams) {

        LOGGER.info("client call started in getAllProcess");
        HttpResponse<SuccessResponse<ProcessListWrapper>> response;
        ParameterizedTypeReference<SuccessResponse<ProcessListWrapper>> responseType = new ParameterizedTypeReference<>() {
        };

        String invokeUrl = webClientUtil.buildUlr(getAllProcessUri, pathParams, queryParams);

        try {
            LOGGER.info("client call started in getAllProcess | invokeUrl={}", invokeUrl);
            response = restClient.getRequest(
                    invokeUrl,
                    null,
                    responseType
            );

        } catch (ApiResponseException ex) {
            LOGGER.error("ApiResponseException occur when calling getProcessById", ex);
            String message = filterOutExceptionMessage(ex);
            throw new ClientException(message, ErrorConstants.COMMON_API_RESPONSE_EXCEPTION_CODE, ErrorConstants.ADAPTER_API_CALL_FAILED, ErrorField.of(null, null, ErrorConstants.ERROR_GETTING_PRICING_LOGIC_ALGORITHM), ex.getStatus(), ex);
        } catch (ResourceAccessException ex) {
            LOGGER.error("ApiResponseException occur when calling getProcessById", ex);
            throw new ClientException(ErrorConstants.ERROR_GETTING_PRICING_LOGIC_ALGORITHM, ErrorConstants.ERROR_GETTING_PRICING_LOGIC_ALGORITHM_CODE, ErrorConstants.ADAPTER_API_CALL_FAILED, ErrorField.of(ErrorConstants.ERROR_GETTING_PRICING_LOGIC_ALGORITHM_CODE, null, ErrorConstants.ERROR_GETTING_PRICING_LOGIC_ALGORITHM), HttpStatus.INTERNAL_SERVER_ERROR, ex);
        }
        LOGGER.info("Client call completed in getAllProcess");
        ProcessListWrapper wrapper = new ProcessListWrapper();
        wrapper.setTotalCount(response.getBody().getTotalCount());
        wrapper.setProcess(response.getBody().getData().getProcess());
        return wrapper;
    }


    @Override
    public WorkFlowEntityWrapper getFedWorkFlows(String id, String name, String offset, String limit) {
        HttpResponse<WorkFlowEntityWrapper> response;
        ParameterizedTypeReference<WorkFlowEntityWrapper> responseType = new ParameterizedTypeReference<>() {
        };
        try {
            Map<String, Object> queryParams = new HashMap<>();
            queryParams.put(ID, id);
            queryParams.put(NAME, name);
            queryParams.put(OFFSET, offset);
            queryParams.put(LIMIT, limit);
            queryParams.values().removeIf(Objects::isNull);
            queryParams.keySet().removeIf(String::isEmpty);
            String invokeUrl = webClientUtil.buildUlr(getFedWorkFlowUri, new HashMap<>(), queryParams);
            LOGGER.info("client call started in getFedWorkFlow | invokeUrl={}", invokeUrl);
            response = restClient.getRequest(
                    invokeUrl,
                    null,
                    responseType
            );
        } catch (ApiResponseException ex) {
            LOGGER.error("ApiResponseException occur when calling getFedWorkFlows", ex);
            String message = filterOutExceptionMessage(ex);
            throw new ClientException(message, ErrorConstants.COMMON_API_RESPONSE_EXCEPTION_CODE, ErrorConstants.ADAPTER_API_CALL_FAILED, ErrorField.of(null, null, ErrorConstants.ERROR_GETTING_FEDERATION_WORKFLOW), ex.getStatus(), ex);
        } catch (ResourceAccessException ex) {
            LOGGER.error("ApiResponseException occur when calling getFedWorkFlows", ex);
            throw new ClientException(ErrorConstants.ERROR_GETTING_FEDERATION_WORKFLOW, ErrorConstants.ERROR_GETTING_FEDERATION_WORKFLOW_CODE, ErrorConstants.WORKFLOW_ENGINE_CALL_FAILED, ErrorField.of(ErrorConstants.ERROR_GETTING_FEDERATION_WORKFLOW_CODE, null, ErrorConstants.ERROR_GETTING_FEDERATION_WORKFLOW), HttpStatus.INTERNAL_SERVER_ERROR, ex);
        }
        LOGGER.info("Client call completed in getFedWorkFlow");
        return response.getBody();
    }

    @Override
    public ServiceCandidateDTOWrapper getServiceCandidatesList(final Map<String, Object> pathParams, final Map<String, Object> queryParams) {
        HttpResponse<SuccessResponse<ServiceCandidateDTOWrapper>> response;
        ParameterizedTypeReference<SuccessResponse<ServiceCandidateDTOWrapper>> responseType = new ParameterizedTypeReference<>() {
        };


        String invokeUrl = webClientUtil.buildUlr(getGetServiceCandidatesListUrl, pathParams, queryParams);
        try {
            response = restClient.getRequest(
                    invokeUrl,
                    null,
                    responseType
            );

        } catch (ApiResponseException ex) {
            LOGGER.error("ApiResponseException occur when calling getServiceCandidatesList", ex);
            String message = filterOutExceptionMessage(ex);
            throw new ClientException(message, ErrorConstants.COMMON_API_RESPONSE_EXCEPTION_CODE, ErrorConstants.ADAPTER_API_CALL_FAILED, ErrorField.of(null, null, ErrorConstants.ERROR_GETTING_SERVICE_CANDIDATE_LIST), ex.getStatus(), ex);
        } catch (ResourceAccessException ex) {
            LOGGER.error("ApiResponseException occur when calling getServiceCandidatesList", ex);
            throw new ClientException(ErrorConstants.ERROR_GETTING_SERVICE_CANDIDATE_LIST, ErrorConstants.ERROR_GETTING_SERVICE_CANDIDATE_LIST_CODE, ErrorConstants.ADAPTER_API_CALL_FAILED, ErrorField.of(ErrorConstants.ERROR_GETTING_SERVICE_CANDIDATE_LIST_CODE, null, ErrorConstants.ERROR_GETTING_SERVICE_CANDIDATE_LIST), HttpStatus.INTERNAL_SERVER_ERROR, ex);
        }


        return response.getBody().getData();
    }

    @Override
    public ServiceCandidateByIdDTO getServiceCandidateById(final Map<String, Object> pathParams, final Map<String, Object> queryParams) {
        HttpResponse<SuccessResponse<ServiceCandidateByIdDTO>> response;
        ParameterizedTypeReference<SuccessResponse<ServiceCandidateByIdDTO>> responseType = new ParameterizedTypeReference<>() {
        };

        String invokeUrl = webClientUtil.buildUlr(getServiceCandidateByIdUrl, pathParams, queryParams);
        try {
            response = restClient.getRequest(
                    invokeUrl,
                    null,
                    responseType
            );

        } catch (ApiResponseException ex) {
            LOGGER.error("ApiResponseException occur when calling getServiceCandidateById", ex);
            String message = filterOutExceptionMessage(ex);
            throw new ClientException(message, ErrorConstants.COMMON_API_RESPONSE_EXCEPTION_CODE, ErrorConstants.ADAPTER_API_CALL_FAILED, ErrorField.of(null, null, ErrorConstants.ERROR_GETTING_SERVICE_CANDIDATE_BY_ID), ex.getStatus(), ex);
        } catch (ResourceAccessException ex) {
            LOGGER.error("ApiResponseException occur when calling getServiceCandidateById", ex);
            throw new ClientException(ErrorConstants.ERROR_GETTING_SERVICE_CANDIDATE_BY_ID, ErrorConstants.ERROR_GETTING_SERVICE_CANDIDATE_BY_ID_CODE, ErrorConstants.ADAPTER_API_CALL_FAILED, ErrorField.of(ErrorConstants.ERROR_GETTING_SERVICE_CANDIDATE_BY_ID_CODE, null, ErrorConstants.ERROR_GETTING_SERVICE_CANDIDATE_BY_ID), HttpStatus.INTERNAL_SERVER_ERROR, ex);
        }

        return response.getBody().getData();
    }

    @Override
    public ResourceSpecificationByIdWrapper getResourceSpecificationById(Map<String, Object> pathParams, Map<String, Object> queryParams) {
        LOGGER.info("Adapter Web Client for getServiceSpecification Started");

        HttpResponse<SuccessResponse<ResourceSpecificationByIdWrapper>> response;
        ParameterizedTypeReference<SuccessResponse<ResourceSpecificationByIdWrapper>> responseType = new ParameterizedTypeReference<>() {
        };

        String invokeUrl = webClientUtil.buildUlr(getResourceSpecificationByIdUrl, pathParams, queryParams);
        try {
            LOGGER.info("invokeUrl={} | client call started in getServiceSpecification", invokeUrl);
            response = restClient.getRequest(
                    invokeUrl,
                    null,
                    responseType
            );
        } catch (ApiResponseException ex) {
            LOGGER.error("ApiResponseException occur when calling getResourceSpecificationById", ex);
            String message = filterOutExceptionMessage(ex);
            throw new ClientException(message, ErrorConstants.COMMON_API_RESPONSE_EXCEPTION_CODE, ErrorConstants.ADAPTER_API_CALL_FAILED, ErrorField.of(null, null, ErrorConstants.ERROR_GETTING_RESOURCE_SPECIFICATION_BY_ID), ex.getStatus(), ex);
        } catch (ResourceAccessException ex) {
            LOGGER.error("ApiResponseException occur when calling getResourceSpecificationById", ex);
            throw new ClientException(ErrorConstants.ERROR_GETTING_RESOURCE_SPECIFICATION_BY_ID, ErrorConstants.ERROR_GETTING_PRODUCT_SPECIFICATION_BY_ID_CODE, ErrorConstants.ADAPTER_API_CALL_FAILED, ErrorField.of(ErrorConstants.ERROR_GETTING_PRODUCT_SPECIFICATION_BY_ID_CODE, null, ErrorConstants.ERROR_GETTING_RESOURCE_SPECIFICATION_BY_ID), HttpStatus.INTERNAL_SERVER_ERROR, ex);
        }

        ResourceSpecificationByIdWrapper resourceSpecificationByIdWrapper = new ResourceSpecificationByIdWrapper();
        resourceSpecificationByIdWrapper.setResourceSpecification(response.getBody().getData().getResourceSpecification());

        return resourceSpecificationByIdWrapper;
    }

    @Override
    public ResourceCandidateInfoWrapper getResourceCandidateInfo(Map<String, Object> pathParams, Map<String, Object> queryParams) {
        LOGGER.info("Adapter Web Client for getResourceCandidateInfo Started");

        HttpResponse<SuccessResponse<ResourceCandidateInfoWrapper>> response;
        ParameterizedTypeReference<SuccessResponse<ResourceCandidateInfoWrapper>> responseType = new ParameterizedTypeReference<>() {
        };

        String invokeUrl = webClientUtil.buildUlr(getResourceCandidateInfoUrl, pathParams, queryParams);
        try {
            LOGGER.info("invokeUrl={} | client call started in getResourceCandidateInfo", invokeUrl);
            response = restClient.getRequest(
                    invokeUrl,
                    null,
                    responseType
            );
        } catch (ApiResponseException ex) {
            LOGGER.error("ApiResponseException occur when calling getResourceCandidateInfo", ex);
            String message = filterOutExceptionMessage(ex);
            throw new ClientException(message, ErrorConstants.COMMON_API_RESPONSE_EXCEPTION_CODE, ErrorConstants.ADAPTER_API_CALL_FAILED, ErrorField.of(null, null, ErrorConstants.ERROR_GETTING_RESOURCE_CANDIDATE_BY_INFO), ex.getStatus(), ex);
        } catch (ResourceAccessException ex) {
            LOGGER.error("Resource Access Exception is occur in getResourceCandidateInfo API ", ex);
            throw new ClientException(ErrorConstants.ERROR_GETTING_RESOURCE_CANDIDATE_BY_INFO, ErrorConstants.ERROR_GETTING_RESOURCE_CANDIDATE_BY_INFO_CODE, ErrorConstants.ADAPTER_API_CALL_FAILED, ErrorField.of(ErrorConstants.ERROR_GETTING_RESOURCE_CANDIDATE_BY_INFO_CODE, null, ErrorConstants.ERROR_GETTING_PRODUCT_SPECIFICATION), HttpStatus.INTERNAL_SERVER_ERROR, ex);
        }

        ResourceCandidateInfoWrapper resourceCandidateInfoWrapper = new ResourceCandidateInfoWrapper();
        resourceCandidateInfoWrapper.setResourceCandidate(response.getBody().getData().getResourceCandidate());
        resourceCandidateInfoWrapper.setTotalCount(response.getBody().getTotalCount());
        return resourceCandidateInfoWrapper;
    }

    @Override
    public ResourceCandidateByIdWrapper getResourceCandidateById(Map<String, Object> pathParams, Map<String, Object> queryParams) {
        LOGGER.info("Adapter Web Client for getResourceCandidateInfo Started");

        HttpResponse<SuccessResponse<ResourceCandidateByIdWrapper>> response;
        ParameterizedTypeReference<SuccessResponse<ResourceCandidateByIdWrapper>> responseType = new ParameterizedTypeReference<>() {
        };

        String invokeUrl = webClientUtil.buildUlr(getResourceCandidateByIdUrl, pathParams, queryParams);
        try {
            LOGGER.info("invokeUrl={} | client call started in getResourceCandidateInfo", invokeUrl);
            response = restClient.getRequest(
                    invokeUrl,
                    null,
                    responseType
            );
        } catch (ApiResponseException ex) {
            LOGGER.error("ApiResponseException occur when calling getResourceCandidateInfo", ex);
            String message = filterOutExceptionMessage(ex);
            throw new ClientException(message, ErrorConstants.COMMON_API_RESPONSE_EXCEPTION_CODE, ErrorConstants.ADAPTER_API_CALL_FAILED, ErrorField.of(null, null, ErrorConstants.ERROR_GETTING_RESOURCE_CANDIDATE_BY_INFO), ex.getStatus(), ex);
        } catch (ResourceAccessException ex) {
            LOGGER.error("Resource Access Exception is occur in getResourceCandidateById API ", ex);
            throw new ClientException(ErrorConstants.ERROR_GETTING_RESOURCE_CANDIDATE_BY_INFO, ErrorConstants.ERROR_GETTING_RESOURCE_CANDIDATE_BY_INFO_CODE, ErrorConstants.ADAPTER_API_CALL_FAILED, ErrorField.of(ErrorConstants.ERROR_GETTING_RESOURCE_CANDIDATE_BY_INFO_CODE, null, ErrorConstants.ERROR_GETTING_PRODUCT_SPECIFICATION), HttpStatus.INTERNAL_SERVER_ERROR, ex);
        }

        ResourceCandidateByIdWrapper resourceCandidateByIdWrapper = new ResourceCandidateByIdWrapper();
        resourceCandidateByIdWrapper.setResourceCandidate(response.getBody().getData().getResourceCandidate());

        return resourceCandidateByIdWrapper;
    }

    @Override
    public ResourceCandidateDTOWrapper getResourceCandidatesList(final Map<String, Object> pathParams, final Map<String, Object> queryParams) {
        HttpResponse<SuccessResponse<ResourceCandidateDTOWrapper>> response;
        ParameterizedTypeReference<SuccessResponse<ResourceCandidateDTOWrapper>> responseType = new ParameterizedTypeReference<>() {
        };


        String invokeUrl = webClientUtil.buildUlr(getGetResourceCandidatesListUrl, pathParams, queryParams);
        try {
            response = restClient.getRequest(
                    invokeUrl,
                    null,
                    responseType
            );

        } catch (ApiResponseException ex) {
            LOGGER.error("ApiResponseException occur when calling getServiceCandidatesList", ex);
            String message = filterOutExceptionMessage(ex);
            throw new ClientException(message, ErrorConstants.COMMON_API_RESPONSE_EXCEPTION_CODE, ErrorConstants.ADAPTER_API_CALL_FAILED, ErrorField.of(null, null, ErrorConstants.ERROR_GETTING_SERVICE_CANDIDATE_LIST), ex.getStatus(), ex);
        } catch (ResourceAccessException ex) {
            LOGGER.error("ApiResponseException occur when calling getServiceCandidatesList", ex);
            throw new ClientException(ErrorConstants.ERROR_GETTING_SERVICE_CANDIDATE_LIST, ErrorConstants.ERROR_GETTING_SERVICE_CANDIDATE_LIST_CODE, ErrorConstants.ADAPTER_API_CALL_FAILED, ErrorField.of(ErrorConstants.ERROR_GETTING_SERVICE_CANDIDATE_LIST_CODE, null, ErrorConstants.ERROR_GETTING_SERVICE_CANDIDATE_LIST), HttpStatus.INTERNAL_SERVER_ERROR, ex);
        }


        return response.getBody().getData();
    }

    @Override
    public ResourceCategoryByIdWrapper getResourceCategoryById(Map<String, Object> pathParams, Map<String, Object> queryParams) {
        LOGGER.info("Adapter Web Client for getResourceCategoryById Started");

        HttpResponse<SuccessResponse<ResourceCategoryByIdWrapper>> response;
        ParameterizedTypeReference<SuccessResponse<ResourceCategoryByIdWrapper>> responseType = new ParameterizedTypeReference<>() {
        };

        String invokeUrl = webClientUtil.buildUlr(getResourceCategoryByIdUrl, pathParams, queryParams);
        try {
            LOGGER.info("invokeUrl={} | client call started in getResourceCategoryById", invokeUrl);
            response = restClient.getRequest(
                    invokeUrl,
                    null,
                    responseType
            );
        } catch (ApiResponseException ex) {
            LOGGER.error("ApiResponseException occur when calling getResourceCandidateInfo", ex);
            String message = filterOutExceptionMessage(ex);
            throw new ClientException(message, ErrorConstants.COMMON_API_RESPONSE_EXCEPTION_CODE, ErrorConstants.ADAPTER_API_CALL_FAILED, ErrorField.of(null, null, ErrorConstants.ERROR_GETTING_RESOURCE_CANDIDATE_BY_INFO), ex.getStatus(), ex);
        } catch (ResourceAccessException ex) {
            LOGGER.error("Resource Access Exception is occur in getResourceCandidateById API ", ex);
            throw new ClientException(ErrorConstants.ERROR_GETTING_RESOURCE_CANDIDATE_BY_INFO, ErrorConstants.ERROR_GETTING_RESOURCE_CANDIDATE_BY_INFO_CODE, ErrorConstants.ADAPTER_API_CALL_FAILED, ErrorField.of(ErrorConstants.ERROR_GETTING_RESOURCE_CANDIDATE_BY_INFO_CODE, null, ErrorConstants.ERROR_GETTING_PRODUCT_SPECIFICATION), HttpStatus.INTERNAL_SERVER_ERROR, ex);
        }

        ResourceCategoryByIdWrapper resourceCategoryByIdWrapper = new ResourceCategoryByIdWrapper();
        resourceCategoryByIdWrapper.setResourceCategory(response.getBody().getData().getResourceCategory());

        return resourceCategoryByIdWrapper;
    }

    @Override
    public ResourceCategoryInfoWrapper getResourceCategoryInfo(Map<String, Object> pathParams, Map<String, Object> queryParams) {
        LOGGER.info("Adapter Web Client for getResourceCategoryInfo Started");

        HttpResponse<SuccessResponse<ResourceCategoryInfoWrapper>> response;
        ParameterizedTypeReference<SuccessResponse<ResourceCategoryInfoWrapper>> responseType = new ParameterizedTypeReference<>() {
        };

        String invokeUrl = webClientUtil.buildUlr(getResourceCategoryInfoUrl, pathParams, queryParams);
        try {
            LOGGER.info("invokeUrl={} | client call started in getResourceCategoryInfo", invokeUrl);
            response = restClient.getRequest(
                    invokeUrl,
                    null,
                    responseType
            );
        } catch (ApiResponseException ex) {
            LOGGER.error("ApiResponseException occur when calling getResourceCategoryInfo", ex);
            String message = filterOutExceptionMessage(ex);
            throw new ClientException(message, ErrorConstants.COMMON_API_RESPONSE_EXCEPTION_CODE, ErrorConstants.ADAPTER_API_CALL_FAILED, ErrorField.of(null, null, ErrorConstants.ERROR_GETTING_RESOURCE_CANDIDATE_BY_INFO), ex.getStatus(), ex);
        } catch (ResourceAccessException ex) {
            LOGGER.error("Resource Access Exception is occur in getResourceCategoryInfo API ", ex);
            throw new ClientException(ErrorConstants.ERROR_GETTING_RESOURCE_CANDIDATE_BY_INFO, ErrorConstants.ERROR_GETTING_RESOURCE_CANDIDATE_BY_INFO_CODE, ErrorConstants.ADAPTER_API_CALL_FAILED, ErrorField.of(ErrorConstants.ERROR_GETTING_RESOURCE_CANDIDATE_BY_INFO_CODE, null, ErrorConstants.ERROR_GETTING_PRODUCT_SPECIFICATION), HttpStatus.INTERNAL_SERVER_ERROR, ex);
        }

        ResourceCategoryInfoWrapper resourceCandidateInfoWrapper = new ResourceCategoryInfoWrapper();
        resourceCandidateInfoWrapper.setResourceCategory(response.getBody().getData().getResourceCategory());
        resourceCandidateInfoWrapper.setTotalCount(response.getBody().getTotalCount());
        return resourceCandidateInfoWrapper;
    }

    @Override
    public ServiceCategoryByIdWrapper getServiceCategoryById(Map<String, Object> pathParams, Map<String, Object> queryParams) {
        LOGGER.info("Adapter Web Client for getResourceCategoryById Started");

        HttpResponse<SuccessResponse<ServiceCategoryByIdWrapper>> response;
        ParameterizedTypeReference<SuccessResponse<ServiceCategoryByIdWrapper>> responseType = new ParameterizedTypeReference<>() {
        };

        String invokeUrl = webClientUtil.buildUlr(getServiceCategoryByIdUrl, pathParams, queryParams);
        try {
            LOGGER.info("invokeUrl={} | client call started in getResourceCategoryById", invokeUrl);
            response = restClient.getRequest(
                    invokeUrl,
                    null,
                    responseType
            );
        } catch (ApiResponseException ex) {
            LOGGER.error("ApiResponseException occur when calling getResourceCandidateInfo", ex);
            String message = filterOutExceptionMessage(ex);
            throw new ClientException(message, ErrorConstants.COMMON_API_RESPONSE_EXCEPTION_CODE, ErrorConstants.ADAPTER_API_CALL_FAILED, ErrorField.of(null, null, ErrorConstants.ERROR_GETTING_RESOURCE_CANDIDATE_BY_INFO), ex.getStatus(), ex);
        } catch (ResourceAccessException ex) {
            LOGGER.error("Resource Access Exception is occur in getResourceCandidateById API ", ex);
            throw new ClientException(ErrorConstants.ERROR_GETTING_RESOURCE_CANDIDATE_BY_INFO, ErrorConstants.ERROR_GETTING_RESOURCE_CANDIDATE_BY_INFO_CODE, ErrorConstants.ADAPTER_API_CALL_FAILED, ErrorField.of(ErrorConstants.ERROR_GETTING_RESOURCE_CANDIDATE_BY_INFO_CODE, null, ErrorConstants.ERROR_GETTING_PRODUCT_SPECIFICATION), HttpStatus.INTERNAL_SERVER_ERROR, ex);
        }

        ServiceCategoryByIdWrapper serviceCategoryByIdWrapper = new ServiceCategoryByIdWrapper();
        serviceCategoryByIdWrapper.setServiceCategory(response.getBody().getData().getServiceCategory());

        return serviceCategoryByIdWrapper;
    }

    @Override
    public ServiceCategoryInfoWrapper getServiceCategoryInfo(Map<String, Object> pathParams, Map<String, Object> queryParams) {
        LOGGER.info("Adapter Web Client for getResourceCategoryInfo Started");

        HttpResponse<SuccessResponse<ServiceCategoryInfoWrapper>> response;
        ParameterizedTypeReference<SuccessResponse<ServiceCategoryInfoWrapper>> responseType = new ParameterizedTypeReference<>() {
        };

        String invokeUrl = webClientUtil.buildUlr(getServiceCategoryInfoUrl, pathParams, queryParams);
        try {
            LOGGER.info("invokeUrl={} | client call started in getResourceCategoryInfo", invokeUrl);
            response = restClient.getRequest(
                    invokeUrl,
                    null,
                    responseType
            );
        } catch (ApiResponseException ex) {
            LOGGER.error("ApiResponseException occur when calling getResourceCategoryInfo", ex);
            String message = filterOutExceptionMessage(ex);
            throw new ClientException(message, ErrorConstants.COMMON_API_RESPONSE_EXCEPTION_CODE, ErrorConstants.ADAPTER_API_CALL_FAILED, ErrorField.of(null, null, ErrorConstants.ERROR_GETTING_RESOURCE_CANDIDATE_BY_INFO), ex.getStatus(), ex);
        } catch (ResourceAccessException ex) {
            LOGGER.error("Resource Access Exception is occur in getResourceCategoryInfo API ", ex);
            throw new ClientException(ErrorConstants.ERROR_GETTING_RESOURCE_CANDIDATE_BY_INFO, ErrorConstants.ERROR_GETTING_RESOURCE_CANDIDATE_BY_INFO_CODE, ErrorConstants.ADAPTER_API_CALL_FAILED, ErrorField.of(ErrorConstants.ERROR_GETTING_RESOURCE_CANDIDATE_BY_INFO_CODE, null, ErrorConstants.ERROR_GETTING_PRODUCT_SPECIFICATION), HttpStatus.INTERNAL_SERVER_ERROR, ex);
        }

        ServiceCategoryInfoWrapper serviceCategoryInfoWrapper = new ServiceCategoryInfoWrapper();
        serviceCategoryInfoWrapper.setServiceCategory(response.getBody().getData().getServiceCategory());
        serviceCategoryInfoWrapper.setTotalCount(response.getBody().getTotalCount());
        return serviceCategoryInfoWrapper;
    }

    private static String filterOutExceptionMessage(ApiResponseException ex) {
        String[] split = ex.getMessage().split("DomainException:");
        if (split.length == 2) {
            String firstString = split[1];
            String[] message = firstString.split("  ");
            return message[0].replaceAll("\\\\n", "");
        }
        return null;
    }
}
