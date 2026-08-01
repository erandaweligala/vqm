package com.adl.et.telco.dte.epc.vqm.domain.service;

import com.adl.et.telco.dte.epc.vqm.domain.boundary.AdapterClientInterface;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.*;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.productspec.ProductSpecification;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.productspec.ProductSpecificationResponse;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.relatedParty.RelatedParty;
import com.adl.et.telco.dte.epc.vqm.domain.util.ProductSpecificationMappingUtils;
import com.adl.et.telco.dte.epc.vqm.external.repository.ProductSpecificLocationRepositoryInterface;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.lang.reflect.Field;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ProductSpecificationServiceImplTest {
    @InjectMocks
    private ProductSpecificationServiceImpl productService;

    @Mock
    private RelatedParty relatedParty;
    @Mock
    private AdapterClientInterface adapterClientInterface;

    @Mock
    private ProductSpecificLocationRepositoryInterface locationRepositoryInterface;

    @Mock
    private ProductSpecificationMappingUtils productSpecificationMappingUtils;

    @InjectMocks
    private ProductSpecificationServiceImpl productSpecificationService;


    @Mock
    private ObjectMapper objectMapper;

    @BeforeEach
    void setUp() {
        objectMapper = new ObjectMapper();
        MockitoAnnotations.initMocks(this);
        List<String> language = Arrays.asList("English", "French");
        setPrivateField(productService,"language",language);
    }


    @Test
    void testGetProductSpecificationById() {
        // Test data
        String id = "123";
        String tenantId = "tenant1";

        ProductSpecificationDto productSpecificationDto = new ProductSpecificationDto();
        ProductSpecCharacteristicDto productSpecCharacteristicDto = new ProductSpecCharacteristicDto();

        ProductSpecCharacteristicValueDto productSpecCharacteristicValueDto = new ProductSpecCharacteristicValueDto();
        productSpecCharacteristicValueDto.setValue(new Object());

        List<ProductSpecCharacteristicValueDto> productSpecCharacteristicValue = new ArrayList<>();
        productSpecCharacteristicValue.add(productSpecCharacteristicValueDto);
        productSpecCharacteristicDto.setProductSpecCharacteristicValue(productSpecCharacteristicValue);
        List<ProductSpecCharacteristicDto> productSpecCharacteristicDtos = new ArrayList<>();
        ProductSpecCharacteristicDto dto = new ProductSpecCharacteristicDto();
        ProductSpecCharacteristicValueDto characteristicValue = new ProductSpecCharacteristicValueDto();
        HashMap<String, Object> objectObjectHashMap = new HashMap<>();
        objectObjectHashMap.put("Language1","abc");
        characteristicValue.setValue(objectObjectHashMap);
        dto.setProductSpecCharacteristicValue(List.of(characteristicValue));
        productSpecCharacteristicDtos.add(dto);
        productSpecCharacteristicDtos.add(productSpecCharacteristicDto);
        productSpecificationDto.setId(id);
        productSpecificationDto.setProductSpecCharacteristic(productSpecCharacteristicDtos);

        when(adapterClientInterface.getProductSpecification(any(), any(), any())).thenReturn(productSpecificationDto);
        when(objectMapper.convertValue(objectObjectHashMap, HashMap.class)).thenReturn(objectObjectHashMap);

        com.adl.et.telco.dte.epc.vqm.domain.entities.dto.ProductSpecification result = productService.getProductSpecificationById(id, tenantId);


        assertNotNull(result);


    }

    @Test
    void test_transforms_product_spec_characteristic_value_dto() {
        // Create instance of ProductSpecificationServiceImpl
        ProductSpecificationServiceImpl productService = new ProductSpecificationServiceImpl(null, null, null, null);

        // Create a ProductSpecCharacteristicDto object
        ProductSpecCharacteristicDto characteristicDto = new ProductSpecCharacteristicDto();
        // Set up the characteristicDto object with necessary data

        // Create a list of ProductSpecCharacteristicValueDto objects
        List<ProductSpecCharacteristicValueDto> valueDtos = new ArrayList<>();
        // Set up the valueDtos list with necessary data

        characteristicDto.setProductSpecCharacteristicValue(valueDtos);
        // Call the method under test
        List<ProductSpecCharacteristicValue> result = productService.productSpecCharacteristicValueMapping(characteristicDto, new ArrayList<>(), null, null);

        // Assert the result
        assertNotNull(result);
        // Add more assertions as needed
    }


    // getProductSpecificationById method returns a ProductSpecification object with a list of ProductSpecCharacteristic objects
    @Test
    void test_getProductSpecificationById_characteristicsList() {
        // Arrange
        String id = "123";
        String tenantId = "456";
        ProductSpecificationDto productSpecificationDto = new ProductSpecificationDto();
        productSpecificationDto.setId(id);
        List<ProductSpecCharacteristicDto> characteristicDtos = new ArrayList<>();
        characteristicDtos.add(new ProductSpecCharacteristicDto());
        productSpecificationDto.setProductSpecCharacteristic(characteristicDtos);
        AdapterClientInterface adapterClientInterface = mock(AdapterClientInterface.class);
        when(adapterClientInterface.getProductSpecification(eq(Map.of("id", id)), anyMap(), eq(tenantId))).thenReturn(productSpecificationDto);
        ProductSpecificationServiceImpl service = new ProductSpecificationServiceImpl(adapterClientInterface, null, null, null);

        // Act
        com.adl.et.telco.dte.epc.vqm.domain.entities.dto.ProductSpecification result = service.getProductSpecificationById(id, tenantId);

        // Assert
        assertEquals(1, result.getProductSpecCharacteristic().size());
    }

    // getProductSpecificationById method returns a ProductSpecification object with a list of ProductSpecCharacteristicValue objects
    @Test
    void test_getProductSpecificationById_characteristicValuesList() {
        // Arrange
        String id = "123";
        String tenantId = "456";
        ProductSpecificationDto productSpecificationDto = new ProductSpecificationDto();
        productSpecificationDto.setId(id);
        List<ProductSpecCharacteristicDto> characteristicDtos = new ArrayList<>();
        ProductSpecCharacteristicDto characteristicDto = new ProductSpecCharacteristicDto();
        List<ProductSpecCharacteristicValueDto> valueDtos = new ArrayList<>();
        valueDtos.add(new ProductSpecCharacteristicValueDto());
        characteristicDto.setProductSpecCharacteristicValue(valueDtos);
        characteristicDtos.add(characteristicDto);
        productSpecificationDto.setProductSpecCharacteristic(characteristicDtos);
        AdapterClientInterface adapterClientInterface = mock(AdapterClientInterface.class);
        when(adapterClientInterface.getProductSpecification(eq(Map.of("id", id)), anyMap(), eq(tenantId))).thenReturn(productSpecificationDto);
        ProductSpecificationServiceImpl service = new ProductSpecificationServiceImpl(adapterClientInterface, null, null, null);

        // Act
        com.adl.et.telco.dte.epc.vqm.domain.entities.dto.ProductSpecification result = service.getProductSpecificationById(id, tenantId);

        // Assert
        assertEquals(1, result.getProductSpecCharacteristic().get(0).getProductSpecCharacteristicValue().size());
    }

    // getProductSpecificationById method returns a ProductSpecification object with a null ProductSpecCharacteristicValue object
    @Test
    void test_getProductSpecificationById_nullCharacteristicValue() {
        // Arrange
        String id = "123";
        String tenantId = "456";
        ProductSpecificationDto productSpecificationDto = new ProductSpecificationDto();
        productSpecificationDto.setId(id);
        List<ProductSpecCharacteristicDto> characteristicDtos = new ArrayList<>();
        ProductSpecCharacteristicDto characteristicDto = new ProductSpecCharacteristicDto();
        characteristicDto.setProductSpecCharacteristicValue(null);
        characteristicDtos.add(characteristicDto);
        productSpecificationDto.setProductSpecCharacteristic(characteristicDtos);
        AdapterClientInterface adapterClientInterface = mock(AdapterClientInterface.class);
        when(adapterClientInterface.getProductSpecification(eq(Map.of("id", id)), anyMap(), eq(tenantId))).thenReturn(productSpecificationDto);
        ProductSpecificationServiceImpl service = new ProductSpecificationServiceImpl(adapterClientInterface, null, null, null);

        // Act
        com.adl.et.telco.dte.epc.vqm.domain.entities.dto.ProductSpecification result = service.getProductSpecificationById(id, tenantId);

        // Assert
        assertNull(result.getProductSpecCharacteristic().get(0).getProductSpecCharacteristicValue());
    }


    // Add more test cases for other methods as needed

    private ProductSpecification createMockProductSpecification() {
        ProductSpecification productSpecification = new ProductSpecification();
        productSpecification.setId("1");

        return productSpecification;
    }


    @Test
    void test_transforms_product_specification_dto() {
        // Create test data
        ProductSpecificationDto productSpecificationDto = new ProductSpecificationDto();
        productSpecificationDto.setId("123");
        productSpecificationDto.setName("name");

        List<ProductSpecCharacteristicDto> productSpecCharacteristic = new ArrayList<>();
        ProductSpecCharacteristicDto productSpecCharacteristicDto = new ProductSpecCharacteristicDto();
        productSpecCharacteristicDto.setName("name");
        productSpecCharacteristicDto.setCharType("charType");
        productSpecCharacteristicDto.setValueType("valueType");
        productSpecCharacteristic.add(productSpecCharacteristicDto);
        productSpecificationDto.setProductSpecCharacteristic(productSpecCharacteristic);

        ProductSpecificationServiceImpl service = new ProductSpecificationServiceImpl(adapterClientInterface, null, null, null);

        // Invoke method to be tested
        List<String> language = new ArrayList<>();
        language.add("Java");
        language.add("Python");

        com.adl.et.telco.dte.epc.vqm.domain.entities.dto.ProductSpecification result = service.productSpecificationMapping(productSpecificationDto, language);

        // Perform assertions
        assertNotNull(result);
        // Add more assertions as needed
    }

    @Test
    void testGetProductSpecificationTemplateById() {
        // Mock data
        String id = "exampleId";
        com.adl.et.telco.dte.epc.vqm.domain.entities.dto.productspec.ProductSpecification productSpecification = new com.adl.et.telco.dte.epc.vqm.domain.entities.dto.productspec.ProductSpecification();
        List<ProductSpecificLocation> locations = List.of(new ProductSpecificLocation());

        // Mock behavior
        when(adapterClientInterface.getProductSpecificationTemplateById(Map.of("id", id))).thenReturn(productSpecification);
        when(locationRepositoryInterface.findAllLocationsNative(id)).thenReturn(locations);
        ProductSpecificationResponse productSpecificationResponse = new ProductSpecificationResponse();
        when(productSpecificationMappingUtils.productSpecificationByIdMapping(productSpecification, locations)).thenReturn(productSpecificationResponse);

        // Invoke the method
        ProductSpecificationResponse result = productService.getProductSpecificationTemplateById(id);

        // Verify interactions and result
        verify(adapterClientInterface).getProductSpecificationTemplateById(Map.of("id", id));
        verify(locationRepositoryInterface).findAllLocationsNative(id);
        verify(productSpecificationMappingUtils).productSpecificationByIdMapping(productSpecification, locations);
        assertEquals(productSpecificationResponse,result);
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
    @Test
    void testSneakyThrows() throws Exception {

        when(adapterClientInterface.getProductSpecification(anyMap(),anyMap(),anyString())).thenThrow(new RuntimeException());
        when(adapterClientInterface.getProductSpecificationTemplateById(anyMap())).thenThrow(new RuntimeException());
        assertThrows(Exception.class, () ->  productService.getProductSpecificationById(anyString(),anyString()));
        assertThrows(Exception.class, () ->  productService.getProductSpecificationTemplateById(anyString()));
    }

}




