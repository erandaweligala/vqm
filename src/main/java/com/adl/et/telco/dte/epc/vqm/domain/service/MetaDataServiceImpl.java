package com.adl.et.telco.dte.epc.vqm.domain.service;

import com.adl.et.telco.dte.epc.vqm.application.constant.AppConstants;
import com.adl.et.telco.dte.epc.vqm.application.transport.response.ProductOfferingPriceResponse;
import com.adl.et.telco.dte.epc.vqm.application.transport.response.RateTypeResponse;
import com.adl.et.telco.dte.epc.vqm.domain.boundary.*;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.*;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.productoffering.ProductOfferingPrice;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.servicespecification.ServiceSpecification;
import com.adl.et.telco.dte.epc.vqm.domain.meta_data.WorkFlowEntityWrapper;
import com.adl.et.telco.dte.epc.vqm.domain.service.utils.AsyncResults;
import com.adl.et.telco.dte.epc.vqm.external.impl.MetaDataMGtRepositoryImpl;
import com.adl.et.telco.dte.epc.vqm.external.impl.ResourceCandidateRepositoryImpl;
import com.adl.et.telco.dte.epc.vqm.external.repository.RelatedPartyRepositoryInterface;
import com.adl.et.telco.dte.epc.vqm.external.repository.WorkFlowRepositoryInterface;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;

import static com.adl.et.telco.dte.epc.vqm.application.constant.AppConstants.*;

@Service
public class MetaDataServiceImpl implements MetaDataService, MetaDataManagementService {

    @Value("${fields.getCategories}")
    private String getCategoryFields;

    @Value("${fields.getProductTemplates}")
    private String getProductTemplatesFields;

    @Value("${fields.getProductOffering}")
    private String getProductOfferingFields;

    @Value("${fields.getServiceCandidate}")
    private String getServiceCandidateFields;

    @Value("${fields.getResourceCandidate}")
    private String getResourceCandidateFields;

    @Value("${fields.singleProductOfferingList}")
    private String getProductOfferingListFields;

    @Value("${timeout.mainCanvasMetaData}")
    private Long getMainCanvasMetaDataTimeOut;

    @Value("${timeout.candidateMetaData}")
    private Long getCandidateMetaDataTimeOut;

    @Value("${fields.getPlaces}")
    private String getPlaces;

    @Value("${fields.getChannels}")
    private String getChannels;

    @Value("${fields.getCatalogInfo}")
    private String getCatalogInfoFields;

    @Value("${fields.getMarketSegments}")
    private String getMarketSegments;

    @Value("${timeout.offerAvailability}")
    private Long getOfferAvailabilityTimeout;

    @Value("${fields.getServiceSpecification}")
    private String getServiceSpecification;


    private final AdapterClientInterface adapterClientInterface;
    private final AsyncAdaptorInterface asyncAdaptorInterface;

    private final OfferAvailabilityMetaDataService offerAvailabilityMetaDataService;
    private final ObjectMapper objectMapper;

    private static final Logger LOGGER = LogManager.getLogger(MetaDataServiceImpl.class);

    private final RelatedPartyRepositoryInterface relatedPartyRepositoryInterface;

    private final WorkFlowRepositoryInterface workFlowRepositoryInterface;

    private final ResourceCandidateRepositoryImpl resourceCandidateRepository;

    private final MetaDataMGtRepositoryImpl metaDataMGtRepositoryImpl;

    public MetaDataServiceImpl(AdapterClientInterface adapterClientInterface, AsyncAdaptorInterface asyncAdaptorInterface, OfferAvailabilityMetaDataService offerAvailabilityMetaDataService, ObjectMapper objectMapper, RelatedPartyRepositoryInterface relatedPartyRepositoryInterface, WorkFlowRepositoryInterface workFlowRepositoryInterface, ResourceCandidateRepositoryImpl resourceCandidateRepository, MetaDataMGtRepositoryImpl metaDataMGtRepositoryImpl) {
        this.adapterClientInterface = adapterClientInterface;
        this.asyncAdaptorInterface = asyncAdaptorInterface;
        this.offerAvailabilityMetaDataService = offerAvailabilityMetaDataService;
        this.objectMapper = objectMapper;
        this.relatedPartyRepositoryInterface = relatedPartyRepositoryInterface;
        this.workFlowRepositoryInterface = workFlowRepositoryInterface;
        this.resourceCandidateRepository = resourceCandidateRepository;
        this.metaDataMGtRepositoryImpl = metaDataMGtRepositoryImpl;
    }


