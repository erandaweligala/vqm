package com.adl.et.telco.dte.epc.vqm.domain.service;

import com.adl.et.telco.dte.epc.vqm.application.exception.type.DomainException;
import com.adl.et.telco.dte.epc.vqm.application.transport.response.ServiceSpecificationWrapper;
import com.adl.et.telco.dte.epc.vqm.domain.boundary.AdapterClientInterface;
import com.adl.et.telco.dte.epc.vqm.domain.boundary.WorkFlowRepository;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.AttributeValues;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.ServiceSpecCharacteristic;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.ServiceSpecCharacteristicValue;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.servicespecification.*;
import com.adl.et.telco.dte.epc.vqm.domain.util.WorkFlowMappingUtils;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class ServiceSpecificationServiceImplTest {

    @Mock
    private AdapterClientInterface adapterClientInterface;

    @Mock
    private ObjectMapper objectMapper;

    @InjectMocks
    private ServiceSpecificationServiceImpl serviceSpecificationService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.initMocks(this);
    }

    @Test
    void testGetServiceSpecification() {
        // Mock data
        List<ServiceSpecification> mockServiceSpecifications = Collections.singletonList(new ServiceSpecification());
        when(adapterClientInterface.getServiceSpecification(any(), any())).thenReturn(mockServiceSpecifications);

        // Perform the test
        List<ServiceSpecificationDto> result = serviceSpecificationService.getServiceSpecification("0", "10", "fields");

        // Assertions
        assertEquals(1, result.size());
        // Add more assertions based on your requirements
    }

    @Test
    void testGetServiceSpecifications() {
        // Mock data
        ServiceSpecificationWrapper mockServiceSpecificationWrapper = new ServiceSpecificationWrapper();
        mockServiceSpecificationWrapper.setTotalCount("1");
        ServiceSpecification serviceSpecification1 = new ServiceSpecification();
        serviceSpecification1.setId("123");
        serviceSpecification1.setHref("http://example.com");
        serviceSpecification1.setName("Test Service Specification 1");
        serviceSpecification1.setDescription("This is a test service specification 1");
        serviceSpecification1.setLifecycleStatus("ACTIVE");
        //serviceSpecification1.setValidFor("2022-01-01");
        List<ServiceSpecRelationship> serviceSpecRelationship=new ArrayList<>();
        ServiceSpecRelationship serviceSpecRelationship1=new ServiceSpecRelationship();
        serviceSpecRelationship1.setId("Test ID 1");
        serviceSpecRelationship1.setName("Test Service Relationship");
        serviceSpecRelationship.add(serviceSpecRelationship1);
        serviceSpecification1.setServiceSpecRelationship(serviceSpecRelationship);
        ServiceSpecification serviceSpecification2 = new ServiceSpecification();
        serviceSpecification2.setId("456");
        serviceSpecification2.setHref("http://example.com");
        serviceSpecification2.setName("Test Service Specification 2");
        serviceSpecification2.setDescription("This is a test service specification 2");
        serviceSpecification2.setLifecycleStatus("INACTIVE");
        //serviceSpecification2.setValidFor("2023-01-01");

        List<ServiceSpecification> serviceSpecifications = new ArrayList<>();
        serviceSpecifications.add(serviceSpecification1);
        serviceSpecifications.add(serviceSpecification2);
        mockServiceSpecificationWrapper.setServiceSpecification(serviceSpecifications);
        when(adapterClientInterface.getServiceSpecifications(any(), any())).thenReturn(mockServiceSpecificationWrapper);

        // Perform the test
        ServiceSpecificationsResponseWrapper result = serviceSpecificationService.getServiceSpecifications("0", "10", "name", "id", "fields");

        // Assertions
        assertEquals("1", result.getTotalCount());
        assertEquals(2, result.getServiceSpecifications().size());
        // Add more assertions based on your requirements
    }
    @Test
    void testGetServiceSpecificationsWithNull() {
        // Mock data
        ServiceSpecificationWrapper mockServiceSpecificationWrapper = new ServiceSpecificationWrapper();
        mockServiceSpecificationWrapper.setTotalCount("1");
        mockServiceSpecificationWrapper.setServiceSpecification(null);
        when(adapterClientInterface.getServiceSpecifications(any(), any())).thenReturn(mockServiceSpecificationWrapper);

       assertThrows(DomainException.class,()->serviceSpecificationService.getServiceSpecifications("0", "10", "name", "id", "fields"));

    }
    @Test
    void test_valid_input_parameters() {
        // Arrange
        AdapterClientInterface adapterClientInterface = mock(AdapterClientInterface.class);
        ObjectMapper objectMapper = mock(ObjectMapper.class);
        ServiceSpecificationServiceImpl serviceSpecificationService = new ServiceSpecificationServiceImpl(adapterClientInterface);

        String offset = "0";
        String limit = "10";
        String name = "test";
        String id = "123";
        String fields = "field1,field2";

        ServiceSpecificationWrapper serviceSpecificationWrapper = new ServiceSpecificationWrapper();
        ServiceSpecification serviceSpecification = new ServiceSpecification();
        serviceSpecification.setId("123");
        serviceSpecification.setHref("http://example.com");
        serviceSpecification.setName("Test Service Specification");
        serviceSpecification.setDescription("This is a test service specification");
        serviceSpecification.setLifecycleStatus("ACTIVE");
        //serviceSpecification.setValidFor("2022-01-01");
        List<ServiceSpecRelationship> relationships = new ArrayList<>();
        ServiceSpecRelationship relationship = new ServiceSpecRelationship();
        relationship.setId("456");
        relationship.setName("Related Service Specification");
        relationships.add(relationship);
        serviceSpecification.setServiceSpecRelationship(relationships);
        List<SpecCharacteristic> characteristics = new ArrayList<>();
        SpecCharacteristic characteristic = new SpecCharacteristic();
        characteristic.setName("Characteristic 1");
        characteristic.setValueType("String");
        characteristics.add(characteristic);
        serviceSpecification.setSpecCharacteristic(characteristics);

        List<ServiceSpecification> serviceSpecifications = new ArrayList<>();
        serviceSpecifications.add(serviceSpecification);

        serviceSpecificationWrapper.setServiceSpecification(serviceSpecifications);

        when(adapterClientInterface.getServiceSpecifications(any(), any())).thenReturn(serviceSpecificationWrapper);

        // Act
        ServiceSpecificationByIdWrapper result = serviceSpecificationService.getServiceSpecificationsById(offset, limit, name, id, fields);

        // Assert
        assertNotNull(result);
        assertNotNull(result.getServiceSpecificationByIds());
        assertEquals("123", result.getServiceSpecificationByIds().getId());
        assertEquals("http://example.com", result.getServiceSpecificationByIds().getHref());
        assertEquals("Test Service Specification", result.getServiceSpecificationByIds().getName());
        assertEquals("This is a test service specification", result.getServiceSpecificationByIds().getDescription());
        assertEquals("ACTIVE", result.getServiceSpecificationByIds().getStatus());
        //assertEquals("2022-01-01", result.getServiceSpecificationByIds().getValidFor());
        assertNotNull(result.getServiceSpecificationByIds().getServiceSpecRelationship());
        assertEquals("456", result.getServiceSpecificationByIds().getServiceSpecRelationship().getId());
        assertEquals("Related Service Specification", result.getServiceSpecificationByIds().getServiceSpecRelationship().getName());
        assertNotNull(result.getServiceSpecificationByIds().getSpecCharacteristic());
        assertEquals(1, result.getServiceSpecificationByIds().getSpecCharacteristic().size());
        assertEquals("Characteristic 1", result.getServiceSpecificationByIds().getSpecCharacteristic().get(0).getName());
        assertEquals("String", result.getServiceSpecificationByIds().getSpecCharacteristic().get(0).getValueType());
    }

    // Handles and returns the correct ServiceSpecificationById object when there are multiple ServiceSpecification objects returned from the adapterClientInterface
    @Test
    void test_multiple_service_specifications() {
        // Arrange
        AdapterClientInterface adapterClientInterface = mock(AdapterClientInterface.class);
        ObjectMapper objectMapper = mock(ObjectMapper.class);
        ServiceSpecificationServiceImpl serviceSpecificationService = new ServiceSpecificationServiceImpl(adapterClientInterface);

        String offset = "0";
        String limit = "10";
        String name = "test";
        String id = "123";
        String fields = "field1,field2";

        ServiceSpecificationWrapper serviceSpecificationWrapper = new ServiceSpecificationWrapper();

        ServiceSpecification serviceSpecification1 = new ServiceSpecification();
        serviceSpecification1.setId("123");
        serviceSpecification1.setHref("http://example.com");
        serviceSpecification1.setName("Test Service Specification 1");
        serviceSpecification1.setDescription("This is a test service specification 1");
        serviceSpecification1.setLifecycleStatus("ACTIVE");
        //serviceSpecification1.setValidFor("2022-01-01");
        List<ServiceSpecRelationship> serviceSpecRelationship=new ArrayList<>();
        ServiceSpecRelationship serviceSpecRelationship1=new ServiceSpecRelationship();
        serviceSpecRelationship1.setId("Test ID 1");
        serviceSpecRelationship1.setName("Test Service Relationship");
        serviceSpecRelationship.add(serviceSpecRelationship1);
        serviceSpecification1.setServiceSpecRelationship(serviceSpecRelationship);
        ServiceSpecification serviceSpecification2 = new ServiceSpecification();
        serviceSpecification2.setId("456");
        serviceSpecification2.setHref("http://example.com");
        serviceSpecification2.setName("Test Service Specification 2");
        serviceSpecification2.setDescription("This is a test service specification 2");
        serviceSpecification2.setLifecycleStatus("INACTIVE");
        //serviceSpecification2.setValidFor("2023-01-01");

        List<ServiceSpecification> serviceSpecifications = new ArrayList<>();
        serviceSpecifications.add(serviceSpecification1);
        serviceSpecifications.add(serviceSpecification2);

        serviceSpecificationWrapper.setServiceSpecification(serviceSpecifications);

        when(adapterClientInterface.getServiceSpecifications(any(), any())).thenReturn(serviceSpecificationWrapper);

        // Act
        ServiceSpecificationByIdWrapper result = serviceSpecificationService.getServiceSpecificationsById(offset, limit, name, id, fields);

        // Assert
        assertNotNull(result);
        assertNotNull(result.getServiceSpecificationByIds());
        assertEquals("123", result.getServiceSpecificationByIds().getId());
        assertEquals("http://example.com", result.getServiceSpecificationByIds().getHref());
        assertEquals("Test Service Specification 1", result.getServiceSpecificationByIds().getName());
        assertEquals("This is a test service specification 1", result.getServiceSpecificationByIds().getDescription());
        assertEquals("ACTIVE", result.getServiceSpecificationByIds().getStatus());
        //assertEquals("2022-01-01", result.getServiceSpecificationByIds().getValidFor());
    }


    @Test
    void test_serviceSpecificationMapping() {
        // Create mock objects
        AdapterClientInterface adapterClientInterfaceMock = Mockito.mock(AdapterClientInterface.class);
        ObjectMapper objectMapperMock = Mockito.mock(ObjectMapper.class);

        // Create test data
        ServiceSpecificationServiceImpl serviceSpecificationService = new ServiceSpecificationServiceImpl(adapterClientInterfaceMock);
        ServiceSpecification serviceSpecification = new ServiceSpecification();
        serviceSpecification.setId("1");
        serviceSpecification.setName("Test Service");
        serviceSpecification.setHref("http://example.com/service");
        serviceSpecification.setDescription("Test service description");
        serviceSpecification.setVersion("1.0");
        serviceSpecification.setBaseType("BaseType");
        serviceSpecification.setSchemaLocation("http://example.com/schema");
        serviceSpecification.setType("Type");
        serviceSpecification.setReferredType("ReferredType");
        List<SpecCharacteristic> specCharacteristics = new ArrayList<>();
        SpecCharacteristic specCharacteristic = new SpecCharacteristic();
        specCharacteristic.setConfigurable(true);
        specCharacteristic.setDescription("Test characteristic description");
        specCharacteristic.setExtensible(true);
        specCharacteristic.setIsUnique(true);
        specCharacteristic.setMaxCardinality("1");
        specCharacteristic.setMinCardinality("0");
        specCharacteristic.setName("Test Characteristic");
        specCharacteristic.setRegex("^[A-Za-z]+$");
        specCharacteristic.setValueType("String");
        specCharacteristic.setCharType("CharType");
        List<CharacteristicValueSpecification> characteristicValueSpecifications = new ArrayList<>();
        CharacteristicValueSpecification characteristicValueSpecification = new CharacteristicValueSpecification();
        characteristicValueSpecification.setIsDefault(true);
        characteristicValueSpecification.setValue("Test Value");
        characteristicValueSpecifications.add(characteristicValueSpecification);
        specCharacteristic.setCharacteristicValueSpecification(characteristicValueSpecifications);
        specCharacteristics.add(specCharacteristic);
        serviceSpecification.setSpecCharacteristic(specCharacteristics);
        List<ServiceSpecRelationship> serviceSpecRelationship=new ArrayList<>();
        ServiceSpecRelationship serviceSpecRelationship1=new ServiceSpecRelationship();
        serviceSpecRelationship1.setId("Test ID 1");
        serviceSpecRelationship1.setName("Test Service Relationship");
        serviceSpecRelationship.add(serviceSpecRelationship1);
        serviceSpecification.setServiceSpecRelationship(serviceSpecRelationship);
        // Call the method under test
        List<ServiceSpecificationDto> mappedServiceSpecification = new ArrayList<>();
        serviceSpecificationService.serviceSpecificationMapping(serviceSpecification, specCharacteristics, mappedServiceSpecification);

        // Verify the result
        assertEquals(1, mappedServiceSpecification.size());
        ServiceSpecificationDto serviceSpecificationDto = mappedServiceSpecification.get(0);
        assertEquals("1", serviceSpecificationDto.getId());
        assertEquals("Test Service", serviceSpecificationDto.getName());
        assertEquals("http://example.com/service", serviceSpecificationDto.getHref());
        assertEquals("Test service description", serviceSpecificationDto.getDescription());
        assertEquals("1.0", serviceSpecificationDto.getVersion());
        assertEquals("BaseType", serviceSpecificationDto.getBaseType());
        assertEquals("http://example.com/schema", serviceSpecificationDto.getSchemaLocation());
        assertEquals("Type", serviceSpecificationDto.getType());
        assertEquals("ReferredType", serviceSpecificationDto.getReferredType());
        assertNotNull(serviceSpecificationDto.getServiceSpecRelationship());
        List<ServiceSpecCharacteristic> transformedCharacteristics = serviceSpecificationDto.getProductSpecCharacteristic();
        assertEquals(1, transformedCharacteristics.size());
        ServiceSpecCharacteristic transformedCharacteristic = transformedCharacteristics.get(0);
        assertTrue(transformedCharacteristic.isConfigurable());
        assertEquals("Test characteristic description", transformedCharacteristic.getDescription());
        assertTrue(transformedCharacteristic.isExtensible());
        assertTrue(transformedCharacteristic.getIsUnique());
        assertEquals("1", transformedCharacteristic.getMaxCardinality());
        assertEquals("0", transformedCharacteristic.getMinCardinality());
        assertEquals("Test Characteristic", transformedCharacteristic.getName());
        assertEquals("^[A-Za-z]+$", transformedCharacteristic.getRegex());
        assertEquals("String", transformedCharacteristic.getValueType());
        assertEquals("CharType", transformedCharacteristic.getCharType());
        List<ServiceSpecCharacteristicValue> transformedValues = transformedCharacteristic.getProductSpecCharacteristicValue();
        assertEquals(1, transformedValues.size());
        ServiceSpecCharacteristicValue transformedValue = transformedValues.get(0);
        //assertTrue(transformedValue.isIsDefault());
        List<AttributeValues> attributeValues = transformedValue.getAttributeValues();
        assertEquals(1, attributeValues.size());
    }
    @Test
    void testSneakyThrows() throws Exception {
        AdapterClientInterface adapterClientInterface = mock(AdapterClientInterface.class);
        ObjectMapper objectMapper = mock(ObjectMapper.class);
        ServiceSpecificationServiceImpl serviceSpecificationService = new ServiceSpecificationServiceImpl(adapterClientInterface);
        when(adapterClientInterface.getServiceSpecifications(anyMap(),anyMap())).thenThrow(new RuntimeException());
        assertThrows(Exception.class, () ->  serviceSpecificationService.getServiceSpecifications(anyString(),anyString(),anyString(),anyString(),anyString()));
    }

}
