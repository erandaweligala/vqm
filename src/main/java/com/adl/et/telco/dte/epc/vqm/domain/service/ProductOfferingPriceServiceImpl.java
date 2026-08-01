package com.adl.et.telco.dte.epc.vqm.domain.service;

import com.adl.et.telco.dte.epc.vqm.application.constant.AppConstants;
import com.adl.et.telco.dte.epc.vqm.application.constant.ErrorConstants;
import com.adl.et.telco.dte.epc.vqm.application.exception.type.DomainException;
import com.adl.et.telco.dte.epc.vqm.application.transport.response.AttachOfferingResponse;
import com.adl.et.telco.dte.epc.vqm.domain.boundary.AdapterClientInterface;
import com.adl.et.telco.dte.epc.vqm.domain.boundary.ProductOfferingPriceService;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.*;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.productofferingprice.PricePlanInfoPlanName;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.productofferingprice.PricePlanInfoPlanNameWrapper;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.productofferingprice.PricePlanInfoResponse;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.productofferingprice.PricePlanInfoResponseWrapper;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.stream.Collectors;


@Service
public class ProductOfferingPriceServiceImpl implements ProductOfferingPriceService {

    public static final Logger LOGGER = LogManager.getLogger(ProductOfferingPriceServiceImpl.class);
    private final AdapterClientInterface adapterClientInterface;


    @Value("${fields.getPricePlanByPlanName}")
    private String getPricePlanByPlanNameFields;

    @Value("${fields.getAttachOfferingList}")
    private String getAttachOfferingListFields;

    public ProductOfferingPriceServiceImpl(AdapterClientInterface adapterClientInterface) {
        this.adapterClientInterface = adapterClientInterface;
    }

    /**
     * Retrieves the price plan information for the given ID
     *
     * @param id the ID of the price plan to retrieve
     * @param id the ID of the price plan to retrieve
     * @return the PricePlanInfo object containing the retrieved price plan information
     */
    public PricePlanInfo getPLAById(String id) {
        PriceLogicAlgorithm priceLogicAlgorithm = adapterClientInterface.getPLAById(Map.of("id", id), new HashMap<>());

        PricePlanInfo pricePlanInfo = new PricePlanInfo();
        if (Objects.isNull(priceLogicAlgorithm)) {
            throw new DomainException(ErrorConstants.ERROR_GETTING_PRICING_LOGIC_ALGORITHM, ErrorConstants.ERROR_GETTING_PRICING_LOGIC_ALGORITHM_CODE);
        }
        pricePlanInfo.setId(priceLogicAlgorithm.getId());
        pricePlanInfo.setAlgoType(priceLogicAlgorithm.getAlgoType());
        if (Objects.nonNull(priceLogicAlgorithm.getAlgorithm())) {
            pricePlanInfo.setBasicInfo(priceLogicAlgorithm.getAlgorithm().getBasicInformation());
            pricePlanInfo.setMatrixPrice(priceLogicAlgorithm.getAlgorithm().getMatrixPrice());
        }

        return pricePlanInfo;
    }

    /**
     * Retrieves the product offering price  information for the given ID
     *
     * @param id the ID of the product offering price to retrieve
     * @return the PricePlanInfoById object containing the retrieved price plan information
     */

    /**
     * Retrieves the PricePlanInfoResponseWrapper  information for the given ID
     *
     * @param id the ID of the product offering price
     * @return the PricePlanInfoResponseWrapper object containing both product offering price and the price plan information
     * Rid is the id that retrieved from  getProductOfferingPriceInfo() method
     */

    public PricePlanInformationResponse getProductOfferingPriceByIdResponse(String id) {

        ProductOfferingPriceInfo productOfferingPriceById = adapterClientInterface.getProductOfferingPriceById(Map.of("id", id), new HashMap<>());
        PricePlanInformation pricePlanInformation = new PricePlanInformation();

        if(Objects.nonNull(productOfferingPriceById)) {
            if(Objects.nonNull(productOfferingPriceById.getPricingLogicAlgorithm()) && !productOfferingPriceById.getPricingLogicAlgorithm().isEmpty()){
                PricingLogicAlgorithm pricingLogicAlgorithm = productOfferingPriceById.getPricingLogicAlgorithm().get(0);
                pricePlanInformation.setTypeId(pricingLogicAlgorithm.getId());
                pricePlanInformation.setAlgoType(pricingLogicAlgorithm.getAlgoType());
                pricePlanInformation.setBasicInfo(Objects.nonNull(pricingLogicAlgorithm.getAlgorithm())?pricingLogicAlgorithm.getAlgorithm().getBasicInformation():null);
                pricePlanInformation.setMatrixPrice(Objects.nonNull(pricingLogicAlgorithm.getAlgorithm())?pricingLogicAlgorithm.getAlgorithm().getMatrixPrice():null);
                pricePlanInformation.setAlgoType(pricingLogicAlgorithm.getAlgoType());
                pricePlanInformation.setPlanType(pricingLogicAlgorithm.getPriceType());
                pricePlanInformation.setRateType(pricingLogicAlgorithm.getName());

            }
            pricePlanInformation.setId(id);
            pricePlanInformation.setName(productOfferingPriceById.getName());
            pricePlanInformation.setDescription(productOfferingPriceById.getDescription());
            pricePlanInformation.setVersion(productOfferingPriceById.getVersion());
            pricePlanInformation.setValidFor(productOfferingPriceById.getValidFor());

        }

        PricePlanInformationResponse pricePlanInformationResponse = new PricePlanInformationResponse();

        pricePlanInformationResponse.setPricePlanInformation(pricePlanInformation);

        return pricePlanInformationResponse;
    }


