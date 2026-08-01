package com.adl.et.telco.dte.epc.vqm.domain.util;

import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.Category;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.Location;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.getproducttemplates.ProductSpecAttributeTemp;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.po.*;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.po.Attachment;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.po.BundledProductOffering;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.po.Channel;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.po.Duration;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.po.MarketSegment;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.po.Place;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.po.ProductOfferingPrice;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.po.ProductOfferingTerm;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.po.ProductSpecCharacteristicValue;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.po.ProductSpecification;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.po.ResourceCandidate;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.po.ServiceCandidate;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.productoffering.*;
import org.springframework.stereotype.Component;

import java.util.*;

import static com.adl.et.telco.dte.epc.vqm.application.constant.AppConstants.*;


@Component
public class OfferingMappingUtils {

    public ProductOfferingInfoByIdResponse createProductOfferingById(ProductOfferingInfo productOfferingInfo, List<Location> locations, String serviceSpecId, String resourceSpecId, List<ProductSpecAttributeTemp> productSpecCharacteristicTemp) {
        ProductOfferingInfoByIdResponse response = new ProductOfferingInfoByIdResponse();
        List<ProdSpecCharValueUse> prodSpecCharValueUses = productOfferingInfo.getProdSpecCharValueUse();

        Map<String, Object> prod = getProd(prodSpecCharValueUses, productSpecCharacteristicTemp);

        BasicInfo basicInfo = getBasicInfo(productOfferingInfo, locations, serviceSpecId, resourceSpecId);
        response.setBasicInfo(basicInfo);
        AvailabilityInfo availabilityInfo = getAvailabilityInfo(productOfferingInfo, locations);
        response.setAvailabilityInfo(availabilityInfo);
        DisplayInfo displayInfo = new DisplayInfo();
        List<Display> displayInfos = (List<Display>) prod.get(DISPLAY_INFO);
        displayInfo.setDisplay(displayInfos);
        displayInfo.setLocationX(getLocation(locations, DISPLAY_INFO).getLocationX());
        displayInfo.setLocationY(getLocation(locations, DISPLAY_INFO).getLocationY());
        response.setDisplayInfo(displayInfo);
        Eligibility eligibility = new Eligibility();
        List<EligibilityInfo> eligibilityInfos = (List<EligibilityInfo>) prod.get(ELIGIBILITY);
        eligibility.setEligibilityInfo(eligibilityInfos);
        eligibility.setLocationX(getLocation(locations, ELIGIBILITY).getLocationX());
        eligibility.setLocationY(getLocation(locations, ELIGIBILITY).getLocationY());
        response.setEligibility(eligibility);
        CharacteristicsInfo characteristicsInfo = new CharacteristicsInfo();
        List<Characteristics> characteristics = (List<Characteristics>) prod.get(CHARACTERISTICS);
        characteristicsInfo.setLocationX(getLocation(locations, CHARACTERISTICS_INFO).getLocationX());
        characteristicsInfo.setLocationY(getLocation(locations, CHARACTERISTICS_INFO).getLocationY());
        characteristicsInfo.setCharacteristics(characteristics);
        response.setCharacteristicsInfo(characteristicsInfo);
        ProductOfferingPriceInfo productOfferingPriceInfo = getProductOfferingPriceInfo(productOfferingInfo, locations);
        response.setProductOfferingPriceInfo(productOfferingPriceInfo);
        AttachmentInfo attachmentInfo = getAttachmentInfo(productOfferingInfo, locations);
        response.setAttachmentInfo(attachmentInfo);
        ProductOfferingTermInfo productOfferingTermInfo = getProductOfferingTermInfo(productOfferingInfo, locations);
        response.setProductOfferingTermInfo(productOfferingTermInfo);
        BundledProductOfferingInfo bundledProductOfferingInfo = getBundledProductOfferingInfo(productOfferingInfo);
        response.setBundledProductOfferingInfo(bundledProductOfferingInfo);
        mapProductRelationShipInfo(productOfferingInfo,response,locations);

        return response;
    }