    /**
     * Retrieves the main canvas metadata based on the specified offset, limit, and query parameters
     *
     * @param offset The offset for pagination
     * @param limit  The limit for pagination
     * @return The MainCanvasMetaData object containing the retrieved main canvas metadata
     */
    public MainCanvasMetaData getMainCanvasMetaData(String offset, String limit, String tenantId) {

        CompletableFuture<Object>[] completableFutures = asyncAdaptorInterface.supplyAll(getMainCanvasMetaDataTimeOut,
                () -> adapterClientInterface.getCategory(new HashMap<>(), mainCanvasMetaDataQueryParams(offset, limit, getCategoryFields), tenantId),
                () -> adapterClientInterface.getProductTemplates(new HashMap<>(), mainCanvasMetaDataQueryParams(offset, limit, getProductTemplatesFields), tenantId)
        );

        List<Category> category = AsyncResults.resultOf(completableFutures[0]);
        List<ProductTemplatesDto> productTemplatesDtos = AsyncResults.resultOf(completableFutures[1]);

        List<ProductTemplates> productTemplatesList = processProductTemplates(productTemplatesDtos);

        List<ProductTemplates> activeProductTemplates = productTemplatesList.stream()
                .filter(template -> ACTIVE.equals(template.getLifecycleStatus()))
                .collect(Collectors.toList());

        List<Category> activeCategories = new ArrayList<>();
        if (Objects.nonNull(category)) {
            activeCategories = category.stream()
                    .filter(cat -> ACTIVE.equalsIgnoreCase(cat.getLifecycleStatus()))
                    .collect(Collectors.toList());
        }


        MainCanvasMetaData mainCanvasMetaData = new MainCanvasMetaData();
        mainCanvasMetaData.setCategory(activeCategories);
        mainCanvasMetaData.setProductTemplates(activeProductTemplates);

        return mainCanvasMetaData;
    }


    /**
     * Retrieves the price plan metadata based on the specified offset, limit, and query parameters
     *
     * @param offset The offset for pagination
     * @param limit  The limit for pagination
     * @return The PricePlanMetaData object containing the retrieved price plan metadata
     */
    public RateTypeResponse getRateType(String offset, String limit, String priceType) {

        ProductOfferingPriceWrapper productOfferingPrice = adapterClientInterface.getProductOfferingPrice(new HashMap<>(), pricePlanMetaDataQueryParams(offset, limit, priceType));

        List<ProductOfferingPrice> productOfferingPrices = Objects.nonNull(productOfferingPrice)
                ? productOfferingPrice.getProductOfferingPrices()
                : null;

        List<ProductOfferingPriceResponse> productOfferingPriceResponseList;

        RateTypeResponse rateTypeResponse = new RateTypeResponse();

        if (Objects.isNull(productOfferingPrices)) {
            LOGGER.warn("No product offering price returned by the adapter in getRateType | offset={} | limit={} | priceType={}", offset, limit, priceType);
            rateTypeResponse.setProductOfferingPrice(new ArrayList<>());
            return rateTypeResponse;
        }

        productOfferingPriceResponseList = productOfferingPrices.stream().map(rs -> {
            ProductOfferingPriceResponse productOfferingPriceResponse = new ProductOfferingPriceResponse();
            productOfferingPriceResponse.setId(rs.getId());
            productOfferingPriceResponse.setName(rs.getName());
            productOfferingPriceResponse.setHref(rs.getHref());
            productOfferingPriceResponse.setDescription(rs.getDescription());
            productOfferingPriceResponse.setPriceType(rs.getPriceType());
            productOfferingPriceResponse.setType(rs.getType());
            productOfferingPriceResponse.setBaseType(rs.getBaseType());

            return productOfferingPriceResponse;
        }).collect(Collectors.toList());
        rateTypeResponse.setProductOfferingPrice(productOfferingPriceResponseList);
        return rateTypeResponse;

    }


