package com.adl.et.telco.dte.epc.vqm.domain.util;

import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.ProductSpecificLocation;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.productspec.*;
import com.adl.et.telco.dte.epc.vqm.external.repository.WorkFlowRepositoryInterface;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import static com.adl.et.telco.dte.epc.vqm.application.constant.AppConstants.*;

@Component
public class ProductSpecificationMappingUtils {

    private final WorkFlowRepositoryInterface workFlowRepositoryInterface;

    public ProductSpecificationMappingUtils(WorkFlowRepositoryInterface workFlowRepositoryInterface) {
        this.workFlowRepositoryInterface = workFlowRepositoryInterface;
    }

    public ProductSpecificationResponse productSpecificationByIdMapping(ProductSpecification productSpecification, List<ProductSpecificLocation> locations) {

        ProductSpecificationResponse productSpecificationResponse = new ProductSpecificationResponse();

        ResourceSpecificationInfo resourceSpecificationInfo = new ResourceSpecificationInfo();
        resourceSpecificationInfo.setLocationX(getLocation(locations, RESOURCE_SPECIFICATION_INFO).getLocationX());
        resourceSpecificationInfo.setLocationY(getLocation(locations, RESOURCE_SPECIFICATION_INFO).getLocationY());
        resourceSpecificationInfo.setResourceSpecification(productSpecification.getResourceSpecification());
        productSpecificationResponse.setResourceSpecificationInfo(resourceSpecificationInfo);

        ServiceSpecificationInfo serviceSpecificationInfo = new ServiceSpecificationInfo();
        serviceSpecificationInfo.setLocationX(getLocation(locations, SERVICE_SPECIFICATION_INFO).getLocationX());
        serviceSpecificationInfo.setLocationY(getLocation(locations, SERVICE_SPECIFICATION_INFO).getLocationY());
        serviceSpecificationInfo.setServiceSpecification(productSpecification.getServiceSpecification());
        productSpecificationResponse.setServiceSpecificationInfo(serviceSpecificationInfo);

        productSpecificationResponse.setBundledProductSpecification(getBundledInfo(productSpecification.getBundledProductSpecification(),locations));

        ProductSpecCharacteristicInfo productSpecCharacteristicInfo = new ProductSpecCharacteristicInfo();
        WorkFlow workFlow = new WorkFlow();
        List<ProductSpecCharacteristicResponse> characteristicValues = getProductSpecCharacteristicValues(productSpecification,workFlow);
        productSpecCharacteristicInfo.setLocationX(getLocation(locations, PRODUCT_CHARACTERISTIC_INFO).getLocationX());
        productSpecCharacteristicInfo.setLocationY(getLocation(locations, PRODUCT_CHARACTERISTIC_INFO).getLocationY());
        productSpecCharacteristicInfo.setProductSpecCharacteristic(characteristicValues);
        productSpecificationResponse.setProductSpecCharacteristicInfo(productSpecCharacteristicInfo);

        BasicInfo basicInfo = getBasicInfo(productSpecification, locations,workFlow);
        productSpecificationResponse.setBasicInfo(basicInfo);

        RelatedPartiesInfo relatedPartiesInfo = new RelatedPartiesInfo();
        relatedPartiesInfo.setLocationX(getLocation(locations, RELATED_PARTIES_INFO).getLocationX());
        relatedPartiesInfo.setLocationY(getLocation(locations, RELATED_PARTIES_INFO).getLocationY());
        relatedPartiesInfo.setRelatedParties(productSpecification.getRelatedParty());
        productSpecificationResponse.setRelatedPartiesInfo(relatedPartiesInfo);
        return productSpecificationResponse;
    }

