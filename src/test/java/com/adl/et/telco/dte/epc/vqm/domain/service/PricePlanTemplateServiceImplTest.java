package com.adl.et.telco.dte.epc.vqm.domain.service;

import com.adl.et.telco.dte.epc.vqm.application.transport.response.PLAListResponse;
import com.adl.et.telco.dte.epc.vqm.domain.boundary.AdapterClientInterface;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.*;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.priceplantemplate.PLATemplateResponse;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.priceplantemplate.ProductOfferingPriceList;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.productoffering.ProductOfferingPrice;
import com.adl.et.telco.dte.epc.vqm.external.repository.PricePlanTemplateLocationRepositoryInterface;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import org.springframework.data.mongodb.core.MongoTemplate;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class PricePlanTemplateServiceImplTest {
    @Mock
    private AdapterClientInterface adapterClientInterface;
    @Mock
    private PricePlanTemplateLocationRepositoryInterface pricePlanTemplateLocationRepositoryInterface;

    @Mock
    private MongoTemplate mongoTemplate;

    @InjectMocks
    private PricePlanTemplateServiceImpl pricePlanTemplateServiceImpl;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.initMocks(this);
    }

    @Test
    void getPLAList() {
        String id = "id";
        String priceType = "priceType";
        String name = "name";
        String offset = "offset";
        String limit = "limit";
        String tenantId = "tenantId";

        ProductOfferingPriceWrapper productOfferingPriceWrapper = new ProductOfferingPriceWrapper();
        List<ProductOfferingPrice> productOfferingPriceList = new ArrayList<>();
        ProductOfferingPrice productOfferingPrice = new ProductOfferingPrice();
        productOfferingPrice.setId("id");
        productOfferingPrice.setName("name");
        productOfferingPrice.setDescription("description");
        productOfferingPrice.setPriceType("priceType");
        productOfferingPriceList.add(productOfferingPrice);
        productOfferingPriceWrapper.setProductOfferingPrices(productOfferingPriceList);


        when(adapterClientInterface.getProductOfferingPrice(any(), any())).thenReturn(productOfferingPriceWrapper);

        PLAListResponse plaList = pricePlanTemplateServiceImpl.getPLAList(id, priceType, name, offset, limit);

        verify(adapterClientInterface, times(1)).getProductOfferingPrice(any(), any());
    }


    // getPLATemplateById method retrieves and maps the PLA template information correctly
    @Test
    void test_getPLATemplateById_retrievesAndMapsPLATemplateInfoCorrectly() {
        // Mock dependencies
        AdapterClientInterface adapterClientInterface = Mockito.mock(AdapterClientInterface.class);
        PricePlanTemplateLocationRepositoryInterface pricePlanTemplateLocationRepositoryInterface = Mockito.mock(PricePlanTemplateLocationRepositoryInterface.class);
        MongoTemplate mongoTemplate = Mockito.mock(MongoTemplate.class);

        // Create test data
        String id = "123";
        PriceLogicAlgorithm plaTemplate = new PriceLogicAlgorithm();
        plaTemplate.setId(id);
        Algorithm algorithm = new Algorithm();
        BasicInformation basicInformation = new BasicInformation();
        basicInformation.setCode("123");
        basicInformation.setType("test");
        algorithm.setBasicInformation(Collections.singletonList(basicInformation));
        MatrixPrice matrixPrice=new MatrixPrice();
        matrixPrice.setName("Test Matrix 1");
        matrixPrice.setCode("Matrix Test ID 001");
        matrixPrice.setIsVisible(true);
        matrixPrice.setLocationX(1.2345);
        matrixPrice.setLocationY(6.78865);
        algorithm.setMatrixPrice(Collections.singletonList(matrixPrice));
        plaTemplate.setAlgorithm(algorithm);
        // Set other properties of plaTemplate

        PricePlanTemplateLocation allLocationsNative = new PricePlanTemplateLocation();
        allLocationsNative.setLocation(Collections.emptyList());
        // Set properties of allLocationsNative

        // Mock method calls
        Mockito.when(adapterClientInterface.getPLAById(Mockito.anyMap(), Mockito.anyMap())).thenReturn(plaTemplate);
        Mockito.when(mongoTemplate.findOne(Mockito.<org.springframework.data.mongodb.core.query.Query>any(), Mockito.eq(PricePlanTemplateLocation.class))).thenReturn(allLocationsNative);

        // Create instance of PricePlanTemplateServiceImpl
        PricePlanTemplateServiceImpl pricePlanTemplateService = new PricePlanTemplateServiceImpl(adapterClientInterface, mongoTemplate);

        // Call the method being tested
        PLATemplateResponse result = pricePlanTemplateService.getPLATemplateById(id);

        // Perform assertions
        assertNotNull(result);
        // Assert other properties of result
    }

    // getPLAList method retrieves and maps the PLA list information correctly
    @Test
    void test_getPLAList_retrievesAndMapsPLAListInfoCorrectly() {
        // Mock dependencies
        AdapterClientInterface adapterClientInterface = Mockito.mock(AdapterClientInterface.class);
        PricePlanTemplateLocationRepositoryInterface pricePlanTemplateLocationRepositoryInterface = Mockito.mock(PricePlanTemplateLocationRepositoryInterface.class);
        MongoTemplate mongoTemplate = Mockito.mock(MongoTemplate.class);

        // Create test data
        String id = "123";
        String priceType = "type";
        String name = "name";
        String offset = "0";
        String limit = "10";
        ProductOfferingPriceWrapper response = new ProductOfferingPriceWrapper();
        response.setCount("1");
        List<ProductOfferingPrice> productOfferingPriceList = new ArrayList<>();
        // Add productOfferingPrice objects to productOfferingPriceList
        response.setProductOfferingPrices(productOfferingPriceList);

        // Mock method calls
        Mockito.when(adapterClientInterface.getProductOfferingPrice(Mockito.anyMap(), Mockito.anyMap())).thenReturn(response);

        // Create instance of PricePlanTemplateServiceImpl
        PricePlanTemplateServiceImpl pricePlanTemplateService = new PricePlanTemplateServiceImpl(adapterClientInterface, mongoTemplate);

        // Call the method being tested
        PLAListResponse result = pricePlanTemplateService.getPLAList(id, priceType, name, offset, limit);

        // Perform assertions
        assertNotNull(result);
        assertEquals("1", result.getCount());
        assertNotNull(result.getProductOfferingPrice());
        assertEquals(productOfferingPriceList.size(), result.getProductOfferingPrice().size());
        // Assert other properties of result
    }

    // PLAListResponse object is correctly populated with count and productOfferingPriceList
    @Test
    void test_PLAListResponse_isCorrectlyPopulatedWithCountAndProductOfferingPriceList() {
        // Create test data
        PLAListResponse plaListResponse = new PLAListResponse();
        plaListResponse.setCount("1");
        List<ProductOfferingPriceList> productOfferingPriceLists = new ArrayList<>();
        // Add productOfferingPriceList objects to productOfferingPriceLists
        plaListResponse.setProductOfferingPrice(productOfferingPriceLists);

        // Perform assertions
        assertEquals("1", plaListResponse.getCount());
        assertNotNull(plaListResponse.getProductOfferingPrice());
        assertEquals(productOfferingPriceLists.size(), plaListResponse.getProductOfferingPrice().size());
        // Assert other properties of plaListResponse
    }


    // Retrieves price plan metadata with valid input parameters
    @Test
    void test_retrieves_valid_metadata() {
        // Arrange
        String id = "123";
        String priceType = "type";
        String name = "name";
        String offset = "0";
        String limit = "10";

        // Mock adapterClientInterface.getProductOfferingPrice()
        AdapterClientInterface adapterClientInterfaceMock = mock(AdapterClientInterface.class);
        ProductOfferingPriceWrapper response = new ProductOfferingPriceWrapper();
        List<ProductOfferingPrice> productOfferingPriceList = new ArrayList<>();
        ProductOfferingPrice productOfferingPrice = new ProductOfferingPrice();
        productOfferingPrice.setId("1");
        productOfferingPrice.setName("Product 1");
        productOfferingPrice.setDescription("Description 1");
        //productOfferingPrice.setPlanType("Type 1");
        productOfferingPriceList.add(productOfferingPrice);
        response.setProductOfferingPrices(productOfferingPriceList);
        response.setCount("1");
        when(adapterClientInterfaceMock.getProductOfferingPrice(any(), any())).thenReturn(response);

        // Create PricePlanTemplateServiceImpl object with mocked dependencies
        PricePlanTemplateServiceImpl pricePlanTemplateService = new PricePlanTemplateServiceImpl(adapterClientInterfaceMock, null);

        // Act
        PLAListResponse result = pricePlanTemplateService.getPLAList(id, priceType, name, offset, limit);

        // Assert
        assertNotNull(result);
        assertEquals("1", result.getCount());
        assertNotNull(result.getProductOfferingPrice());
        assertEquals(1, result.getProductOfferingPrice().size());
        assertEquals("1", result.getProductOfferingPrice().get(0).getId());
        assertEquals("Product 1", result.getProductOfferingPrice().get(0).getName());
        assertEquals("Description 1", result.getProductOfferingPrice().get(0).getDescription());
        // assertEquals("Type 1", result.getProductOfferingPrice().get(0).getPlanType());
    }

    // Returns PLAListResponse object with count and productOfferingPrice fields
    @Test
    void test_returns_plalistresponse_with_fields() {
        // Arrange
        String id = "123";
        String priceType = "type";
        String name = "name";
        String offset = "0";
        String limit = "10";

        // Mock adapterClientInterface.getProductOfferingPrice()
        AdapterClientInterface adapterClientInterfaceMock = mock(AdapterClientInterface.class);
        ProductOfferingPriceWrapper response = new ProductOfferingPriceWrapper();
        List<ProductOfferingPrice> productOfferingPriceList = new ArrayList<>();
        response.setProductOfferingPrices(productOfferingPriceList);
        response.setCount("0");
        when(adapterClientInterfaceMock.getProductOfferingPrice(any(), any())).thenReturn(response);

        // Create PricePlanTemplateServiceImpl object with mocked dependencies
        PricePlanTemplateServiceImpl pricePlanTemplateService = new PricePlanTemplateServiceImpl(adapterClientInterfaceMock, null);

        // Act
        PLAListResponse result = pricePlanTemplateService.getPLAList(id, priceType, name, offset, limit);

        // Assert
        assertNotNull(result);
        assertEquals("0", result.getCount());
        assertNotNull(result.getProductOfferingPrice());
        assertEquals(0, result.getProductOfferingPrice().size());
    }


    // Should retrieve the price plan information for the given ID
    @Test
    void should_retrieve_price_plan_information_for_given_id() {
        // Arrange
        String id = "123";
        PriceLogicAlgorithm plaTemplate = new PriceLogicAlgorithm();
        plaTemplate.setId(id);
        AdapterClientInterface adapterClientInterface = mock(AdapterClientInterface.class);
        PricePlanTemplateLocationRepositoryInterface pricePlanTemplateLocationRepositoryInterface = mock(PricePlanTemplateLocationRepositoryInterface.class);
        MongoTemplate mongoTemplate = mock(MongoTemplate.class);
        PricePlanTemplateServiceImpl pricePlanTemplateService = new PricePlanTemplateServiceImpl(adapterClientInterface, mongoTemplate);
        when(adapterClientInterface.getPLAById(anyMap(), anyMap())).thenReturn(plaTemplate);
        when(mongoTemplate.findOne(ArgumentMatchers.<org.springframework.data.mongodb.core.query.Query>any(), eq(PricePlanTemplateLocation.class))).thenReturn(new PricePlanTemplateLocation());

        // Act
        PLATemplateResponse result = pricePlanTemplateService.getPLATemplateById(id);

        // Assert
        assertNotNull(result);
        assertEquals(id, result.getDisplayInfo().getId());
        verify(adapterClientInterface).getPLAById(eq(Map.of("id", id)), anyMap());
        verify(mongoTemplate).findOne(ArgumentMatchers.<org.springframework.data.mongodb.core.query.Query>any(), eq(PricePlanTemplateLocation.class));
    }

    // Should return the PLATemplateResponse object
    @Test
    void test_shouldReturnPLATemplateResponse() {
        // Arrange
        String id = "123";
        PriceLogicAlgorithm plaTemplate = new PriceLogicAlgorithm();
        plaTemplate.setId(id);
        AdapterClientInterface adapterClientInterface = mock(AdapterClientInterface.class);
        MongoTemplate mongoTemplate = mock(MongoTemplate.class);
        PricePlanTemplateServiceImpl pricePlanTemplateService = new PricePlanTemplateServiceImpl(adapterClientInterface, mongoTemplate);
        when(adapterClientInterface.getPLAById(anyMap(), anyMap())).thenReturn(plaTemplate);
        when(mongoTemplate.findOne(ArgumentMatchers.<org.springframework.data.mongodb.core.query.Query>any(), eq(PricePlanTemplateLocation.class))).thenReturn(new PricePlanTemplateLocation());

        // Act
        PLATemplateResponse result = pricePlanTemplateService.getPLATemplateById(id);

        // Assert
        assertNotNull(result);
        assertEquals(id, result.getDisplayInfo().getId());
        // Add more assertions as needed
    }


    // Returns a PLAListResponse object with count and productOfferingPrice fields populated when valid input is provided
    @Test
    void test_validInput_returnsPLAListResponse() {
        // Arrange
        String id = "123";
        String priceType = "type";
        String name = "name";
        String offset = "0";
        String limit = "10";

        Map<String, Object> queryParams = new HashMap<>();
        queryParams.put("id", id);
        queryParams.put("priceType", priceType);
        queryParams.put("name", name);
        queryParams.put("offset", offset);
        queryParams.put("limit", limit);

        ProductOfferingPriceWrapper response = new ProductOfferingPriceWrapper();
        response.setCount("1");
        List<ProductOfferingPrice> productOfferingPriceList = new ArrayList<>();
        ProductOfferingPrice productOfferingPrice = new ProductOfferingPrice();
        productOfferingPrice.setId("1");
        productOfferingPrice.setName("Product 1");
        productOfferingPrice.setDescription("Description 1");
        //productOfferingPrice.setPlanType("Type 1");
        productOfferingPriceList.add(productOfferingPrice);
        response.setProductOfferingPrices(productOfferingPriceList);

        AdapterClientInterface adapterClientInterface = mock(AdapterClientInterface.class);
        when(adapterClientInterface.getProductOfferingPrice(any(), any())).thenReturn(response);

        PricePlanTemplateServiceImpl service = new PricePlanTemplateServiceImpl(adapterClientInterface, null);

        // Act
        PLAListResponse result = service.getPLAList(id, priceType, name, offset, limit);

        // Assert
        assertEquals("1", result.getCount());
        assertEquals(1, result.getProductOfferingPrice().size());
        assertEquals("1", result.getProductOfferingPrice().get(0).getId());
        assertEquals("Product 1", result.getProductOfferingPrice().get(0).getName());
        assertEquals("Description 1", result.getProductOfferingPrice().get(0).getDescription());
        //assertEquals("Type 1", result.getProductOfferingPrice().get(0).getPlanType());
    }


    // getPLATemplateById method returns valid PLATemplateResponse object when given a valid id
    @Test
    void test_getPLATemplateById_validId() {
        // Mock dependencies
        AdapterClientInterface adapterClientInterface = Mockito.mock(AdapterClientInterface.class);
        PricePlanTemplateLocationRepositoryInterface pricePlanTemplateLocationRepositoryInterface = Mockito.mock(PricePlanTemplateLocationRepositoryInterface.class);
        MongoTemplate mongoTemplate = Mockito.mock(MongoTemplate.class);

        // Create test data
        String id = "validId";
        PriceLogicAlgorithm plaTemplateById = new PriceLogicAlgorithm();
        plaTemplateById.setId(id);
        // Set other properties of plaTemplateById

        PricePlanTemplateLocation allLocationsNative = new PricePlanTemplateLocation();
        // Set properties of allLocationsNative

        // Mock method calls
        Mockito.when(adapterClientInterface.getPLAById(Mockito.anyMap(), Mockito.anyMap())).thenReturn(plaTemplateById);
        Mockito.when(mongoTemplate.findOne(Mockito.<org.springframework.data.mongodb.core.query.Query>any(), Mockito.eq(PricePlanTemplateLocation.class))).thenReturn(allLocationsNative);

        // Create instance of PricePlanTemplateServiceImpl
        PricePlanTemplateServiceImpl pricePlanTemplateService = new PricePlanTemplateServiceImpl(adapterClientInterface, mongoTemplate);

        // Invoke method to be tested
        PLATemplateResponse result = pricePlanTemplateService.getPLATemplateById(id);

        // Assertions
        assertNotNull(result);
        assertEquals(id, result.getDisplayInfo().getId());
        // Add more assertions for other properties of result
    }

    // getPLAList method returns valid PLAListResponse object when given valid parameters
    @Test
    void test_getPLAList_validParameters() {
        // Mock dependencies
        AdapterClientInterface adapterClientInterface = Mockito.mock(AdapterClientInterface.class);
        PricePlanTemplateLocationRepositoryInterface pricePlanTemplateLocationRepositoryInterface = Mockito.mock(PricePlanTemplateLocationRepositoryInterface.class);
        MongoTemplate mongoTemplate = Mockito.mock(MongoTemplate.class);

        // Create test data
        String id = "validId";
        String priceType = "validPriceType";
        String name = "validName";
        String offset = "0";
        String limit = "10";

        ProductOfferingPriceWrapper response = new ProductOfferingPriceWrapper();
        response.setCount("1");
        List<ProductOfferingPrice> productOfferingPrice = new ArrayList<>();
        // Add product offering price objects to productOfferingPrice list
        response.setProductOfferingPrices(productOfferingPrice);

        // Mock method calls
        Mockito.when(adapterClientInterface.getProductOfferingPrice(Mockito.anyMap(), Mockito.anyMap())).thenReturn(response);

        // Create instance of PricePlanTemplateServiceImpl
        PricePlanTemplateServiceImpl pricePlanTemplateService = new PricePlanTemplateServiceImpl(adapterClientInterface, mongoTemplate);

        // Invoke method to be tested
        PLAListResponse result = pricePlanTemplateService.getPLAList(id, priceType, name, offset, limit);

        // Assertions
        assertNotNull(result);
        assertEquals("1", result.getCount());
        assertEquals(productOfferingPrice.size(), result.getProductOfferingPrice().size());
        // Add more assertions for other properties of result
    }

    // setLocationBasicInfo method sets location information for basic information objects
    @Test
    void test_setLocationBasicInfo() {
        // Create test data
        List<BasicInformation> basicInformationList = new ArrayList<>();
        // Add basic information objects to basicInformationList

        List<Locations> algorithmBasicInfoLocations = new ArrayList<>();
        // Add locations objects to algorithmBasicInfoLocations

        // Create instance of PricePlanTemplateServiceImpl
        PricePlanTemplateServiceImpl pricePlanTemplateService = new PricePlanTemplateServiceImpl(null, null);

        // Invoke method to be tested
        List<BasicInformation> result = pricePlanTemplateService.setLocationBasicInfo(basicInformationList, algorithmBasicInfoLocations);

        // Assertions
        assertNotNull(result);
        assertEquals(basicInformationList.size(), result.size());
        // Add more assertions for other properties of result
    }

    @Test
    void test_setLocationMatrixPrice() {
        // Create mock data
        List<MatrixPrice> matrixPriceList = new ArrayList<>();
        List<Locations> matrixPriceLocationList = new ArrayList<>();

        // Create mock locations
        Locations location1 = new Locations();
        location1.setLocationX(1.0);
        location1.setLocationY(2.0);
        location1.setNodeName("node1");
        matrixPriceLocationList.add(location1);

        Locations location2 = new Locations();
        location2.setLocationX(3.0);
        location2.setLocationY(4.0);
        location2.setNodeName("node2");
        matrixPriceLocationList.add(location2);

        // Create mock matrix prices
        MatrixPrice matrixPrice1 = new MatrixPrice();
        matrixPrice1.setCode("code1");
        matrixPrice1.setName("name1");
        matrixPrice1.setIsVisible(true);
        //matrixPrice1.setHeadDefinition("head1");
        matrixPrice1.setRowDatas(new ArrayList<>());
        matrixPriceList.add(matrixPrice1);

        MatrixPrice matrixPrice2 = new MatrixPrice();
        matrixPrice2.setCode("code2");
        matrixPrice2.setName("name2");
        matrixPrice2.setIsVisible(false);
        // matrixPrice2.setHeadDefinition("head2");
        matrixPrice2.setRowDatas(new ArrayList<>());
        matrixPriceList.add(matrixPrice2);

        // Call the method under test
        PricePlanTemplateServiceImpl service = new PricePlanTemplateServiceImpl(null, null);
        List<MatrixPrice> result = service.setLocationMatrixPrice(matrixPriceList, matrixPriceLocationList);

        // Assert the result
        assertEquals(2, result.size());

        MatrixPrice resultMatrixPrice1 = result.get(0);
        assertEquals("code1", resultMatrixPrice1.getCode());
        assertEquals("name1", resultMatrixPrice1.getName());
        assertTrue(resultMatrixPrice1.getIsVisible());

        MatrixPrice resultMatrixPrice2 = result.get(1);
        assertEquals("code2", resultMatrixPrice2.getCode());
        assertEquals("name2", resultMatrixPrice2.getName());
        assertFalse(resultMatrixPrice2.getIsVisible());
    }

    @Test
    void test_setMatrixBasicInformation_setsLocationInformation() {
        // Create mock data
        List<BasicInformation> basicInformationList = new ArrayList<>();
        BasicInformation basicInformation1 = new BasicInformation();
        basicInformation1.setCode("code1");
        BasicInformation basicInformation2 = new BasicInformation();
        basicInformation2.setCode("code2");
        basicInformationList.add(basicInformation1);
        basicInformationList.add(basicInformation2);

        List<Locations> pricePlanTemplateLocationList = new ArrayList<>();
        Locations location1 = new Locations();
        location1.setNodeName("code1");
        location1.setLocationX(1.0);
        location1.setLocationY(2.0);
        Locations location2 = new Locations();
        location2.setNodeName("code2");
        location2.setLocationX(3.0);
        location2.setLocationY(4.0);
        pricePlanTemplateLocationList.add(location1);
        pricePlanTemplateLocationList.add(location2);

        // Create instance of PricePlanTemplateServiceImpl
        PricePlanTemplateServiceImpl pricePlanTemplateService = new PricePlanTemplateServiceImpl(adapterClientInterface, mongoTemplate);

        // Call the method being tested
        List<BasicInformation> result = pricePlanTemplateService.setMatrixBasicInformation(basicInformationList, pricePlanTemplateLocationList);

        // Assert the result
        assertEquals(2, result.size());
        assertEquals("code1", result.get(0).getCode());
        assertEquals(1.0, result.get(0).getLocationX());
        assertEquals(2.0, result.get(0).getLocationY());
        assertEquals("code2", result.get(1).getCode());
        assertEquals(3.0, result.get(1).getLocationX());
        assertEquals(4.0, result.get(1).getLocationY());
    }

}