    private BundledProductOfferingInfo getBundledProductOfferingInfo(ProductOfferingInfo productOfferingInfo) {
        BundledProductOfferingInfo bundledProductOfferingInfo = new BundledProductOfferingInfo();
        List<BundledProductOffering> bundledProductOfferings = new ArrayList<>();
        List<com.adl.et.telco.dte.epc.vqm.domain.entities.dto.productoffering.BundledProductOffering> bundledProductOfferingList = productOfferingInfo.getBundledProductOffering();
        if (Objects.nonNull(bundledProductOfferingList)) {
            bundledProductOfferingList.forEach(y -> {
                BundledProductOffering bundledProductOffering = new BundledProductOffering();
                bundledProductOffering.setId(y.getId());
                bundledProductOffering.setName(y.getName());
                bundledProductOffering.setHref(y.getHref());
                bundledProductOffering.setType(y.getType());
                bundledProductOffering.setBaseType(y.getBaseType());

                bundledProductOfferings.add(bundledProductOffering);
            });
        }
        bundledProductOfferingInfo.setBundledProductOffering(bundledProductOfferings);
        return bundledProductOfferingInfo;
    }

    private ProductOfferingTermInfo getProductOfferingTermInfo(ProductOfferingInfo productOfferingInfo, List<Location> locations) {
        ProductOfferingTermInfo productOfferingTermInfo = new ProductOfferingTermInfo();
        productOfferingTermInfo.setLocationX(getLocation(locations, PRODUCT_OFFERING_TERM_INFO).getLocationX());
        productOfferingTermInfo.setLocationY(getLocation(locations, PRODUCT_OFFERING_TERM_INFO).getLocationY());

        List<ProductOfferingTerm> productOfferingTerms = new ArrayList<>();
        List<com.adl.et.telco.dte.epc.vqm.domain.entities.dto.productoffering.ProductOfferingTerm> productOfferingTermList = productOfferingInfo.getProductOfferingTerm();
        if (Objects.nonNull(productOfferingTermList)) {
            productOfferingTermList.forEach(term -> {
                ProductOfferingTerm productOfferingTerm = new ProductOfferingTerm();
                productOfferingTerm.setType(term.getType());
                productOfferingTerm.setName(term.getName());
                productOfferingTerm.setValidFor(term.getValidFor());
                productOfferingTerm.setDescription(term.getDescription());
                Duration duration = new Duration();
                duration.setAmount(term.getDuration().getAmount());
                duration.setUnits(term.getDuration().getUnits());
                productOfferingTerm.setDuration(duration);
                productOfferingTerms.add(productOfferingTerm);
            });
        }
        productOfferingTermInfo.setProductOfferingTerm(productOfferingTerms);
        return productOfferingTermInfo;
    }

    private AttachmentInfo getAttachmentInfo(ProductOfferingInfo productOfferingInfo, List<Location> locations) {
        AttachmentInfo attachmentInfo = new AttachmentInfo();
        attachmentInfo.setLocationX(getLocation(locations, ATTACHMENT_INFO).getLocationX());
        attachmentInfo.setLocationY(getLocation(locations, ATTACHMENT_INFO).getLocationY());
        List<Attachment> attachments = new ArrayList<>();
        List<com.adl.et.telco.dte.epc.vqm.domain.entities.dto.productoffering.Attachment> attachmentList = productOfferingInfo.getAttachment();
        if (Objects.nonNull(attachmentList)) {
            attachmentList.forEach(attach -> {
                Attachment attachment = new Attachment();
                attachment.setId(attach.getId());
                attachment.setDescription(attach.getDescription());
                attachment.setName(attach.getName());
                attachment.setUrl(attach.getUrl());
                attachment.setContent(attach.getContent());
                attachment.setMimeType(attach.getMimeType());
                attachment.setSize(attach.getSize());
                attachment.setAttachmentType(attach.getAttachmentType());
                attachments.add(attachment);
            });
        }
        attachmentInfo.setAttachment(attachments);
        return attachmentInfo;
    }