    private static BasicInfo getBasicInfo(ProductSpecification productSpecification, List<ProductSpecificLocation> locations,WorkFlow workFlow) {
        BasicInfo basicInfo = new BasicInfo();
        basicInfo.setLocationX(getLocation(locations, BASIC_INFO).getLocationX());
        basicInfo.setLocationY(getLocation(locations, BASIC_INFO).getLocationY());
        basicInfo.setProductNumber(productSpecification.getProductNumber());
        basicInfo.setBrand(productSpecification.getBrand());
        basicInfo.setName(productSpecification.getName());
        basicInfo.setIsBundle(productSpecification.getIsBundle());
        basicInfo.setVersion(productSpecification.getVersion());
        basicInfo.setLifecycleStatus(productSpecification.getLifecycleStatus());
        basicInfo.setLastUpdate(productSpecification.getLastUpdate());
        basicInfo.setId(productSpecification.getId());
        basicInfo.setHref(productSpecification.getHref());
        basicInfo.setValidFor(productSpecification.getValidFor());
        basicInfo.setDescription(productSpecification.getDescription());
        basicInfo.setWorkFlow(workFlow);
        return basicInfo;
    }

    private  List<ProductSpecCharacteristicResponse> getProductSpecCharacteristicValues(ProductSpecification productSpecification,WorkFlow workFlow) {
        List<ProductSpecCharacteristic> productSpecCharacteristics = productSpecification.getProductSpecCharacteristic();
        List<ProductSpecCharacteristicResponse> characteristicValues = new ArrayList<>();
        if (Objects.nonNull(productSpecCharacteristics)) {
            productSpecCharacteristics.forEach(value -> {
                if(!"workflow".equals(value.getName())) {
                    ProductSpecCharacteristicResponse productSpecCharacteristicResponse = new ProductSpecCharacteristicResponse();
                    productSpecCharacteristicResponse.setBaseType(value.getBaseType());
                    productSpecCharacteristicResponse.setDescription(value.getDescription());
                    productSpecCharacteristicResponse.setConfigurable(value.isConfigurable());
                    productSpecCharacteristicResponse.setExtensible(value.isExtensible());
                    productSpecCharacteristicResponse.setName(value.getName());
                    productSpecCharacteristicResponse.setCharType(value.getCharType());
                    productSpecCharacteristicResponse.setRegex(value.getRegex());
                    productSpecCharacteristicResponse.setType(value.getType());
                    productSpecCharacteristicResponse.setMaxCardinality(value.getMaxCardinality());
                    productSpecCharacteristicResponse.setMinCardinality(value.getMinCardinality());
                    productSpecCharacteristicResponse.setRegex(value.getRegex());
                    productSpecCharacteristicResponse.setSchemaLocation(value.getSchemaLocation());
                    productSpecCharacteristicResponse.setValidFor(value.getValidFor());
                    productSpecCharacteristicResponse.setUnique(value.isUnique());
                    productSpecCharacteristicResponse.setValueType(value.getValueType());
                    productSpecCharacteristicResponse.setProductSpecCharacteristicValue(Objects.nonNull(value.getProductSpecCharacteristicValue()) ? value.getProductSpecCharacteristicValue() : null);
                    characteristicValues.add(productSpecCharacteristicResponse);
                }else{
                    if(Objects.nonNull(value.getProductSpecCharacteristicValue())) {
                        com.adl.et.telco.dte.epc.vqm.domain.entities.dto.WorkFlow byWorkflowType = workFlowRepositoryInterface.findByWorkflowType(value.getProductSpecCharacteristicValue().get(0).getValue().toString());
                        workFlow.setId(byWorkflowType.getId());
                        workFlow.setName(value.getProductSpecCharacteristicValue().get(0).getValue().toString());
                    }// need to change and values  get  in characteristics
                }
            });
        }
        return characteristicValues;
    }


    private static List<BundledProductSpecification> getBundledInfo(List<BundledProductSpecification> specifications, List<ProductSpecificLocation> locations) {
        if (Objects.nonNull(specifications)) {
            specifications.forEach(bundle -> {
                bundle.setLocationX(getLocation(locations, BUNDLED_PRODUCT_SPECIFICATION).getLocationX());
                bundle.setLocationY(getLocation(locations, BUNDLED_PRODUCT_SPECIFICATION).getLocationY());
            });
        }
        return specifications;
    }

    private static ProductSpecificLocation getLocation(List<ProductSpecificLocation> locations, String canvasName) {

        return locations.stream()
                .filter(location -> Objects.nonNull(location.getCanvasName()) && location.getCanvasName().equals(canvasName))
                .findFirst()
                .orElseGet(ProductSpecificLocation::new);
    }
}