    /**
     * Retrieves the candidate metadata based on the specified offset, limit, and query parameters
     *
     * @param offset The offset for pagination
     * @param limit  The limit for pagination
     * @return The CandidateMetaData object containing the retrieved candidate metadata
     */
    public CandidateMetaData getCandidateMetaData(String offset, String limit, String serviceSpecificationIds, String resourceSpecificationId, String tenantId) {
        LOGGER.info("Method execution started in getCandidateMetaData | offset={} | limit={} | serviceSpecificationId={} | resourceSpecificationId={}", offset, limit, serviceSpecificationIds, resourceSpecificationId);
        // call service specification
        List<ServiceSpecification> serviceSpecification = adapterClientInterface.getServiceSpecification(
                Collections.emptyMap(),
                getServiceSpecificationQueryParams(offset, limit, serviceSpecificationIds)
        );
        List<String> parentAndChildIds = getParentAndChildIds(serviceSpecification, serviceSpecificationIds);
        CompletableFuture<Object>[] completableFutures = asyncAdaptorInterface.supplyAll(getCandidateMetaDataTimeOut,
                () -> {
                    if (Objects.nonNull(serviceSpecificationIds)) {
                        return adapterClientInterface.getServiceCandidate(new HashMap<>(), serviceCandidateQueryParams(offset, limit, parentAndChildIds, getServiceCandidateFields), tenantId);
                    }
                    return new ArrayList<>();
                },
                () -> {
                    if (Objects.nonNull(resourceSpecificationId)) {


                        return resourceCandidateRepository.getResourceCandidate(resourceSpecificationId);
                    }
                    return new ArrayList<>();
                }
        );


        List<ServiceCandidate> serviceCandidates = AsyncResults.resultOf(completableFutures[0]);
        List<ResourceCandidate> resourceCandidates = AsyncResults.resultOf(completableFutures[1]);


        CandidateMetaData candidateMetaData = new CandidateMetaData();
        candidateMetaData.setServiceCandidateList(serviceCandidates);
        candidateMetaData.setResourceCandidateList(resourceCandidates);
        LOGGER.info("Method execution completed in getCandidateMetaData | offset={} | limit={} | serviceSpecificationId={} | resourceSpecificationId={}", offset, limit, serviceSpecificationIds, resourceSpecificationId);
        if (LOGGER.isDebugEnabled()) {
            LOGGER.debug("Method execution completed in getCandidateMetaData | response={}", toJson(candidateMetaData));
        }

        return candidateMetaData;
    }

    private List<String> getParentAndChildIds(List<ServiceSpecification> serviceSpecifications, String serSpecificationIds) {
        List<String> parentsAndChildIds = new ArrayList<>();
        if (Objects.nonNull(serviceSpecifications) && !serviceSpecifications.isEmpty()) {
            for (ServiceSpecification serviceSpecification : serviceSpecifications) {
                parentsAndChildIds.add(serviceSpecification.getId());
            }
        }
        if (Objects.nonNull(serSpecificationIds)) {
            parentsAndChildIds.addAll(Arrays.asList(serSpecificationIds.split(DELIMITER)));
        }
        return parentsAndChildIds;
    }

