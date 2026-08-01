package com.adl.et.telco.dte.epc.vqm.domain.service;

import com.adl.et.telco.dte.epc.vqm.application.constant.AppConstants;
import com.adl.et.telco.dte.epc.vqm.application.constant.ErrorConstants;
import com.adl.et.telco.dte.epc.vqm.application.exception.type.DomainException;
import com.adl.et.telco.dte.epc.vqm.application.transport.response.ServiceSpecificationWrapper;
import com.adl.et.telco.dte.epc.vqm.domain.boundary.AdapterClientInterface;
import com.adl.et.telco.dte.epc.vqm.domain.boundary.ServiceSpecificationService;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.AttributeValues;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.ServiceSpecCharacteristic;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.ServiceSpecCharacteristicValue;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.servicespecification.*;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class ServiceSpecificationServiceImpl implements ServiceSpecificationService {

    @Value("${excludingCharTypes}")
    private List<String> excludingCharTypes;
    @Value("${language}")
    private List<String> language;
    @Value("${fields.getServiceSpecification}")
    private String getServiceSpecification;

    private final AdapterClientInterface adapterClientInterface;

    public static final Logger LOGGER = LogManager.getLogger(ServiceSpecificationServiceImpl.class);

    public ServiceSpecificationServiceImpl(AdapterClientInterface adapterClientInterface) {
        this.adapterClientInterface = adapterClientInterface;
    }

    /**
     * Retrieves the service specification.
     *
     * @param offset for pagination
     * @param limit  for pagination
     * @param fields for segregation
     * @return the ServiceSpecification object
     */

    @Override
    public List<ServiceSpecificationDto> getServiceSpecification(String offset, String limit, String fields) {
        LOGGER.info("offset = {} | limit = {} | fields = {} getServiceSpecification Request Started Processing", offset, limit, fields);
        List<ServiceSpecificationDto> mappedServiceSpecification = new ArrayList<>();
        // get service specification
        List<ServiceSpecification> serviceSpecifications = adapterClientInterface.getServiceSpecification(new HashMap<>(), getServiceSpecificationQueryParams(offset, limit));
        if (Objects.nonNull(serviceSpecifications) && !serviceSpecifications.isEmpty()) {
            serviceSpecifications.forEach(serviceSpecification -> serviceSpecificationMapping(serviceSpecification,serviceSpecification.getSpecCharacteristic(),mappedServiceSpecification));
        }
        return mappedServiceSpecification;
    }



    void serviceSpecificationMapping(ServiceSpecification serviceSpecification, List<SpecCharacteristic> specCharacteristics, List<ServiceSpecificationDto> mappedServiceSpecification) {
        List<ServiceSpecCharacteristic> transformedCharacteristics = new ArrayList<>();
        if (Objects.nonNull(specCharacteristics) && !specCharacteristics.isEmpty()) {
            specCharacteristics.forEach(
                    specCharacteristic -> {
                        ServiceSpecCharacteristic serviceSpecCharacteristic = new ServiceSpecCharacteristic();
                        serviceSpecCharacteristic.setConfigurable(specCharacteristic.getConfigurable());
                        serviceSpecCharacteristic.setDescription(specCharacteristic.getDescription());
                        serviceSpecCharacteristic.setExtensible(specCharacteristic.getExtensible());
                        serviceSpecCharacteristic.setIsUnique(specCharacteristic.getIsUnique());
                        serviceSpecCharacteristic.setMaxCardinality(specCharacteristic.getMaxCardinality());
                        serviceSpecCharacteristic.setMinCardinality(specCharacteristic.getMinCardinality());
                        serviceSpecCharacteristic.setName(specCharacteristic.getName());
                        serviceSpecCharacteristic.setRegex(specCharacteristic.getRegex());
                        serviceSpecCharacteristic.setValueType(specCharacteristic.getValueType());
                        serviceSpecCharacteristic.setCharType(specCharacteristic.getCharType());

                        List<ServiceSpecCharacteristicValue> serviceSpecCharacteristicValues = new ArrayList<>();

                        if (specCharacteristic.getCharacteristicValueSpecification() == null || specCharacteristic.getCharacteristicValueSpecification().isEmpty()) {
                            serviceSpecCharacteristic.setProductSpecCharacteristicValue(null);
                        } else {
                            serviceSpecCharacteristicValueMapping(specCharacteristic, serviceSpecCharacteristicValues);
                            serviceSpecCharacteristic.setProductSpecCharacteristicValue(serviceSpecCharacteristicValues);
                        }
                        transformedCharacteristics.add(serviceSpecCharacteristic);
                    }
            );
        }
        // crate serviceSpecification dto object
        ServiceSpecificationDto serviceSpecificationDto = new ServiceSpecificationDto();
        serviceSpecificationDto.setId(serviceSpecification.getId());
        serviceSpecificationDto.setName(serviceSpecification.getName());
        serviceSpecificationDto.setHref(serviceSpecification.getHref());
        serviceSpecificationDto.setDescription(serviceSpecification.getDescription());
        serviceSpecificationDto.setVersion(serviceSpecification.getVersion());
        serviceSpecificationDto.setBaseType(serviceSpecification.getBaseType());
        serviceSpecificationDto.setSchemaLocation(serviceSpecification.getSchemaLocation());
        serviceSpecificationDto.setType(serviceSpecification.getType());
        serviceSpecificationDto.setReferredType(serviceSpecification.getReferredType());
        serviceSpecificationDto.setServiceSpecRelationship(serviceSpecification.getServiceSpecRelationship());
        serviceSpecificationDto.setProductSpecCharacteristic(transformedCharacteristics);
        mappedServiceSpecification.add(serviceSpecificationDto);
    }

    private Map<String, Object> getServiceSpecificationQueryParams(String offset, String limit) {
        Map<String, Object> getQueryParams = new HashMap<>();
        getQueryParams.put(AppConstants.FIELDS, getServiceSpecification);
        getQueryParams.put(AppConstants.OFFSET, offset);
        getQueryParams.put(AppConstants.LIMIT, limit);
        return getQueryParams;
    }

    /**
     * Transforms a list of ProductSpecCharacteristicValueDto objects into a list of ProductSpecCharacteristicValue
     * objects, with each object containing a list of AttributeValues objects representing the attribute values of the
     * original object.
     *
     * @param transformedValues list of transformedValues
     */
    private void serviceSpecCharacteristicValueMapping(SpecCharacteristic serviceSpecifications, List<ServiceSpecCharacteristicValue> transformedValues) {
        List<ServiceSpecCharacteristicValue> mappedValues = new ArrayList<>();
        if (Objects.nonNull(serviceSpecifications) && Objects.nonNull(serviceSpecifications.getCharacteristicValueSpecification())) {
            // sequential: the per-element work is a handful of field copies, so splitting it across the common
            // ForkJoinPool costs more than it saves and steals threads from concurrent requests
            mappedValues = serviceSpecifications.getCharacteristicValueSpecification().stream()
                    .map(valueDto -> {
                        ServiceSpecCharacteristicValue value = new ServiceSpecCharacteristicValue();
                        value.setIsDefault(valueDto.getIsDefault());
                        List<AttributeValues> transformedAttributeValues = new ArrayList<>();
                        if (Objects.nonNull(valueDto.getValue())) {
                            Class<?> valueType = valueDto.getValue().getClass();
                            AttributeValues attributeValues = new AttributeValues();
                            attributeValues.setValueType(valueType.getSimpleName());
                            attributeValues.setName("");
                            attributeValues.setValue(valueDto.getValue());
                            transformedAttributeValues.add(attributeValues);
                        }
                        value.setAttributeValues(transformedAttributeValues);
                        return value;
                    })
                    .collect(Collectors.toList());
        }
        transformedValues.addAll(mappedValues);
    }

    @Override
    public ServiceSpecificationsResponseWrapper getServiceSpecifications(String offset, String limit,String name,String id, String fields) {

        ServiceSpecificationWrapper serviceSpecificationWrapper = adapterClientInterface.getServiceSpecifications(new HashMap<>(), getServiceSpecificationsQueryParams(offset, limit,name,id,fields));

        if (Objects.isNull(serviceSpecificationWrapper) || Objects.isNull(serviceSpecificationWrapper.getServiceSpecification())) {
            throw new DomainException(ErrorConstants.SERVICE_SPECIFICATION_NOT_FOUND, ErrorConstants.SERVICE_SPECIFICATION_NOT_FOUND_ERROR_CODE);
        }

        ServiceSpecificationsResponseWrapper responseWrapper = new ServiceSpecificationsResponseWrapper();
        responseWrapper.setTotalCount(serviceSpecificationWrapper.getTotalCount());
        responseWrapper.setServiceSpecifications(serviceSpecificationWrapper.getServiceSpecification()
                .stream()
                .map(this::convertToServiceSpecifications)
                .collect(Collectors.toList()));

        return responseWrapper;

    }





    @Override
    public ServiceSpecificationByIdWrapper getServiceSpecificationsById(String offset, String limit, String name, String id, String fields) {

        LOGGER.info("Client call started in createServiceSpecificationServiceImpl");
        ServiceSpecificationWrapper serviceSpecificationWrapper = adapterClientInterface.getServiceSpecifications(new HashMap<>(), getServiceSpecificationsQueryParams(offset, limit, name, id, fields));
        LOGGER.info("Request completed in ServiceSpecificationServiceImpl");

        if (Objects.isNull(serviceSpecificationWrapper)
                || Objects.isNull(serviceSpecificationWrapper.getServiceSpecification())
                || serviceSpecificationWrapper.getServiceSpecification().isEmpty()) {
            throw new DomainException(ErrorConstants.SERVICE_SPECIFICATION_NOT_FOUND, ErrorConstants.SERVICE_SPECIFICATION_NOT_FOUND_ERROR_CODE);
        }

        ServiceSpecificationByIdWrapper serviceSpecificationByIdWrapper = new ServiceSpecificationByIdWrapper();
        ServiceSpecification serviceSpecificationObject =serviceSpecificationWrapper.getServiceSpecification().get(0);

        ServiceSpecificationById serviceSpecificationById = new ServiceSpecificationById();
        serviceSpecificationById.setId(serviceSpecificationObject.getId());
        serviceSpecificationById.setHref(serviceSpecificationObject.getHref());
        serviceSpecificationById.setName(serviceSpecificationObject.getName());
        serviceSpecificationById.setDescription(serviceSpecificationObject.getDescription());
        serviceSpecificationById.setStatus(serviceSpecificationObject.getLifecycleStatus());
        serviceSpecificationById.setValidFor(serviceSpecificationObject.getValidFor());
        if (Objects.nonNull(serviceSpecificationObject.getServiceSpecRelationship()) && !serviceSpecificationObject.getServiceSpecRelationship().isEmpty()) {
            serviceSpecificationById.setServiceSpecRelationship(serviceSpecificationObject.getServiceSpecRelationship().get(0));
        }
        serviceSpecificationById.setSpecCharacteristic(serviceSpecificationObject.getSpecCharacteristic());

        serviceSpecificationByIdWrapper.setServiceSpecificationByIds(serviceSpecificationById);

        return serviceSpecificationByIdWrapper;
    }




    private ServiceSpecifications convertToServiceSpecifications(ServiceSpecification serviceSpecification) {
        ServiceSpecifications serviceSpecifications = new ServiceSpecifications();
        serviceSpecifications.setId(serviceSpecification.getId());
        serviceSpecifications.setHref(serviceSpecification.getHref());
        serviceSpecifications.setName(serviceSpecification.getName());
        serviceSpecifications.setStatus(serviceSpecification.getLifecycleStatus());
        serviceSpecifications.setDescription(serviceSpecification.getDescription());
        serviceSpecifications.setValidFor(serviceSpecification.getValidFor());
        if(Objects.nonNull(serviceSpecification.getServiceSpecRelationship()) && !serviceSpecification.getServiceSpecRelationship().isEmpty()){
            ServiceSpecRelationship relationship = serviceSpecification.getServiceSpecRelationship().get(0);
            serviceSpecifications.setRole(relationship.getRole());
        }
        return serviceSpecifications;
    }




    private Map<String, Object> getServiceSpecificationsQueryParams(String offset, String limit,String name,String id, String queryParams) {
        String decodedSpecificationName = "";
        String decodedSpecificationId ="";
        Map<String, Object> getQueryParams = new HashMap<>();
        if (Objects.nonNull(name)) {
            decodedSpecificationName = URLDecoder.decode(name, StandardCharsets.UTF_8);
        }
        if(Objects.nonNull(id)){
            decodedSpecificationId = URLDecoder.decode(id, StandardCharsets.UTF_8);
        }
        getQueryParams.put(AppConstants.ID,decodedSpecificationId);
        getQueryParams.put(AppConstants.NAME, decodedSpecificationName);
        getQueryParams.put(AppConstants.FIELDS, getServiceSpecification);
        getQueryParams.put(AppConstants.OFFSET, offset);
        getQueryParams.put(AppConstants.LIMIT, limit);
        return getQueryParams;
    }


}

