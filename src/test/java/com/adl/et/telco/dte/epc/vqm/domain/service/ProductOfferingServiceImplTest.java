package com.adl.et.telco.dte.epc.vqm.domain.service;

import com.adl.et.telco.dte.epc.vqm.application.constant.AppConstants;
import com.adl.et.telco.dte.epc.vqm.application.transport.response.RelatedPartyWrapper;
import com.adl.et.telco.dte.epc.vqm.domain.boundary.AdapterClientInterface;
import com.adl.et.telco.dte.epc.vqm.domain.boundary.AsyncAdaptorInterface;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.*;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.life_cycle_managment.ChangeHistoryDto;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.life_cycle_managment.ChangeHistoryResponse;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.life_cycle_managment.StatusHistoryProductOffering;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.po.ProductOfferingInfoByIdResponse;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.productoffering.ProductOfferingInfo;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.relatedParty.RelatedParty;
import com.adl.et.telco.dte.epc.vqm.domain.util.OfferingMappingUtils;
import com.adl.et.telco.dte.epc.vqm.external.repository.LocationRepositoryInterface;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Query;

import java.lang.reflect.Method;
import java.net.URLDecoder;
import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.stream.Stream;

import static com.adl.et.telco.dte.epc.vqm.application.constant.AppConstants.ID;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;



class ProductOfferingServiceImplTest {


    @Mock
    private  AdapterClientInterface adapterClientInterface;

    @InjectMocks
    private ProductOfferingServiceImpl productOfferingService;

    @Mock
    private MongoTemplate mongoTemplate;

    @Mock
    private LocationRepositoryInterface locationRepositoryInterface;

    @Mock
    private AsyncAdaptorInterface asyncAdaptorInterface;

