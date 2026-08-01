package com.adl.et.telco.dte.epc.vqm.domain.service;

import com.adl.et.telco.dte.epc.vqm.application.constant.AppConstants;
import com.adl.et.telco.dte.epc.vqm.domain.boundary.AdapterClientInterface;
import com.adl.et.telco.dte.epc.vqm.domain.boundary.GetValueTypesInterface;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.AttributeValues;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.EnumValues;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.ProductSpecCharacteristicValue;
import com.adl.et.telco.dte.epc.vqm.domain.service.utils.GetValueTypesMapping;
import lombok.SneakyThrows;
import org.apache.commons.text.WordUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
public class ValueTypesService implements GetValueTypesInterface {

    public static final Logger LOGGER = LogManager.getLogger(ValueTypesService.class);

    private final AdapterClientInterface adapterClientInterface;

    private final GetValueTypesMapping getValueTypesMapping;

    @Value("${language}")
    private List<String> language;

    public ValueTypesService(AdapterClientInterface adapterClientInterface, GetValueTypesMapping getValueTypesMapping) {
        this.adapterClientInterface = adapterClientInterface;
        this.getValueTypesMapping = getValueTypesMapping;
    }


    @Override
    public List<Map<String, Object>> getValueTypes(String schemaType) {
        LOGGER.info("getValueTypes Request Started Processing");
        Object adapterServiceResponse = adapterClientInterface.getValueTypes(new HashMap<>(), schemaTypeQueryParams(schemaType));

        return getValueTypesMapping.generateFromListToJsonObject(adapterServiceResponse);
    }

    private Map<String, Object> schemaTypeQueryParams(String schemaType){
        Map<String, Object> getQueryParams = new HashMap<>();
        getQueryParams.put(AppConstants.SCHEMA_TYPE,schemaType);
        return getQueryParams;
    }
    @SneakyThrows
    public List<ProductSpecCharacteristicValue> getSchemaValuesFromObjectType(String objectName){
        List<Map<String, Object>> valueType = getValueTypes("ValueType");
        String name = URLDecoder.decode(objectName, "UTF-8");
        List<ProductSpecCharacteristicValue> productSpecCharacteristicValueList = new ArrayList<>();
        ProductSpecCharacteristicValue productSpecCharacteristicValue = new ProductSpecCharacteristicValue();
        List<AttributeValues> attributeValueList = valueType.stream()
                .filter(rs -> name.equalsIgnoreCase(rs.get("name").toString()))
                .map(result -> {
                    HashMap<String, Object> schema = (HashMap<String, Object>) result.get("schema");
                    List<Map<String, Object>> properties = (List<Map<String, Object>>) schema.get("properties");

                    return properties.stream()
                            .map(prop -> {
                                AttributeValues attributeValues = new AttributeValues();
                                attributeValues.setValueType(WordUtils.capitalize(prop.get("type").toString()));
                                attributeValues.setName(prop.get("name").toString());
                                return attributeValues;
                            })
                            .collect(Collectors.toList());
                })
                .flatMap(Collection::stream)
                .collect(Collectors.toList());

        productSpecCharacteristicValue.setAttributeValues(attributeValueList);
        productSpecCharacteristicValue.setIsDefault(false);
        productSpecCharacteristicValue.setEnumValues(convertLanguageToEnumValues(language));

        productSpecCharacteristicValueList.add(productSpecCharacteristicValue);
        return productSpecCharacteristicValueList;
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

}