    /**
     * Retrieves the Simple product offerings metadata based on the specified offset, limit, and query parameters
     *
     * @param offset The offset for pagination
     * @param limit  The limit for pagination
     * @return The ProductOfferingMetaData object containing the retrieved price plan metadata
     */
    public SimpleProductOfferings getSimpleProductOfferingsMetaData(String offset, String limit) {

        LOGGER.info("Method execution started getSimpleProductOfferingsMetaData");
        List<ProductOfferingList> productOfferingLists = adapterClientInterface.getProductOfferingList(new HashMap<>(), mainCanvasMetaDataQueryParams(offset, limit, getProductOfferingListFields));


        if (LOGGER.isDebugEnabled()) {
            LOGGER.debug("Method execution started getSimpleProductOfferingsMetaData |response before filter{}", toJson(productOfferingLists));
        }
        List<ProductOfferingList> filteredList = Objects.isNull(productOfferingLists)
                ? new ArrayList<>()
                : productOfferingLists.stream()
                .filter(offeringList -> !Boolean.TRUE.equals(offeringList.getIsBundle()) && ACTIVE.equalsIgnoreCase(offeringList.getLifecycleStatus()))
                .collect(Collectors.toList());

        if (LOGGER.isDebugEnabled()) {
            LOGGER.debug("Method execution started getSimpleProductOfferingsMetaData |response{}", toJson(filteredList));
        }
        SimpleProductOfferings simpleProductOfferings = new SimpleProductOfferings();
        simpleProductOfferings.setProductOfferingList(filteredList);
        return simpleProductOfferings;


    }

    /**
     * Retrieves the offer Availability metadata based on the specified offset, limit, and query parameters
     *
     * @param offset The offset for pagination
     * @param limit  The limit for pagination
     * @return The offerAvailabilityMetaData object containing the retrieved offer Availability metadata
     */
    public OfferAvailability getOfferAvailability(String tenantId, String offset, String limit) {

        CompletableFuture<Object>[] completableFutures = asyncAdaptorInterface.supplyAll(getOfferAvailabilityTimeout,

                () -> offerAvailabilityMetaDataService.getPlace(offset, limit),
                () -> offerAvailabilityMetaDataService.getChannel(offset, limit),
                () -> offerAvailabilityMetaDataService.getMarketSegment(offset, limit)
        );

        List<Place> place = AsyncResults.resultOf(completableFutures[0]);
        List<Channel> channel = AsyncResults.resultOf(completableFutures[1]);
        List<MarketSegment> marketSegment = AsyncResults.resultOf(completableFutures[2]);


        OfferAvailability offerAvailability = new OfferAvailability();
        offerAvailability.setPlace(place);
        offerAvailability.setChannel(channel);
        offerAvailability.setMarketSegment(marketSegment);


        return offerAvailability;
    }


    /**
     * Get all the main canvas query parameters to a hashmap
     *
     * @param offset offset
     * @param limit  limit
     * @param fields fields
     * @return query parameter hashmap
     */
    private Map<String, Object> mainCanvasMetaDataQueryParams(String offset, String limit, String fields) {
        Map<String, Object> getQueryParams = new HashMap<>();
        getQueryParams.put(AppConstants.FIELDS, fields);
        getQueryParams.put(AppConstants.OFFSET, offset);
        getQueryParams.put(AppConstants.LIMIT, limit);
        return getQueryParams;
    }


    /**
     * Get all the price plan query parameters to a hashmap
     *
     * @param offset    offset
     * @param limit     limit
     * @param priceType priceType
     * @return query parameter hashmap
     */
    private Map<String, Object> pricePlanMetaDataQueryParams(String offset, String limit, String priceType) {
        Map<String, Object> getQueryParams = new HashMap<>();
        getQueryParams.put(AppConstants.OFFSET, offset);
        getQueryParams.put(AppConstants.LIMIT, limit);
        getQueryParams.put(AppConstants.PRICE_TYPE, priceType);
        return getQueryParams;
    }