    private ProductOfferingPriceInfo getProductOfferingPriceInfo(ProductOfferingInfo productOfferingInfo, List<Location> locations) {
        ProductOfferingPriceInfo productOfferingPriceInfo = new ProductOfferingPriceInfo();
        productOfferingPriceInfo.setLocationX(getLocation(locations, PRODUCT_OFFERING_INFO).getLocationX());
        productOfferingPriceInfo.setLocationY(getLocation(locations, PRODUCT_OFFERING_INFO).getLocationY());

        List<ProductOfferingPrice> productOfferingPrices = new ArrayList<>();
        List<com.adl.et.telco.dte.epc.vqm.domain.entities.dto.productoffering.ProductOfferingPrice> productOfferingPriceList = productOfferingInfo.getProductOfferingPrice();
        if (Objects.nonNull(productOfferingPriceList)) {
            productOfferingPriceList.forEach(price -> {
                ProductOfferingPrice productOfferingPrice = new ProductOfferingPrice();
                productOfferingPrice.setId(price.getId());
                productOfferingPrice.setName(price.getName());
                productOfferingPrice.setHref(price.getHref());
                productOfferingPrice.setType(price.getType());
                productOfferingPrice.setBaseType(price.getBaseType());
                productOfferingPrices.add(productOfferingPrice);
            });
        }
        productOfferingPriceInfo.setProductOfferingPrice(productOfferingPrices);
        return productOfferingPriceInfo;
    }

    private Map<String, Object> getProd(List<ProdSpecCharValueUse> prodSpecCharValueUses, List<ProductSpecAttributeTemp> productSpecCharacteristicTemp) {
        Map<String, Object> prodSpecCharValueMap = new HashMap<>();
        List<EligibilityInfo> eligibilityInfos = new ArrayList<>();
        List<Display> displayInfos = new ArrayList<>();
        List<Characteristics> characteristicList = new ArrayList<>();
        if (Objects.nonNull(prodSpecCharValueUses)) {
            prodSpecCharValueUses.forEach(prodSpecCharValueUse -> {
                if (ELIGIBILITY_CHAR_TYPE.equals(prodSpecCharValueUse.getCharType()) && Objects.nonNull(productSpecCharacteristicTemp)) {
                    eligibilityCharTypePath(productSpecCharacteristicTemp, eligibilityInfos, prodSpecCharValueUse);

                } else if (DISPLAY_CHAR_TYPE.equals(prodSpecCharValueUse.getCharType()) && Objects.nonNull(productSpecCharacteristicTemp)) {
                    displayCharTypePath(productSpecCharacteristicTemp, displayInfos, prodSpecCharValueUse);

                } else {
                    if (Objects.nonNull(productSpecCharacteristicTemp)) {
                        productSpecCharacteristicTemp.stream().filter(rs -> !(ELIGIBILITY_CHAR_TYPE.equals(rs.getCharType()) || DISPLAY_CHAR_TYPE.equals(rs.getCharType())) && Objects.equals(prodSpecCharValueUse.getName(), rs.getName()))
                                .forEach(result -> characteristicList.add(getCharacteristics(prodSpecCharValueUse, result)));
                    }
                }
            });
        }
        prodSpecCharValueMap.put(ELIGIBILITY, eligibilityInfos);
        prodSpecCharValueMap.put(DISPLAY_INFO, displayInfos);
        prodSpecCharValueMap.put(CHARACTERISTICS, characteristicList);
        return prodSpecCharValueMap;
    }

    private void displayCharTypePath(List<ProductSpecAttributeTemp> productSpecCharacteristicTemp, List<Display> displayInfos, ProdSpecCharValueUse prodSpecCharValueUse) {
        productSpecCharacteristicTemp.stream().filter(rs -> DISPLAY_CHAR_TYPE.equals(rs.getCharType()) && Objects.equals(prodSpecCharValueUse.getName(), rs.getName()))
                .forEach(result -> displayInfos.add(getInfoDisplay(prodSpecCharValueUse, result)));
    }

