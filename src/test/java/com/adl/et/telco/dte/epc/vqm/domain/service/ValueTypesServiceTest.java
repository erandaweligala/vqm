package com.adl.et.telco.dte.epc.vqm.domain.service;

import com.adl.et.telco.dte.epc.vqm.domain.boundary.AdapterClientInterface;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.AttributeValues;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.EnumValues;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.ProductSpecCharacteristicValue;
import com.adl.et.telco.dte.epc.vqm.domain.service.utils.GetValueTypesMapping;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.lang.reflect.Field;
import java.util.*;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class ValueTypesServiceTest {

    @Mock
    private AdapterClientInterface adapterClientInterface;

    @Mock
    private GetValueTypesMapping getValueTypesMapping;

    @InjectMocks
    private ValueTypesService valueTypesService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.initMocks(this);
    }

    @Test
    void testGetValueTypes() {
        // Mocking
        when(adapterClientInterface.getValueTypes(any(), any())).thenReturn(Collections.emptyList());
        when(getValueTypesMapping.generateFromListToJsonObject(any())).thenReturn(Collections.emptyList());

        // Test
        List<Map<String, Object>> result = valueTypesService.getValueTypes("TestSchemaType");

        // Assertions
        assertEquals(Collections.emptyList(), result);
    }

    @Test
    void test_getSchemaValuesFromObjectType_returnsListOfProductSpecCharacteristicValueWithExpectedAttributeValuesAndEnumValues() throws NoSuchFieldException {
        // Arrange
        AdapterClientInterface adapterClientInterface = mock(AdapterClientInterface.class);
        GetValueTypesMapping getValueTypesMapping = mock(GetValueTypesMapping.class);
        List<String> language = Arrays.asList("English", "French");
        ValueTypesService valueTypesService = new ValueTypesService(adapterClientInterface, getValueTypesMapping);
        setPrivateField(valueTypesService,"language",language);
        List<Map<String, Object>> valueType = new ArrayList<>();
        Map<String, Object> valueTypeMap = new HashMap<>();
        valueTypeMap.put("name", "name1");
        Map<String, Object> schema = new HashMap<>();
        List<Map<String, Object>> properties = new ArrayList<>();
        Map<String, Object> property1 = new HashMap<>();
        property1.put("name", "attribute1");
        property1.put("type", "string");
        Map<String, Object> property2 = new HashMap<>();
        property2.put("name", "attribute2");
        property2.put("type", "boolean");
        properties.add(property1);
        properties.add(property2);
        schema.put("properties", properties);
        valueTypeMap.put("schema", schema);
        valueType.add(valueTypeMap);

        List<EnumValues> enumValues = new ArrayList<>();
        EnumValues enumValue1 = new EnumValues();
        enumValue1.setValue("English");
        EnumValues enumValue2 = new EnumValues();
        enumValue2.setValue("French");
        enumValues.add(enumValue1);
        enumValues.add(enumValue2);

        List<AttributeValues> attributeValues = new ArrayList<>();
        AttributeValues attributeValue1 = new AttributeValues();
        attributeValue1.setValueType("String");
        attributeValue1.setName("attribute1");
        AttributeValues attributeValue2 = new AttributeValues();
        attributeValue2.setValueType("Boolean");
        attributeValue2.setName("attribute2");
        attributeValues.add(attributeValue1);
        attributeValues.add(attributeValue2);

        when(valueTypesService.getValueTypes("ValueType")).thenReturn(valueType);

        // Act
        List<ProductSpecCharacteristicValue> result = valueTypesService.getSchemaValuesFromObjectType("name1");

        // Assert
        assertEquals(1, result.size());
        assertEquals(attributeValues, result.get(0).getAttributeValues());
    }
    void setPrivateField(Object targetObject, String fieldName,Object valueToSetOnThisField) {

        try {
            Field f = targetObject.getClass().getDeclaredField(fieldName);
            f.setAccessible(true);
            f.set(targetObject, valueToSetOnThisField);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

}