    /**
     * Get all the service candidate query parameters to a hashmap
     *
     * @param offset                  offset
     * @param limit                   limit
     * @param fields                  fields
     * @param serviceSpecificationIds serviceSpecificationId
     * @return query parameter hashmap
     */
    private Map<String, Object> serviceCandidateQueryParams(String offset, String limit, List<String> serviceSpecificationIds, String fields) {
        Map<String, Object> getQueryParams = new HashMap<>();
        getQueryParams.put(AppConstants.FIELDS, fields);
        getQueryParams.put(AppConstants.OFFSET, offset);
        getQueryParams.put(AppConstants.LIMIT, limit);
        getQueryParams.put("serviceSpecificationId", String.join(",", serviceSpecificationIds));
        return getQueryParams;
    }


    /**
     * Processes a list of ProductTemplatesDto objects and returns a list of ProductTemplates objects
     *
     * @param productTemplatesDtos list of ProductTemplatesDto objects to process
     * @return A list of ProductTemplates objects processed from the given ProductTemplatesDto list
     */
    private List<ProductTemplates> processProductTemplates(List<ProductTemplatesDto> productTemplatesDtos) {
        if (Objects.isNull(productTemplatesDtos)) {
            return new ArrayList<>();
        }
        return productTemplatesDtos.stream()
                .map(productTemplatesDto -> {
                    String serviceSpecificationId = (productTemplatesDto.getServiceSpecification() == null
                            || productTemplatesDto.getServiceSpecification().isEmpty()) ? "" : productTemplatesDto.getServiceSpecification().get(0).getId();
                    String resourceSpecificationId = (productTemplatesDto.getResourceSpecification() == null
                            || productTemplatesDto.getResourceSpecification().isEmpty()) ? "" : productTemplatesDto.getResourceSpecification().get(0).getId();
                    return new ProductTemplates(
                            productTemplatesDto.getId(),
                            productTemplatesDto.getHref(),
                            productTemplatesDto.getDescription(),
                            productTemplatesDto.getLifecycleStatus(),
                            productTemplatesDto.getName(),
                            productTemplatesDto.getVersion(),
                            serviceSpecificationId,
                            resourceSpecificationId
                    );
                })
                .collect(Collectors.toList());
    }

    /**
     * Retrieves the catalog info for the given ID
     *
     * @param id the ID of the catalog info  to retrieve
     * @return the CatalogInfoWrapper object for the given ID
     */

    public CatalogInfoWrapper getCatalogInfoById(String offset, String limit, String id) {
        CatalogInfoDtoWrapper catalogInfo = adapterClientInterface.getCatalogInfoDto(new HashMap<>(), catalogInfoQueryParams(offset, limit, id, getCatalogInfoFields));

        CatalogInfoWrapper catalogInfoWrapper = new CatalogInfoWrapper();
        if (Objects.isNull(catalogInfo)) {
            LOGGER.warn("No catalog info returned by the adapter in getCatalogInfoById | id={}", id);
            catalogInfoWrapper.setCatalogInfoList(new ArrayList<>());
            return catalogInfoWrapper;
        }

        List<CatalogInfo> catalogInfoArray = new ArrayList<>();
        if (Objects.nonNull(catalogInfo.getCatalogInfoList())) {
            catalogInfoArray = catalogInfo.getCatalogInfoList().stream()
                    .map(rs -> {
                        CatalogInfo catalogInfoResponse = new CatalogInfo();
                        catalogInfoResponse.setId(rs.getId());
                        catalogInfoResponse.setName(rs.getName());
                        catalogInfoResponse.setCatalogType(rs.getCatalogType());
                        catalogInfoResponse.setLifecycleStatus(rs.getLifecycleStatus());
                        catalogInfoResponse.setValidFor(rs.getValidFor());
                        catalogInfoResponse.setRelatedParty(rs.getRelatedParty());
                        catalogInfoResponse.setCategory(rs.getCategory());
                        catalogInfoResponse.setDescription(rs.getDescription());
                        return catalogInfoResponse;

                    }).collect(Collectors.toList());
        }

        catalogInfoWrapper.setCatalogInfoList(catalogInfoArray);
        catalogInfoWrapper.setTotalCount(catalogInfo.getTotalCount());
        return catalogInfoWrapper;

    }

