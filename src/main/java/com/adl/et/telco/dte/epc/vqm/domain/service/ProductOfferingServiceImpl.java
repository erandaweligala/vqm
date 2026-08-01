package com.adl.et.telco.dte.epc.vqm.domain.service;

import com.adl.et.telco.dte.epc.vqm.application.constant.AppConstants;
import com.adl.et.telco.dte.epc.vqm.domain.boundary.AdapterClientInterface;
import com.adl.et.telco.dte.epc.vqm.domain.boundary.AsyncAdaptorInterface;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.*;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.getproducttemplates.ProductSpecAttributeTemp;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.life_cycle_managment.ChangeHistoryResponse;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.life_cycle_managment.StatusHistoryProductOffering;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.po.ProductOfferingInfoByIdResponse;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.productoffering.ProductOfferingInfo;
import com.adl.et.telco.dte.epc.vqm.domain.util.OfferingMappingUtils;
import com.adl.et.telco.dte.epc.vqm.external.repository.LocationRepositoryInterface;
import lombok.SneakyThrows;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Service;

import java.net.URLDecoder;
import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;

import static com.adl.et.telco.dte.epc.vqm.application.constant.AppConstants.*;

@Service
public class ProductOfferingServiceImpl implements com.adl.et.telco.dte.epc.vqm.domain.boundary.ProductOfferingService {

    @Value("${fields.searchProductOffering}")
    private String getProductOffering;

    @Value("${fields.getProductTemplates}")
    private String getProductTemplatesFields;

    private final MongoTemplate mongoTemplate;

    private final AdapterClientInterface adapterClientInterface;

    private final AsyncAdaptorInterface asyncAdaptorInterface;

    private final LocationRepositoryInterface locationRepositoryInterface;

    private final OfferingMappingUtils offeringMappingUtils;

    public ProductOfferingServiceImpl(MongoTemplate mongoTemplate, AdapterClientInterface adapterClientInterface, AsyncAdaptorInterface asyncAdaptorInterface, LocationRepositoryInterface locationRepositoryInterface, OfferingMappingUtils offeringMappingUtils) {
        this.mongoTemplate = mongoTemplate;
        this.adapterClientInterface = adapterClientInterface;
        this.asyncAdaptorInterface = asyncAdaptorInterface;
        this.locationRepositoryInterface = locationRepositoryInterface;
        this.offeringMappingUtils = offeringMappingUtils;
    }


    @SneakyThrows
    public ProductOfferingWrapper getProductOfferingList(String offset, String limit, String offeringId, String offeringName, String lifecycleStatus) {

        List<ProductOffering> productOfferings;
        ProductOfferingWrapper productOfferingWrapper = new ProductOfferingWrapper();
        if (Objects.isNull(lifecycleStatus)) {
            lifecycleStatus = "Reject,Active,Launch,Retire,Obsolete,Testing,Draft";
        }
        ProductOfferingDtoWrapper productOfferingsDto = adapterClientInterface.getProductOfferingsDto(new HashMap<>(), getQueryParams(offset, limit, offeringId, offeringName, lifecycleStatus, getProductOffering));
        if (Objects.nonNull(productOfferingsDto)) {
            productOfferings = productOfferingsDto.getProductOfferingList().stream().map(dto -> {
                ProductOffering productOffering = new ProductOffering();
                productOffering.setId(dto.getId());
                productOffering.setDescription(dto.getDescription());
                productOffering.setName(dto.getName());
                productOffering.setVersion(dto.getVersion());
                productOffering.setLifecycleStatus(dto.getLifecycleStatus());

                productOffering.setSpecId(Objects.nonNull(dto.getProductSpecification()) ? dto.getProductSpecification().getId() : null);
                if (Boolean.TRUE.equals(dto.getIsBundle())) {
                    productOffering.setProductType(BUNDLED_PRODUCT);
                } else {
                    productOffering.setProductType(SIMPLE_PRODUCT);
                }
                return productOffering;
            }).collect(Collectors.toList());

            productOfferingWrapper.setProductOfferings(productOfferings);
            productOfferingWrapper.setCount(Integer.parseInt(productOfferingsDto.getTotalCount()));
        }


        return productOfferingWrapper;
    }


