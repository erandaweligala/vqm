package com.adl.et.telco.dte.epc.vqm.domain.service;

import com.adl.et.telco.dte.epc.vqm.application.constant.AppConstants;
import com.adl.et.telco.dte.epc.vqm.application.transport.response.PLAListResponse;
import com.adl.et.telco.dte.epc.vqm.domain.boundary.AdapterClientInterface;
import com.adl.et.telco.dte.epc.vqm.domain.boundary.PricePlanTemplateService;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.*;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.priceplantemplate.DisplayInfo;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.priceplantemplate.PLATemplateResponse;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.priceplantemplate.ProductOfferingPriceList;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.productoffering.ProductOfferingPrice;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class PricePlanTemplateServiceImpl implements PricePlanTemplateService {

    public static final Logger LOGGER = LogManager.getLogger(PricePlanTemplateServiceImpl.class);
    private final AdapterClientInterface adapterClientInterface;
    private final MongoTemplate mongoTemplate;

    public PricePlanTemplateServiceImpl(AdapterClientInterface adapterClientInterface, MongoTemplate mongoTemplate) {
        this.adapterClientInterface = adapterClientInterface;
        this.mongoTemplate = mongoTemplate;
    }

    /**
     * Retrieves the price plan information for the given ID
     *
     * @param id the ID of the price plan to retrieve
     * @return the PricePlanInfo object containing the retrieved price plan information
     */

    @Override
    public PLATemplateResponse getPLATemplateById(String id) {
        LOGGER.info("id={} Method execution started in getPLATemplateById", id);
        PriceLogicAlgorithm plaTemplateById = adapterClientInterface.getPLAById(Map.of("id", id), new HashMap<>());
        // call location mongoRepository
        Query query = new Query(Criteria.where("templateId").is(id));
        PricePlanTemplateLocation allLocationsNative = mongoTemplate.findOne(query, PricePlanTemplateLocation.class);
        PLATemplateResponse plaTemplateResponse = new PLATemplateResponse();

        if (Objects.nonNull(plaTemplateById)) {
            Locations displayInfoLocation = new Locations();
            List<Locations> locations = Objects.nonNull(allLocationsNative) ? allLocationsNative.getLocation() : new ArrayList<>();
            if (Objects.nonNull(locations)) {
                displayInfoLocation = locations.stream().filter(rs -> "displayInfo".equals(rs.getNodeName())).findFirst().orElse(new Locations());
            }
            DisplayInfo displayInfo = new DisplayInfo();
            displayInfo.setId(plaTemplateById.getId());
            displayInfo.setPriceType(plaTemplateById.getPriceType());
            displayInfo.setAlgoType(plaTemplateById.getAlgoType());
            displayInfo.setName(plaTemplateById.getName());
            displayInfo.setDescription(plaTemplateById.getDescription());
            displayInfo.setValidFor(plaTemplateById.getValidFor());
            displayInfo.setLocationX(displayInfoLocation.getLocationX());
            displayInfo.setLocationY(displayInfoLocation.getLocationY());
            plaTemplateResponse.setDisplayInfo(displayInfo);

            Algorithm algorithm = plaTemplateById.getAlgorithm();
            if (Objects.nonNull(algorithm) && Objects.nonNull(algorithm.getBasicInformation())) {
                plaTemplateResponse.setBasicInformation(setLocationBasicInfo(algorithm.getBasicInformation(), locations));
            }
            if (Objects.nonNull(algorithm) && Objects.nonNull(algorithm.getMatrixPrice())) {
                plaTemplateResponse.setMatrixPrice(setLocationMatrixPrice(algorithm.getMatrixPrice(), locations));
            }
        }
        LOGGER.info("id={} Method execution completed in getPLATemplateById", id);
        return plaTemplateResponse;
    }

    List<BasicInformation> setLocationBasicInfo(List<BasicInformation> basicInformationList, List<Locations> algorithmBasicInfoLocations) {
        List<BasicInformation> basicInformationLocations = new ArrayList<>();
        if (Objects.nonNull(algorithmBasicInfoLocations) && Objects.nonNull(basicInformationList)) {
            Map<String, Locations> locationsByNodeName = indexByNodeName(algorithmBasicInfoLocations);
            Locations noLocation = new Locations();
            for (BasicInformation basicInformation : basicInformationList) {
                Locations pricePlanTemplateLocations = locationsByNodeName.getOrDefault(basicInformation.getCode(), noLocation);
                BasicInformation basicInformation1 = new BasicInformation();
                basicInformation1.setIsVisible(basicInformation.getIsVisible());
                basicInformation1.setName(basicInformation.getName());
                basicInformation1.setCode(basicInformation.getCode());
                basicInformation1.setType(basicInformation.getType());
                basicInformation1.setFields(basicInformation.getFields());
                basicInformation1.setLocationX(pricePlanTemplateLocations.getLocationX());
                basicInformation1.setLocationY(pricePlanTemplateLocations.getLocationY());
                basicInformationLocations.add(basicInformation1);
            }
        }
        return basicInformationLocations;
    }

    List<MatrixPrice> setLocationMatrixPrice(List<MatrixPrice> matrixPriceList, List<Locations> matrixPriceLocationList) {
        List<MatrixPrice> matrixPrices = new ArrayList<>();
        if (Objects.nonNull(matrixPriceLocationList) && Objects.nonNull(matrixPriceList)) {
            Map<String, Locations> locationsByNodeName = indexByNodeName(matrixPriceLocationList);
            Locations noLocation = new Locations();
            for (MatrixPrice matrixPrice : matrixPriceList) {
                MatrixPrice matrixPrice1 = new MatrixPrice();
                Locations pricePlanTemplateLocations = locationsByNodeName.getOrDefault(matrixPrice.getCode(), noLocation);
                matrixPrice1.setIsVisible(matrixPrice.getIsVisible());
                matrixPrice1.setName(matrixPrice.getName());
                matrixPrice1.setCode(matrixPrice.getCode());
                matrixPrice1.setRowDatas(matrixPrice.getRowDatas());
                matrixPrice1.setBasicInformation(setMatrixBasicInformation(matrixPrice.getBasicInformation(), matrixPriceLocationList));
                matrixPrice1.setHeadDefinition(matrixPrice.getHeadDefinition());
                matrixPrice1.setLocationX(pricePlanTemplateLocations.getLocationX());
                matrixPrice1.setLocationY(pricePlanTemplateLocations.getLocationY());
                matrixPrices.add(matrixPrice1);
            }
        }
        return matrixPrices;
    }

    List<BasicInformation> setMatrixBasicInformation(List<BasicInformation> basicInformationList, List<Locations> pricePlanTemplateLocationList) {
        List<BasicInformation> basicInformations = new ArrayList<>();
        if (Objects.nonNull(pricePlanTemplateLocationList) && Objects.nonNull(basicInformationList)) {
            Map<String, Locations> locationsByNodeName = indexByNodeName(pricePlanTemplateLocationList);
            Locations noLocation = new Locations();
            for (BasicInformation basicInformation : basicInformationList) {
                Locations pricePlanTemplateLocations = locationsByNodeName.getOrDefault(basicInformation.getCode(), noLocation);
                BasicInformation basicInformation1 = new BasicInformation();
                basicInformation1.setIsVisible(basicInformation.getIsVisible());
                basicInformation1.setName(basicInformation.getName());
                basicInformation1.setCode(basicInformation.getCode());
                basicInformation1.setType(basicInformation.getType());
                basicInformation1.setFields(basicInformation.getFields());
                basicInformation1.setLocationX(pricePlanTemplateLocations.getLocationX());
                basicInformation1.setLocationY(pricePlanTemplateLocations.getLocationY());
                basicInformations.add(basicInformation1);
            }
        }
        return basicInformations;
    }

    /**
     * Retrieves the price plan metadata based on the specified offset, limit, and query parameters
     *
     * @param offset The offset for pagination
     * @param limit  The limit for pagination
     * @return The PricePlanMetaData object containing the retrieved price plan metadata
     */

    @Override
    public PLAListResponse getPLAList(String id, String priceType, String name, String offset, String limit) {
        LOGGER.info("id={} | name={} | priceType={} Method execution started in getPLAList", id, name, priceType);
        ProductOfferingPriceWrapper response = adapterClientInterface.getProductOfferingPrice(new HashMap<>(), pricePlanQueryParams(id, priceType, name, offset, limit));
        PLAListResponse plaListResponse = new PLAListResponse();
        if (Objects.isNull(response)) {
            LOGGER.warn("No product offering price returned by the adapter in getPLAList | id={} | name={} | priceType={}", id, name, priceType);
            return plaListResponse;
        }
        List<ProductOfferingPrice> productOfferingPrice = response.getProductOfferingPrices();
        List<ProductOfferingPriceList> productOfferingPriceLists;
        plaListResponse.setCount(response.getCount());
        if (Objects.nonNull(productOfferingPrice)) {
            productOfferingPriceLists = productOfferingPrice.stream().map(rs -> {
                ProductOfferingPriceList productOfferingPriceList = new ProductOfferingPriceList();
                productOfferingPriceList.setId(rs.getId());
                productOfferingPriceList.setName(rs.getName());
                productOfferingPriceList.setDescription(rs.getDescription());
                productOfferingPriceList.setPlanType(rs.getPriceType());

                return productOfferingPriceList;

            }).collect(Collectors.toList());
            plaListResponse.setProductOfferingPrice(productOfferingPriceLists);
        }

        LOGGER.info("id={} | name={} | priceType={} Method execution completed in getPLAList", id, name, priceType);
        return plaListResponse;
    }

    /**
     * Index locations by node name so that the callers below can resolve a node's location with a single
     * lookup. They previously rescanned the whole location list once per element, which is quadratic on
     * templates that carry many nodes.
     *
     * <p>The first entry for a node name wins, matching the {@code findFirst()} this replaces.</p>
     *
     * @param locations locations to index
     * @return locations keyed by node name
     */
    private Map<String, Locations> indexByNodeName(List<Locations> locations) {
        Map<String, Locations> locationsByNodeName = new HashMap<>();
        for (Locations location : locations) {
            locationsByNodeName.putIfAbsent(location.getNodeName(), location);
        }
        return locationsByNodeName;
    }

    private Map<String, Object> pricePlanQueryParams(String id, String priceType, String name, String offset, String limit) {
        Map<String, Object> getQueryParams = new HashMap<>();
        getQueryParams.put(AppConstants.OFFSET, offset);
        getQueryParams.put(AppConstants.LIMIT, limit);
        getQueryParams.put(AppConstants.PRICE_TYPE, priceType);
        getQueryParams.put(AppConstants.NAME, name);
        getQueryParams.put(AppConstants.ID, id);
        return getQueryParams;
    }
}