    /**
     * Get all the catalogInfo query parameters to a hashmap
     *
     * @param offset offset
     * @param limit  limit
     * @param fields fields
     * @param id     id
     * @return query parameter hashmap
     */

    private Map<String, Object> catalogInfoQueryParams(String offset, String limit, String id, String fields) {
        Map<String, Object> getQueryParams = new HashMap<>();
        getQueryParams.put(AppConstants.FIELDS, fields);
        getQueryParams.put(AppConstants.OFFSET, offset);
        getQueryParams.put(AppConstants.LIMIT, limit);
        getQueryParams.put(ID, id);
        return getQueryParams;
    }

    /**
     * Retrieves related party metadata to a list
     *
     * @return array list relatedPartyList containing the retrieved getRelatedParty metadata
     */

    @Override
    public List<Roles> getRoles() {
        List<Roles> relatedParties = relatedPartyRepositoryInterface.findAllBy();
        if (Objects.isNull(relatedParties)) {
            return new ArrayList<>();
        }
        return relatedParties.stream()
                .map(data -> {
                    Roles relatedParty = new Roles();
                    relatedParty.setId(data.getId());
                    relatedParty.setName(data.getName());
                    relatedParty.setRoleType(data.getRoleType());
                    relatedParty.setDescription(data.getDescription());
                    relatedParty.setStatus(data.getStatus());
                    return relatedParty;
                }).collect(Collectors.toList());
    }

    /**
     * Retrieves workFlow metadata to a list
     *
     * @return array list workFlowList containing the retrieved getWorkFlow metadata
     */
    @Override
    public List<WorkFlow> getWorkFlow() {
        List<WorkFlow> workFlows = workFlowRepositoryInterface.findAllBy();
        if (Objects.isNull(workFlows)) {
            return new ArrayList<>();
        }
        return workFlows.stream()
                .map(data -> {
                    WorkFlow workFlow = new WorkFlow();
                    workFlow.setId(data.getId());
                    workFlow.setStatus(data.getStatus());
                    workFlow.setWorkflowType(data.getWorkflowType());
                    workFlow.setFedWorkFlow(data.getFedWorkFlow());
                    workFlow.setOrderingWF(data.getOrderingWF());
                    workFlow.setDesc(data.getDesc());
                    return workFlow;
                }).collect(Collectors.toList());
    }


    private Map<String, Object> getServiceSpecificationQueryParams(String offset, String limit, String serviceSpecificationIds) {
        Map<String, Object> getQueryParams = new HashMap<>();
        getQueryParams.put(AppConstants.FIELDS, ID);
        getQueryParams.put(AppConstants.OFFSET, offset);
        getQueryParams.put(AppConstants.LIMIT, limit);
        getQueryParams.put(FILTERS, generateFilters(serviceSpecificationIds));
        return getQueryParams;
    }

    private String generateFilters(String serviceSpecificationIds) {
        String generatedFilterForServiceSpecification = null;
        if (Objects.nonNull(serviceSpecificationIds)) {
            String[] serviceSpecificationIdsList = serviceSpecificationIds.split(DELIMITER);
            List<String> specificationFormats = new ArrayList<>();
            for (String serviceSpecificationId : serviceSpecificationIdsList) {
                String specificationFormat = String.format(SERVICE_SPEC_RELATIONSHIP_GET_FORMATTER, serviceSpecificationId);
                specificationFormats.add(specificationFormat);
            }
            generatedFilterForServiceSpecification = String.join(DELIMITER, specificationFormats);
        }
        return generatedFilterForServiceSpecification;
    }


    public WorkFlowEntityWrapper getFedWorkFlows(String id, String name, String offset, String limit) {
        LOGGER.info("Method execution Started getFedWorkFlows");
        if (LOGGER.isDebugEnabled()) {
            LOGGER.debug("Method execution Started getFedWorkFlows | id={} | name={} | offset={} | limit={}", id, name, offset, limit);
        }
        WorkFlowEntityWrapper fedWorkFlows = adapterClientInterface.getFedWorkFlows(id, name, offset, limit);
        LOGGER.info("Method execution completed getFedWorkFlows");
        if (LOGGER.isDebugEnabled()) {
            LOGGER.debug("Method execution completed getFedWorkFlows | id={} | name={} | offset={} | limit={} | fedWorkFlows={}", id, name, offset, limit, toJson(fedWorkFlows));
        }
        return fedWorkFlows;
    }