    private void eligibilityCharTypePath(List<ProductSpecAttributeTemp> productSpecCharacteristicTemp, List<EligibilityInfo> eligibilityInfos, ProdSpecCharValueUse prodSpecCharValueUse) {
        productSpecCharacteristicTemp.stream().filter(rs -> ELIGIBILITY_CHAR_TYPE.equals(rs.getCharType()) && Objects.equals(prodSpecCharValueUse.getName(), rs.getName()))
                .forEach(result -> eligibilityInfos.add(getInfoEligibility(prodSpecCharValueUse, result)));
    }

    private Characteristics getCharacteristics(ProdSpecCharValueUse prodSpecCharValueUse, ProductSpecAttributeTemp productSpecCharacteristic) {
        Characteristics characteristics = new Characteristics();
        characteristics.setConfigurable(productSpecCharacteristic.isConfigurable());
        characteristics.setIsUnique(productSpecCharacteristic.isUnique());
        characteristics.setExtensible(productSpecCharacteristic.isExtensible());
        characteristics.setName(prodSpecCharValueUse.getName());
        characteristics.setValueType(prodSpecCharValueUse.getValueType());
        characteristics.setCharType(prodSpecCharValueUse.getCharType());
        characteristics.setMaxCardinality(prodSpecCharValueUse.getMaxCardinality());
        characteristics.setMinCardinality(prodSpecCharValueUse.getMinCardinality());
        characteristics.setDescription(prodSpecCharValueUse.getDescription());
        characteristics.setValidFor(prodSpecCharValueUse.getValidFor());
        characteristics.setProductSpecification(prodSpecCharValueUse.getProductSpecification());
        characteristics.setProductSpecCharacteristicValue(productSpecCharacteristicValue(prodSpecCharValueUse.getProductSpecCharacteristicValue(), productSpecCharacteristic));
        return characteristics;
    }

    private Display getInfoDisplay(ProdSpecCharValueUse prodSpecCharValueUse, ProductSpecAttributeTemp productSpecCharacteristic) {
        Display displayInfo = new Display();
        displayInfo.setConfigurable(productSpecCharacteristic.isConfigurable());
        displayInfo.setIsUnique(productSpecCharacteristic.isUnique());
        displayInfo.setExtensible(productSpecCharacteristic.isExtensible());
        displayInfo.setName(prodSpecCharValueUse.getName());
        displayInfo.setValueType(prodSpecCharValueUse.getValueType());
        displayInfo.setCharType(prodSpecCharValueUse.getCharType());
        displayInfo.setMaxCardinality(prodSpecCharValueUse.getMaxCardinality());
        displayInfo.setMinCardinality(prodSpecCharValueUse.getMinCardinality());
        displayInfo.setDescription(prodSpecCharValueUse.getDescription());
        displayInfo.setValidFor(prodSpecCharValueUse.getValidFor());
        displayInfo.setProductSpecification(prodSpecCharValueUse.getProductSpecification());
        displayInfo.setProductSpecCharacteristicValue(productSpecCharacteristicValue(prodSpecCharValueUse.getProductSpecCharacteristicValue(), productSpecCharacteristic));
        return displayInfo;
    }

    private EligibilityInfo getInfoEligibility(ProdSpecCharValueUse prodSpecCharValueUse, ProductSpecAttributeTemp productSpecCharacteristic) {
        EligibilityInfo eligibilityInfo = new EligibilityInfo();
        eligibilityInfo.setConfigurable(productSpecCharacteristic.isConfigurable());
        eligibilityInfo.setIsUnique(productSpecCharacteristic.isUnique());
        eligibilityInfo.setExtensible(productSpecCharacteristic.isExtensible());
        eligibilityInfo.setName(prodSpecCharValueUse.getName());
        eligibilityInfo.setValueType(prodSpecCharValueUse.getValueType());
        eligibilityInfo.setCharType(prodSpecCharValueUse.getCharType());
        eligibilityInfo.setMaxCardinality(prodSpecCharValueUse.getMaxCardinality());
        eligibilityInfo.setMinCardinality(prodSpecCharValueUse.getMinCardinality());
        eligibilityInfo.setDescription(prodSpecCharValueUse.getDescription());
        eligibilityInfo.setValidFor(prodSpecCharValueUse.getValidFor());
        eligibilityInfo.setProductSpecification(prodSpecCharValueUse.getProductSpecification());
        eligibilityInfo.setProductSpecCharacteristicValue(productSpecCharacteristicValue(prodSpecCharValueUse.getProductSpecCharacteristicValue(), productSpecCharacteristic));
        return eligibilityInfo;
    }

