package com.adl.et.telco.dte.epc.vqm.domain.service;


import com.adl.et.telco.dte.epc.vqm.domain.boundary.AdapterClientInterface;
import com.adl.et.telco.dte.epc.vqm.domain.boundary.ProductSpecificationService;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.AttributeValues;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.EnumValues;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.ProductSpecCharacteristic;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.ProductSpecCharacteristicDto;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.ProductSpecCharacteristicValue;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.ProductSpecificLocation;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.ProductSpecification;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.ProductSpecificationDto;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.productspec.ProductSpecificationResponse;
import com.adl.et.telco.dte.epc.vqm.domain.util.ProductSpecificationMappingUtils;
import com.adl.et.telco.dte.epc.vqm.external.repository.ProductSpecificLocationRepositoryInterface;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.commons.text.WordUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
public class ProductSpecificationServiceImpl implements ProductSpecificationService {
    @Value("${language}")
    private List<String> language;
    private final AdapterClientInterface adapterClientInterface;
    private final ProductSpecificLocationRepositoryInterface locationRepositoryInterface;
    private final ProductSpecificationMappingUtils productSpecificationByIdMapping;
    private final ObjectMapper objectMapper;
    public static final Logger LOGGER = LogManager.getLogger(ProductSpecificationServiceImpl.class);

    public ProductSpecificationServiceImpl(AdapterClientInterface adapterClientInterface,
                                           ProductSpecificLocationRepositoryInterface locationRepositoryInterface,
                                           ProductSpecificationMappingUtils productSpecificationByIdMapping,
                                           ObjectMapper objectMapper) {


        this.adapterClientInterface = adapterClientInterface;
        this.locationRepositoryInterface = locationRepositoryInterface;
        this.productSpecificationByIdMapping = productSpecificationByIdMapping;
        this.objectMapper = objectMapper;
    }

    /**
     * Retrieves the product specification for the given ID and tenant ID.
     *
     * @param id       the ID of the product specification to retrieve
     * @param tenantId the ID of the tenant
     * @return the ProductSpecification object for the given ID and tenant ID
     */
    @Override
    public ProductSpecification getProductSpecificationById(String id, String tenantId) {
        ProductSpecificationDto productSpecificationDto = adapterClientInterface.getProductSpecification(Map.of("id", id), new HashMap<>(), tenantId);
        return productSpecificationMapping(productSpecificationDto, language);
    }

    /**
     * Transforms a ProductSpecificationDto object into a ProductSpecification object, filtering out ProductSpecCharacteristicDto objects with charTypes.
     *
     * @param productSpecificationDto the ProductSpecificationDto object to transform
     * @param language                language
     * @return a new ProductSpecification object with the transformed data
     */
    ProductSpecification productSpecificationMapping(ProductSpecificationDto productSpecificationDto, List<String> language) {
        ProductSpecification productSpecification = new ProductSpecification();
        if (Objects.isNull(productSpecificationDto)) {
            LOGGER.warn("No product specification returned by the adapter");
            productSpecification.setProductSpecCharacteristic(new ArrayList<>());
            return productSpecification;
        }
        productSpecification.setId(productSpecificationDto.getId());

        List<ProductSpecCharacteristic> transformedCharacteristics = new ArrayList<>();

        List<ProductSpecCharacteristicDto> characteristicDtos = Objects.nonNull(productSpecificationDto.getProductSpecCharacteristic())
                ? productSpecificationDto.getProductSpecCharacteristic()
                : new ArrayList<>();

        characteristicDtos
                .forEach(characteristicDto -> {
                    ProductSpecCharacteristic characteristic = new ProductSpecCharacteristic();
                    characteristic.setConfigurable(characteristicDto.isConfigurable());
                    characteristic.setDescription(characteristicDto.getDescription());
                    characteristic.setExtensible(characteristicDto.isExtensible());
                    characteristic.setIsUnique(characteristicDto.getIsUnique());
                    characteristic.setMaxCardinality(characteristicDto.getMaxCardinality());
                    characteristic.setMinCardinality(characteristicDto.getMinCardinality());
                    characteristic.setName(characteristicDto.getName());
                    characteristic.setRegex(characteristicDto.getRegex());
                    characteristic.setValueType(characteristicDto.getValueType());
                    characteristic.setCharType(characteristicDto.getCharType());

                    List<ProductSpecCharacteristicValue> transformedValues = new ArrayList<>();

                    if (characteristicDto.getProductSpecCharacteristicValue() == null || characteristicDto.getProductSpecCharacteristicValue().isEmpty()) {
                        characteristic.setProductSpecCharacteristicValue(null);
                    } else {
                        productSpecCharacteristicValueMapping(characteristicDto, transformedValues, language, characteristicDto.getCharType());
                        characteristic.setProductSpecCharacteristicValue(transformedValues);
                    }

                    transformedCharacteristics.add(characteristic);
                });

        productSpecification.setProductSpecCharacteristic(transformedCharacteristics);
        return productSpecification;
    }