    @Mock
    private OfferingMappingUtils offeringMappingUtils;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.initMocks(this);

    }


    @Test
    void testGetProductOfferingList() {

        ProductOfferingDtoWrapper mockProductOfferingsDto = new ProductOfferingDtoWrapper();
        List<ProductOfferingsDto> mockProductOfferingDtoList = new ArrayList<>();

        mockProductOfferingDtoList.add(createMockProductOfferingDto("123", "Product 1", "Description 1", "1.0", "ACTIVE", true));
        mockProductOfferingDtoList.add(createMockProductOfferingDto("456", "Product 2", "Description 2", "2.0", "INACTIVE", false));
        mockProductOfferingsDto.setProductOfferingList(mockProductOfferingDtoList);
        mockProductOfferingsDto.setTotalCount("2");
        mockProductOfferingsDto.setResultCount("3");


        String offset = "0";
        String limit = "10";
        String offeringId = "123";
        String offeringName = "Product";
        String lifecycleStatus = "lifeCycle";



        when(adapterClientInterface.getProductOfferingsDto(Mockito.any(),Mockito.any()))
                .thenReturn(mockProductOfferingsDto);


        ProductOfferingWrapper result = productOfferingService.getProductOfferingList(offset, limit, offeringId, offeringName, lifecycleStatus);


        assertEquals(2, result.getProductOfferings().size());
        assertEquals(2, result.getCount());
    }

    private ProductOfferingsDto createMockProductOfferingDto(String id, String name, String description, String version, String lifecycleStatus, boolean isBundle) {
        ProductOfferingsDto dto = new ProductOfferingsDto();
        dto.setId(id);
        dto.setName(name);
        dto.setDescription(description);
        dto.setVersion(version);
        dto.setLifecycleStatus(lifecycleStatus);
        dto.setIsBundle(isBundle);
        return dto;
    }
    @Test
    void testGetChangeHistoryResponseByOfferingId() {

        String offeringId = "1000470";

        // Create a sample StatusHistoryProductOffering
        StatusHistoryProductOffering sampleOffering = new StatusHistoryProductOffering();
        sampleOffering.setOfferingId(offeringId);

        ChangeHistoryDto changeHistoryDto = new ChangeHistoryDto();
        changeHistoryDto.setUserName("user1");
        changeHistoryDto.setChangedStatus("New Status");
        changeHistoryDto.setOldStatus("Old Status");
        changeHistoryDto.setStatusReason("Reason");
        changeHistoryDto.setChangedDate(LocalDateTime.now());

        List<ChangeHistoryDto> changeHistoryList = new ArrayList<>();
        changeHistoryList.add(changeHistoryDto);

        sampleOffering.setChangeHistoryList(changeHistoryList);

         //Mock the mongoTemplate to return the sampleOffering when queried
        when(mongoTemplate.findOne(any(Query.class), eq(StatusHistoryProductOffering.class)))
                .thenReturn(sampleOffering);

        // Call the method to be tested
        ChangeHistoryResponse response = productOfferingService.getChangeHistoryResponseByOfferingId(offeringId);

        // Verify the results
        assertNotNull(response);
        assertEquals(changeHistoryList, response.getChangeHistory());


    }

    @Test
    void test_getProductOfferingList_returnsProductOfferingWrapperWithCountAndProductOfferingsFields() {
        // Mock adapterClientInterface.getProductOfferingsDto to return a non-null ProductOfferingDtoWrapper
        AdapterClientInterface adapterClientInterface = Mockito.mock(AdapterClientInterface.class);
        ProductOfferingDtoWrapper productOfferingsDto = new ProductOfferingDtoWrapper();
        productOfferingsDto.setTotalCount("1");
        productOfferingsDto.setResultCount("1");
        List<ProductOfferingsDto> productOfferingList = new ArrayList<>();
        ProductOfferingsDto productOfferingDto = new ProductOfferingsDto();
        productOfferingDto.setId("1");
        productOfferingDto.setDescription("Test Description");
        productOfferingDto.setName("Test Name");
        productOfferingDto.setVersion("1.0");
        productOfferingDto.setLifecycleStatus("Active");
        productOfferingList.add(productOfferingDto);
        productOfferingsDto.setProductOfferingList(productOfferingList);
        Mockito.when(adapterClientInterface.getProductOfferingsDto(Mockito.any(), Mockito.any())).thenReturn(productOfferingsDto);

        // Create an instance of ProductOfferingServiceImpl with the mocked dependencies
        ProductOfferingServiceImpl productOfferingService = new ProductOfferingServiceImpl(mongoTemplate, adapterClientInterface, asyncAdaptorInterface, locationRepositoryInterface, offeringMappingUtils);

        // Call the getProductOfferingList method
        ProductOfferingWrapper result = productOfferingService.getProductOfferingList("0", "10", null, null, null);

        // Assert that the result has the expected count and productOfferings fields
        assertEquals(1, result.getCount());
        assertEquals(1, result.getProductOfferings().size());
    }
    @Test
    void test_getQueryParams_returnsHashMapWithExpectedKeys() {
        // Arrange
        ProductOfferingServiceImpl productOfferingService = new ProductOfferingServiceImpl(null, null, null, null, null);
        String offset = "0";
        String limit = "10";
        String offeringId = "123";
        String offeringName = "Test Offering";
        String lifecycleStatus = "Active";
        String queryParam = "queryParams";


        // Act
        Map<String, Object> queryParams = productOfferingService.getQueryParams(offset, limit, offeringId, offeringName, lifecycleStatus,queryParam);

        // Assert
        assertTrue(queryParams.containsKey("fields"));
        assertTrue(queryParams.containsKey("offset"));
        assertTrue(queryParams.containsKey("limit"));
        assertTrue(queryParams.containsKey("offeringId"));
        assertTrue(queryParams.containsKey("offeringName"));
        assertTrue(queryParams.containsKey("lifecycleStatus"));
    }

    @Test
    void test_getProductOfferingById_returns_ProductOfferingInfoByIdResponse() throws ExecutionException, InterruptedException {
        // Create mock objects
        MongoTemplate mongoTemplateMock = Mockito.mock(MongoTemplate.class);
        AdapterClientInterface adapterClientInterfaceMock = Mockito.mock(AdapterClientInterface.class);
        AsyncAdaptorInterface asyncAdaptorInterfaceMock = Mockito.mock(AsyncAdaptorInterface.class);
        LocationRepositoryInterface locationRepositoryInterfaceMock = Mockito.mock(LocationRepositoryInterface.class);
        OfferingMappingUtils offeringMappingUtilsMock = Mockito.mock(OfferingMappingUtils.class);

        // Create instance of ProductOfferingServiceImpl with mock objects
        ProductOfferingServiceImpl productOfferingService = new ProductOfferingServiceImpl(mongoTemplateMock, adapterClientInterfaceMock, asyncAdaptorInterfaceMock, locationRepositoryInterfaceMock, offeringMappingUtilsMock);

        // Create mock objects for CompletableFuture
        CompletableFuture<Object> productOfferingFutureMock = Mockito.mock(CompletableFuture.class);
        CompletableFuture<Object> productTemplatesFutureMock = Mockito.mock(CompletableFuture.class);
        CompletableFuture<Object> locationsFutureMock = Mockito.mock(CompletableFuture.class);

        // Create mock objects for response objects
        ProductOfferingInfo productOfferingInfoMock = Mockito.mock(ProductOfferingInfo.class);
        List<ProductTemplatesDto> productTemplatesDtosMock = Mockito.mock(List.class);
        List<Location> locationsMock = Mockito.mock(List.class);

        // Set up mock behavior for CompletableFuture
        Mockito.when(asyncAdaptorInterfaceMock.supplyAll(Mockito.anyLong(), Mockito.any(), Mockito.any(), Mockito.any())).thenReturn(new CompletableFuture[]{productOfferingFutureMock, productTemplatesFutureMock, locationsFutureMock});
        when(adapterClientInterfaceMock.getProductOfferingById(Map.of(ID, "id"))).thenReturn(productOfferingInfoMock);
        when(adapterClientInterfaceMock.getProductTemplates(anyMap(), anyMap(), anyString())).thenReturn(productTemplatesDtosMock);
        when(locationRepositoryInterfaceMock.findAllLocationsNative(anyString())).thenReturn(locationsMock);
        // Set up mock behavior for CompletableFuture.get()
        Mockito.when(productOfferingFutureMock.get()).thenReturn(productOfferingInfoMock);
        Mockito.when(productTemplatesFutureMock.get()).thenReturn(productTemplatesDtosMock);
        Mockito.when(locationsFutureMock.get()).thenReturn(locationsMock);

        // Set up mock behavior for productTemplatesDtos
        Mockito.when(productTemplatesDtosMock.stream()).thenReturn(Stream.of(Mockito.mock(ProductTemplatesDto.class)));

        // Set up mock behavior for offeringMappingUtils
        Mockito.when(offeringMappingUtilsMock.createProductOfferingById(Mockito.any(), Mockito.any(), Mockito.any(), Mockito.any(), Mockito.any())).thenReturn(Mockito.mock(ProductOfferingInfoByIdResponse.class));
        callPrivateMethod(productOfferingService, "mainCanvasMetaDataQueryParams", "Test String", "Test ID 1");
        // Call the method under test
        ProductOfferingInfoByIdResponse result = productOfferingService.getProductOfferingById("id", "specId");

        // Assert the result
        assertNotNull(result);
        // Add more assertions as needed
    }
    @Test
    void testSneakyThrows() throws Exception {
        MongoTemplate mongoTemplateMock = Mockito.mock(MongoTemplate.class);
        AdapterClientInterface adapterClientInterfaceMock = Mockito.mock(AdapterClientInterface.class);
        AsyncAdaptorInterface asyncAdaptorInterfaceMock = Mockito.mock(AsyncAdaptorInterface.class);
        LocationRepositoryInterface locationRepositoryInterfaceMock = Mockito.mock(LocationRepositoryInterface.class);
        OfferingMappingUtils offeringMappingUtilsMock = Mockito.mock(OfferingMappingUtils.class);

        // Create instance of ProductOfferingServiceImpl with mock objects
        Map<String, Object> getQueryParams =mock(Map.class);
        when(adapterClientInterface.getProductOfferingsDto(Mockito.any(), Mockito.any())).thenThrow(new RuntimeException());
        //when(getQueryParams.put(anyString(), anyString())).thenThrow(new RuntimeException());
        when(asyncAdaptorInterfaceMock.supplyAll(Mockito.anyLong(), Mockito.any(), Mockito.any(), Mockito.any())).thenThrow(new RuntimeException());
        assertThrows(Exception.class, () -> productOfferingService.getProductOfferingList("offset", "limit","name","offeringname","active"));
     // assertThrows(Exception.class, () -> productOfferingService.getQueryParams(null, null,null,null,null,null));
        assertThrows(Exception.class, () -> productOfferingService.getProductOfferingById(anyString(),anyString()));
    }
    Object callPrivateMethod(Object targetObject, String methodName, String fields, String specId) {
        try {
            Method method = targetObject.getClass().getDeclaredMethod(methodName, String.class, String.class);
            method.setAccessible(true);
            return method.invoke(targetObject, fields, specId);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return null;
    }


}