    private AvailabilityInfo getAvailabilityInfo(ProductOfferingInfo
                                                         productOfferingInfo, List<Location> locations) {
        AvailabilityInfo availabilityInfo = new AvailabilityInfo();
        availabilityInfo.setLocationX(getLocation(locations, AVAILABILITY_INFO).getLocationX());
        availabilityInfo.setLocationY(getLocation(locations, AVAILABILITY_INFO).getLocationY());
        getChannels(productOfferingInfo, availabilityInfo);
        getPlaces(productOfferingInfo, availabilityInfo);
        getMarketSegments(productOfferingInfo, availabilityInfo);
        return availabilityInfo;
    }

    private void getMarketSegments(ProductOfferingInfo productOfferingInfo, AvailabilityInfo availabilityInfo) {
        List<MarketSegment> marketSegments = new ArrayList<>();
        List<com.adl.et.telco.dte.epc.vqm.domain.entities.dto.productoffering.MarketSegment> marketSegmentList = productOfferingInfo.getMarketSegment();
        if (Objects.nonNull(marketSegmentList)) {
            marketSegmentList.forEach(market -> {
                MarketSegment marketSegment = new MarketSegment();
                marketSegment.setId(market.getId());
                marketSegment.setName(market.getName());
                marketSegment.setHref(market.getHref());
                marketSegments.add(marketSegment);
            });
        }
        availabilityInfo.setMarketSegment(marketSegments);
    }

    private void getPlaces(ProductOfferingInfo productOfferingInfo, AvailabilityInfo availabilityInfo) {
        List<Place> places = new ArrayList<>();
        List<com.adl.et.telco.dte.epc.vqm.domain.entities.dto.productoffering.Place> placeList = productOfferingInfo.getPlace();
        if (Objects.nonNull(placeList)) {
            placeList.forEach(placeTmf -> {
                Place place = new Place();
                place.setId(placeTmf.getId());
                place.setName(placeTmf.getName());
                place.setHref(placeTmf.getHref());
                places.add(place);
            });
        }
        availabilityInfo.setPlace(places);
    }

    private void getChannels(ProductOfferingInfo productOfferingInfo, AvailabilityInfo availabilityInfo) {
        List<Channel> channels = new ArrayList<>();
        List<com.adl.et.telco.dte.epc.vqm.domain.entities.dto.productoffering.Channel> channelList = productOfferingInfo.getChannel();
        if (Objects.nonNull(channelList)) {
            channelList.forEach(channelTmf -> {
                Channel channel = new Channel();
                channel.setId(channelTmf.getId());
                channel.setName(channelTmf.getName());
                channel.setHref(channelTmf.getHref());
                channels.add(channel);
            });
        }
        availabilityInfo.setChannel(channels);
    }

    private void mapProductRelationShipInfo(ProductOfferingInfo productOfferingInfo,ProductOfferingInfoByIdResponse response,List<Location> locations){

        if(Objects.nonNull(productOfferingInfo.getProductOfferingRelationship())){
            ProductRelationShipInfo productRelationShipInfo = new ProductRelationShipInfo();
            List<ProductRelationShip> productRelationShips = new ArrayList<>();
            List<ProductOfferingRelationship> productOfferingRelationship = productOfferingInfo.getProductOfferingRelationship();

            productOfferingRelationship.forEach(rs ->{

                ProductRelationShip productRelationShip = new ProductRelationShip();
                productRelationShip.setId(rs.getId());
                productRelationShip.setName(rs.getName());
                productRelationShip.setRelationShipType(rs.getRelationShipType());
                productRelationShips.add(productRelationShip);
            });
            productRelationShipInfo.setRelationShipList(productRelationShips);
            productRelationShipInfo.setLocationX(getLocation(locations, PRODUCT_RELATION_INFO_INFO).getLocationX());
            productRelationShipInfo.setLocationY(getLocation(locations, PRODUCT_RELATION_INFO_INFO).getLocationY());
            response.setProductRelationShipInfo(productRelationShipInfo);
        }


    }