    /**
     * Retrieves the price plan information for the given plan ID, plan Name and plan Type.
     *
     * @param planId   the ID of the price plan to retrieve
     * @param planName the name of the price plan to retrieve
     * @param planType the type of the price plan to retrieve
     * @return the PricePlanInfoResponse object containing the retrieved price plan information
     */


    @Override
    public PricePlanInfoResponseWrapper searchPricePlan(String offset, String limit, String planName, String planId, String planType) {
        LOGGER.info("planName = {} | planId = {} | planType = {} Search Price Plan Request Started Processing", planName, planId, planType);

        PricePlanInfoPlanNameWrapper pricePlanInfoPlanNames = adapterClientInterface.searchPricePlan(new HashMap<>(), searchPricePlanQueryParams(offset, limit, planName, planId, planType, getPricePlanByPlanNameFields));
        if (Objects.isNull(pricePlanInfoPlanNames)) {
            throw new DomainException(ErrorConstants.ERROR_GETTING_PRODUCT_OFFERING_PRICE_PLAN, ErrorConstants.ERROR_GETTING_PRODUCT_OFFERING_PRICE_PLAN_CODE);
        }
        PricePlanInfoResponseWrapper planInfoResponseWrapper = new PricePlanInfoResponseWrapper();
        planInfoResponseWrapper.setPricePlanInfo(extractPricePlanAlgorithmName(pricePlanInfoPlanNames.getPricePlanInfoPlanName()));
        planInfoResponseWrapper.setCount(Integer.parseInt(pricePlanInfoPlanNames.getTotalCount()));
        return planInfoResponseWrapper;
    }

    private List<PricePlanInfoResponse> extractPricePlanAlgorithmName(List<PricePlanInfoPlanName> pricePlanInfoPlanNames) {
        List<PricePlanInfoResponse> planInfoResponseList = new ArrayList<>();

        if (Objects.nonNull(pricePlanInfoPlanNames) && !pricePlanInfoPlanNames.isEmpty()) {
            planInfoResponseList = pricePlanInfoPlanNames.stream()
                    .map(rs -> {
                        PricePlanInfoResponse pricePlanInfoResponse = new PricePlanInfoResponse();
                        pricePlanInfoResponse.setPlanName(rs.getName());
                        pricePlanInfoResponse.setPlanId(rs.getId());
                        pricePlanInfoResponse.setPlanType(rs.getPriceType());
                        pricePlanInfoResponse.setHref(rs.getHref());
                        pricePlanInfoResponse.setDescription(rs.getDescription());
                        pricePlanInfoResponse.setRateType(Objects.nonNull(rs.getPricingLogicAlgorithm()) && !rs.getPricingLogicAlgorithm().isEmpty()
                                ? rs.getPricingLogicAlgorithm().get(0).getName() : null);
                        return pricePlanInfoResponse;
                    })
                    .collect(Collectors.toList());
        }
        return planInfoResponseList;
    }
    private Map<String, Object> searchPricePlanQueryParams(String offset, String limit, String planName, String planId, String planType, String fields) {
        String decodedPlanName;
        Map<String, Object> getQueryParams = new HashMap<>();
        getQueryParams.put(AppConstants.FIELDS, fields);
        getQueryParams.put(AppConstants.OFFSET, offset);
        getQueryParams.put(AppConstants.LIMIT, limit);

        if (Objects.nonNull(planName)) {
            decodedPlanName = URLDecoder.decode(planName, StandardCharsets.UTF_8);
            getQueryParams.put(AppConstants.NAME, decodedPlanName);
        }
        if (Objects.nonNull(planId)) {
            getQueryParams.put(AppConstants.ID, planId);
        }
        if (Objects.nonNull(planType)) {
            getQueryParams.put(AppConstants.PRICE_TYPE, planType);
        }
        return getQueryParams;
    }

    /**
     * Retrieves the price plan metadata based on the specified offset, limit, and query parameters
     *
     * @param offset      The offset for pagination
     * @param limit       The limit for pagination
     * @param id
     * @return The PricePlanMetaData object containing the retrieved price plan metadata
     */
    public List<AttachOfferingResponse> getAttachOfferingListById(String offset, String limit, String id){

        List<AttachOfferingList> attachOfferingListDto =  adapterClientInterface.getAttachOfferingListDto(Map.of("id", id), attachOfferingMetaDataQueryParams(offset,limit,id,getAttachOfferingListFields));
        List<AttachOfferingResponse> attachOfferingResponseList = new ArrayList<>();
        if (Objects.nonNull(attachOfferingListDto)){
            attachOfferingListDto.forEach(rs -> {
                if (Objects.nonNull(rs.getProductOfferingPrice())) {
                    rs.getProductOfferingPrice().stream().filter(r -> id.equals(r.getId()))
                            .map(dto -> {
                                AttachOfferingResponse attachOfferingResponse = new AttachOfferingResponse();
                                attachOfferingResponse.setOfferName(rs.getName());
                                attachOfferingResponse.setOfferId(rs.getId());
                                attachOfferingResponse.setDescription(rs.getDescription());

                                return attachOfferingResponse;
                            }).forEach(attachOfferingResponseList::add);
                }
            });
        }
        return  attachOfferingResponseList;
    }

    /**
     * Get all the main canvas query parameters to a hashmap
     *
     * @param offset offset
     * @param limit limit
     * @param limit id
     * @param fields fields
     * @return query parameter hashmap
     */
    Map<String, Object> attachOfferingMetaDataQueryParams(String offset, String limit, String id, String fields){
        Map<String, Object> getQueryParams = new HashMap<>();
        getQueryParams.put(AppConstants.FIELDS, fields);
        getQueryParams.put(AppConstants.OFFSET,offset);
        getQueryParams.put(AppConstants.LIMIT,limit);
        getQueryParams.put("id",id);
        return getQueryParams;
    }
}