    @Override
    public MetaDataEntityWrapper getMetaDataTypes(String metaDataType, String status, String tenantId) {

        List<MetaDataEntity> metaDataEntityList = metaDataMGtRepositoryImpl.findByMetaDataType(metaDataType);

        if (Objects.isNull(metaDataEntityList)) {
            LOGGER.warn("No metadata entities found in getMetaDataTypes | metaDataType={}", metaDataType);
            metaDataEntityList = new ArrayList<>();
        }

        if (metaDataType != null && status == null) {
            metaDataEntityList = metaDataEntityList.stream()
                    .filter(entity -> ACTIVE.equals(entity.getStatus()))
                    .collect(Collectors.toList());
        }

        List<MetaDataResponseDTO> responseDTOList = metaDataEntityList.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());

        MetaDataEntityWrapper metaDataEntityWrapper = new MetaDataEntityWrapper();
        metaDataEntityWrapper.setMetaDataTypes(responseDTOList);

        return metaDataEntityWrapper;


    }

    private MetaDataResponseDTO convertToDTO(MetaDataEntity metaDataEntity) {
        MetaDataResponseDTO dto = new MetaDataResponseDTO();
        dto.setId(metaDataEntity.getId());
        dto.setName(metaDataEntity.getName());
        dto.setMetaDataType(metaDataEntity.getMetaDataType());
        dto.setStatus(metaDataEntity.getStatus());
        dto.setDescription(metaDataEntity.getDescription());
        return dto;
    }


    @Override
    public AlgoTypeEntityWrapper getAlgoType(String name, String status, String tenantId) {

        LOGGER.info("Method execution Started getAlgoTypes");
        List<AlgoType> algoTypeEntityList = metaDataMGtRepositoryImpl.findAlgoTypes(name);

        if (Objects.isNull(algoTypeEntityList)) {
            LOGGER.warn("No algo types found in getAlgoType | name={}", name);
            algoTypeEntityList = new ArrayList<>();
        }

        if (name == null && status == null) {
            algoTypeEntityList = algoTypeEntityList.stream()
                    .filter(entity -> ACTIVE.equals(entity.getStatus()))
                    .collect(Collectors.toList());
        }

        if (LOGGER.isDebugEnabled()) {
            LOGGER.debug("Method execution completed | response ={}", toJson(algoTypeEntityList));
        }
        List<AlgoTypesEntityDTO> algoDTOList = algoTypeEntityList.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());


        AlgoTypeEntityWrapper algoTypeEntityWrapper = new AlgoTypeEntityWrapper();
        algoTypeEntityWrapper.setAlgoTypes(algoDTOList);

        return algoTypeEntityWrapper;
    }


    private AlgoTypesEntityDTO convertToDTO(AlgoType algoType) {
        AlgoTypesEntityDTO dto = new AlgoTypesEntityDTO();
        dto.setId(algoType.getId());
        dto.setName(algoType.getName());
        dto.setPlanType(algoType.getPlanType());
        dto.setStatus(algoType.getStatus());
        dto.setDescription(algoType.getDescription());
        return dto;
    }

    /**
     * Serialize a value for diagnostic logging. A logging concern must never fail the request it is
     * describing, so a serialization failure is reported and the value's own representation is used instead.
     *
     * @param value value to serialize
     * @return the JSON form of the value, or its {@code toString} form when it cannot be serialized
     */
    private String toJson(Object value) {
        try {
            return objectMapper.writeValueAsString(value);
        } catch (JsonProcessingException ex) {
            LOGGER.warn("Unable to serialize value for logging", ex);
            return String.valueOf(value);
        }
    }


}