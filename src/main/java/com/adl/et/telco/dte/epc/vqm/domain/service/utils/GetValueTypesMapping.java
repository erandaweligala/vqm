package com.adl.et.telco.dte.epc.vqm.domain.service.utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.stereotype.Component;
import org.springframework.util.ObjectUtils;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Component
public class GetValueTypesMapping {

    private static final Logger LOGGER = LogManager.getLogger(GetValueTypesMapping.class);
    public static final String PROPERTIES = "properties";

    public List<Map<String,Object>> generateFromListToJsonObject(Object response) {
        LOGGER.info("Mapping started for the generateFromListToJsonObject");
        List<Map<String, Object>> fullList = (List<Map<String, Object>>) response;
        List<Map<String, Object>> convertedList = new ArrayList<>();

        for (int i = 0; i < fullList.size(); i++) {
            Map<String, Object> object = fullList.get(i);
            Map<String, Object> schema = (Map<String, Object>) object.get("schema");

            if (!ObjectUtils.isEmpty(schema.get(PROPERTIES))) {
                Map<String, Object> properties = (Map<String, Object>) schema.get(PROPERTIES);
                schema.put(PROPERTIES, convertPropertiesToJson(properties));
                object.put("schema", schema);
                convertedList.add(object);
            }
        }
        return convertedList;
    }

    private List<Map<String, Object>> convertPropertiesToJson(Map<String, Object> map) {
        return map.entrySet()
                .stream()
                .map(entry -> {
                    String key = entry.getKey();
                    Map<String, Object> typeMap = (Map<String, Object>) entry.getValue();
                    Map<String, Object> property = new HashMap<>();
                    property.put("name", key);
                    property.put("type", typeMap.get("type"));
                    return property;
                })
                .collect(Collectors.toList());
    }
}