    private BasicInfo getBasicInfo(ProductOfferingInfo productOfferingInfo, List<Location> locations, String serviceSpecId, String resourceSpecId) {
        BasicInfo basicInfo = new BasicInfo();
        basicInfo.setId(productOfferingInfo.getId());
        basicInfo.setName(productOfferingInfo.getName());
        basicInfo.setVersion(productOfferingInfo.getVersion());
        basicInfo.setProductNumber(productOfferingInfo.getProductNumber());
        basicInfo.setDescription(productOfferingInfo.getDescription());
        basicInfo.setIsBundle(productOfferingInfo.getIsBundle());
        basicInfo.setIsSellable(productOfferingInfo.isSellable());
        basicInfo.setLifecycleStatus(productOfferingInfo.getLifecycleStatus());
        basicInfo.setValidFor(productOfferingInfo.getValidFor());

        ServiceCandidate serviceCandidate = new ServiceCandidate();
        if (Objects.nonNull(productOfferingInfo.getServiceCandidate())) {
            serviceCandidate.setId(productOfferingInfo.getServiceCandidate().getId());
            serviceCandidate.setName(productOfferingInfo.getServiceCandidate().getName());
            serviceCandidate.setHref(productOfferingInfo.getProductSpecification().getHref());
            serviceCandidate.setBaseType(productOfferingInfo.getBaseType());
            serviceCandidate.setType(productOfferingInfo.getType());
        }

        basicInfo.setServiceCandidate(serviceCandidate);
        ProductSpecification productSpecification = new ProductSpecification();

        productSpecification.setServiceSpecificationId(serviceSpecId);
        productSpecification.setResourceSpecificationId(resourceSpecId);

        if (Objects.nonNull(productOfferingInfo.getProductSpecification())) {
            productSpecification.setId(productOfferingInfo.getProductSpecification().getId());
            productSpecification.setName(productOfferingInfo.getProductSpecification().getName());

            productSpecification.setHref(productOfferingInfo.getProductSpecification().getHref());
            productSpecification.setBaseType(productOfferingInfo.getBaseType());
            productSpecification.setType(productOfferingInfo.getType());

        }
        basicInfo.setProductSpecification(productSpecification);
        getCategoryList(productOfferingInfo, basicInfo);

        ResourceCandidate resourceCandidate = new ResourceCandidate();
        if (Objects.nonNull(productOfferingInfo.getResourceCandidate())) {
            resourceCandidate.setId(productOfferingInfo.getResourceCandidate().getId());
            resourceCandidate.setName(productOfferingInfo.getResourceCandidate().getName());
            resourceCandidate.setHref(productOfferingInfo.getProductSpecification().getHref());
            resourceCandidate.setBaseType(productOfferingInfo.getBaseType());
            resourceCandidate.setType(productOfferingInfo.getType());
        }

        basicInfo.setResourceCandidate(resourceCandidate);

        basicInfo.setLocationX(getLocation(locations, BASIC_INFO).getLocationX());
        basicInfo.setLocationY(getLocation(locations, BASIC_INFO).getLocationY());
        return basicInfo;
    }

    private void getCategoryList(ProductOfferingInfo productOfferingInfo, BasicInfo basicInfo) {
        List<Category> categories = new ArrayList<>();
        List<Category> categoryList = productOfferingInfo.getCategory();
        if (Objects.nonNull(categoryList)) {
            categoryList.forEach(categoryItem -> {
                Category category = new Category();
                category.setId(categoryItem.getId());
                category.setName(categoryItem.getName());
                category.setHref(categoryItem.getHref());
                category.setType(category.getType());
                category.setBaseType(category.getBaseType());
                categories.add(category);
            });
        }
        basicInfo.setCategory(categories);
    }