    /**
     * Transforms a list of ProductSpecCharacteristicValueDto objects into a list of ProductSpecCharacteristicValue
     * objects, with each object containing a list of AttributeValues objects representing the attribute values of the
     * original object.
     *
     * @param characteristicDto the ProductSpecCharacteristicDto object containing the list of ProductSpecCharacteristicValueDto objects to transform
     * @param transformedValues list of transformedValues
     * @param language
     * @return
     */

    List<ProductSpecCharacteristicValue> productSpecCharacteristicValueMapping(ProductSpecCharacteristicDto characteristicDto, List<ProductSpecCharacteristicValue> transformedValues, List<String> language, String charType) {
        List<ProductSpecCharacteristicValue> mappedValues = new ArrayList<>();
        if (Objects.nonNull(characteristicDto) && Objects.nonNull(characteristicDto.getProductSpecCharacteristicValue())) {
            // sequential: the per-element work is a handful of field copies, so splitting it across the common
            // ForkJoinPool costs more than it saves and steals threads from concurrent requests
            mappedValues = characteristicDto.getProductSpecCharacteristicValue().stream()
                    .map(valueDto -> {
                        ProductSpecCharacteristicValue value = new ProductSpecCharacteristicValue();
                        value.setIsDefault(valueDto.getIsDefault());

                        List<AttributeValues> transformedAttributeValues = new ArrayList<>();

                        if (valueDto.getValue() instanceof Map) {
                            Map<String, Object> fields = objectMapper.convertValue(valueDto.getValue(), HashMap.class);

                            fields.forEach((k, v) -> {
                                if (!"Language".equals(k) || !"Display".equals(charType)) {
                                    Class<?> valueType = v.getClass();
                                    AttributeValues attributeValues = new AttributeValues();
                                    attributeValues.setValueType(WordUtils.capitalize(valueType.getSimpleName()));
                                    attributeValues.setName(k);
                                    attributeValues.setValue(v);
                                    transformedAttributeValues.add(attributeValues);
                                }
                            });
                        } else {
                            if (Objects.nonNull(valueDto.getValue())){
                                Class<?> valueType = valueDto.getValue().getClass();
                                AttributeValues attributeValues = new AttributeValues();
                                attributeValues.setValueType(valueType.getSimpleName());
                                attributeValues.setName("");
                                attributeValues.setValue(valueDto.getValue());
                                transformedAttributeValues.add(attributeValues);
                            }
                        }
                        value.setEnumValues(convertLanguageToEnumValues(language));
                        value.setAttributeValues(transformedAttributeValues);
                        return value;
                    })
                    .collect(Collectors.toList());
        }

        transformedValues.addAll(mappedValues);
        return mappedValues;
    }

    private List<EnumValues> convertLanguageToEnumValues(List<String> language) {

        List<EnumValues> enumValues = new ArrayList<>();
        if (Objects.nonNull(language)) {
            language.forEach(lang -> {
                EnumValues values = new EnumValues();
                values.setValue(lang);
                enumValues.add(values);
            });
        }
        return enumValues;
    }

    @Override
    public ProductSpecificationResponse getProductSpecificationTemplateById(String id) {
        com.adl.et.telco.dte.epc.vqm.domain.entities.dto.productspec.ProductSpecification productSpecification = adapterClientInterface.getProductSpecificationTemplateById(Map.of("id", id));
        List<ProductSpecificLocation> locations = locationRepositoryInterface.findAllLocationsNative(id);
        return productSpecificationByIdMapping.productSpecificationByIdMapping(productSpecification, locations);
    }
}
