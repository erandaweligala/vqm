package com.adl.et.telco.dte.epc.vqm.domain.service.utils;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.Assert.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class GetValueTypesMappingTest {

    @Test
    void generateFromListToJsonObject() {
        // Mock response
        List<Map<String, Object>> response = new ArrayList<>();
        Map<String, Object> object1 = new HashMap<>();
        Map<String, Object> schema1 = new HashMap<>();
        Map<String, Object> properties1 = new HashMap<>();
        properties1.put("prop1", Map.of("type", "string"));
        schema1.put("properties", properties1);
        object1.put("schema", schema1);
        response.add(object1);

        // Instantiate the class under test
        GetValueTypesMapping mapping = new GetValueTypesMapping();

        // Call the method under test
        List<Map<String, Object>> convertedList = mapping.generateFromListToJsonObject(response);

        // Verify the result
        assertEquals(1, convertedList.size());
        Map<String, Object> convertedObject = convertedList.get(0);
        assertTrue(convertedObject.containsKey("schema"));
        Map<String, Object> convertedSchema = (Map<String, Object>) convertedObject.get("schema");
        assertTrue(convertedSchema.containsKey("properties"));
        List<Map<String, Object>> convertedProperties = (List<Map<String, Object>>) convertedSchema.get("properties");
        assertEquals(1, convertedProperties.size());
        Map<String, Object> convertedProperty = convertedProperties.get(0);
        assertEquals("prop1", convertedProperty.get("name"));
        assertEquals("string", convertedProperty.get("type"));
    }


}