    private Location getLocation(List<Location> locations, String canvasName) {
        return locations.stream()
                .filter(location -> Objects.nonNull(location.getCanvasName()) && location.getCanvasName().equals(canvasName))
                .findFirst()
                .orElseGet(Location::new);
    }

    private List<SpecCharacteristicValue> productSpecCharacteristicValue(List<ProductSpecCharacteristicValue> productSpecCharacteristicValue, ProductSpecAttributeTemp productSpecCharacteristic) {
        List<SpecCharacteristicValue> specCharacteristicValueList = new ArrayList<>();
        HashSet<Object> objectHashSet = new HashSet<>();
        if (Objects.nonNull(productSpecCharacteristicValue)) {
            productSpecCharacteristicValue.forEach(rs -> {
                SpecCharacteristicValue specCharacteristicValue = new SpecCharacteristicValue();
                List<Values> value = attributeList(rs.getValue());
                specCharacteristicValue.setValue(value);
                specCharacteristicValue.setIsSelected(Boolean.TRUE);
                specCharacteristicValue.setValueTo(rs.getValueTo());
                specCharacteristicValue.setValueType(rs.getValueType());
                specCharacteristicValue.setValueFrom(rs.getValueFrom());
                specCharacteristicValue.setIsDefault(rs.isDefault());
                specCharacteristicValue.setRegex(rs.getRegex());
                specCharacteristicValue.setUnitOfMeasure(rs.getUnitOfMeasure());
                specCharacteristicValue.setRangeInterval(rs.getRangeInterval());
                specCharacteristicValue.setValidFor(rs.getValidFor());
                objectHashSet.add(rs.getValue());
                specCharacteristicValueList.add(specCharacteristicValue);
            });
            setSpecCharacteristicValue(specCharacteristicValueList, productSpecCharacteristic, objectHashSet);
        }

        return specCharacteristicValueList;
    }

    private void setSpecCharacteristicValue(List<SpecCharacteristicValue> specCharacteristicValueList,
                                            ProductSpecAttributeTemp productSpecCharacteristic, HashSet<Object> objectHashSet) {
        if (Objects.nonNull(productSpecCharacteristic.getProductSpecCharacteristicValue())) {

            productSpecCharacteristic.getProductSpecCharacteristicValue().forEach(rs -> {

                SpecCharacteristicValue specCharacteristicValue = new SpecCharacteristicValue();

                if (objectHashSet.add(rs.getValue())) {
                    specCharacteristicValue.setValue(attributeList(rs.getValue()));
                    specCharacteristicValue.setIsSelected(Boolean.FALSE);
                    specCharacteristicValue.setValueTo(rs.getValueTo());
                    specCharacteristicValue.setValueType(rs.getValueType());
                    specCharacteristicValue.setValueFrom(rs.getValueFrom());
                    specCharacteristicValue.setIsDefault(rs.isDefault());
                    specCharacteristicValue.setRegex(rs.getRegex());
                    specCharacteristicValue.setUnitOfMeasure(rs.getUnitOfMeasure());
                    specCharacteristicValue.setRangeInterval(rs.getRangeInterval());
                    specCharacteristicValue.setValidFor(rs.getValidFor());
                    specCharacteristicValueList.add(specCharacteristicValue);
                }
            });
        }
    }

    private static List<Values> attributeList(Object values) {
        List<Values> attributes = new ArrayList<>();
        if (values instanceof Map) {
            Map<String, String> hashmap = (Map<String, String>) values;
            for (Map.Entry<String, String> val : hashmap.entrySet()) {
                Values attribute = new Values();

                attribute.setName(val.getKey());
                attribute.setValue(val.getValue());
                attributes.add(attribute);

            }
        } else {
            Values attribute = new Values();
            attribute.setName("");
            attribute.setValue(values);
            attributes.add(attribute);
        }
        return attributes;
    }
}