    /**
     * Get all the query parameters to a hashmap
     *
     * @param offset      offset
     * @param limit       limit
     * @param queryParams query parameters
     * @return query parameter hashmap
     */
    @SneakyThrows
    Map<String, Object> getQueryParams(String offset, String limit, String offeringId, String offeringName, String lifecycleStatus, String queryParams) {
        String decodedOfferingName = null;
        Map<String, Object> getQueryParams = new HashMap<>();
        getQueryParams.put("fields", queryParams);
        getQueryParams.put("offset", offset);
        getQueryParams.put("limit", limit);
        getQueryParams.put("offeringId", offeringId);
        if (Objects.nonNull(offeringName)) {
            decodedOfferingName = URLDecoder.decode(offeringName, "UTF-8");
        }
        getQueryParams.put("offeringName", decodedOfferingName);

        getQueryParams.put("lifecycleStatus", lifecycleStatus);

        getQueryParams.values().removeIf(Objects::isNull);
        return getQueryParams;
    }

    @Override
    @SneakyThrows
    public ProductOfferingInfoByIdResponse getProductOfferingById(String id, String specId) {
        CompletableFuture<Object>[] completableFutures = asyncAdaptorInterface.supplyAll(100000L,
                () -> adapterClientInterface.getProductOfferingById(Map.of(ID, id)),
                () -> adapterClientInterface.getProductTemplates(new HashMap<>(), mainCanvasMetaDataQueryParams(getProductTemplatesFields, specId), null),
                () -> locationRepositoryInterface.findAllLocationsNative(id)
        );

        ProductOfferingInfo productOffering = (ProductOfferingInfo) completableFutures[0].get();
        List<ProductTemplatesDto> productTemplatesDtos = (List<ProductTemplatesDto>) completableFutures[1].get();

        List<Location> locations = (List<Location>) completableFutures[2].get();
        ProductTemplatesDto productTemplatesDto = productTemplatesDtos.stream().findFirst().orElse(null);
        List<ProductSpecAttributeTemp> productSpecCharacteristic = new ArrayList<>();
        String resourceSpecId = null;
        String serviceSpecId = null;
        if (Objects.nonNull(productTemplatesDto)) {
            resourceSpecId = Objects.nonNull(productTemplatesDto.getResourceSpecification()) && !productTemplatesDto.getResourceSpecification().isEmpty() ? productTemplatesDto.getResourceSpecification().get(0).getId() : null;
            serviceSpecId = Objects.nonNull(productTemplatesDto.getServiceSpecification()) && !productTemplatesDto.getServiceSpecification().isEmpty() ? productTemplatesDto.getServiceSpecification().get(0).getId() : null;
            productSpecCharacteristic = productTemplatesDto.getProductSpecCharacteristic();
        }
        return offeringMappingUtils.createProductOfferingById(productOffering, locations, serviceSpecId, resourceSpecId, productSpecCharacteristic);
    }

    @Override
    public ChangeHistoryResponse getChangeHistoryResponseByOfferingId(String id) {
        Query query = new Query(Criteria.where("offeringId").is(id));
        StatusHistoryProductOffering statusHistoryProductOffering = mongoTemplate.findOne(query, StatusHistoryProductOffering.class);

        ChangeHistoryResponse changeHistoryResponse = new ChangeHistoryResponse();
        if (Objects.nonNull(statusHistoryProductOffering)) {
            changeHistoryResponse.setChangeHistory(statusHistoryProductOffering.getChangeHistoryList());
        }
        return changeHistoryResponse;
    }

    /**
     * Get all the main canvas query parameters to a hashmap
     *
     * @param fields fields
     * @return query parameter hashmap
     */
    private Map<String, Object> mainCanvasMetaDataQueryParams(String fields, String specId) {
        Map<String, Object> getQueryParams = new HashMap<>();
        getQueryParams.put(AppConstants.FIELDS, fields);
        getQueryParams.put(AppConstants.ID, specId);
        return getQueryParams;
    }


}
