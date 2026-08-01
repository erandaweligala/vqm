package com.adl.et.telco.dte.epc.vqm.domain.service;

import com.adl.et.telco.dte.epc.vqm.application.constant.AppConstants;
import com.adl.et.telco.dte.epc.vqm.application.transport.response.AttachOfferingResponse;
import com.adl.et.telco.dte.epc.vqm.domain.boundary.AdapterClientInterface;
import com.adl.et.telco.dte.epc.vqm.domain.boundary.AsyncAdaptorInterface;
import com.adl.et.telco.dte.epc.vqm.domain.boundary.ProductOfferingPriceService;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.*;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.productofferingprice.PricePlanInfoPlanName;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.productofferingprice.PricePlanInfoPlanNameWrapper;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.productofferingprice.PricePlanInfoResponseWrapper;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.productofferingprice.PricingLogicAlgorithm;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;
import org.springframework.test.util.ReflectionTestUtils;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class ProductOfferingPriceServiceImplTest {
    @Mock
    private AsyncAdaptorInterface asyncAdaptorInterface;
    @Mock
    private AdapterClientInterface adapterClientInterface;
    @Mock
    private ProductOfferingPriceService productOfferingPriceService;
    @Mock
    private PriceLogicAlgorithm priceLogicAlgorithm;
    @Mock
    private Algorithm algorithm;
    @InjectMocks
    private ProductOfferingPriceServiceImpl productOfferingPriceServiceImpl;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.initMocks(this);
        productOfferingPriceServiceImpl=new ProductOfferingPriceServiceImpl(adapterClientInterface);
        ReflectionTestUtils.setField(productOfferingPriceServiceImpl, "getPricePlanByPlanNameFields", "id,href,description,name,priceType,pricingLogicAlgorithm");
        ReflectionTestUtils.setField(productOfferingPriceServiceImpl, "getAttachOfferingListFields", "id,href,description,name,priceType,pricingLogicAlgorithm");
    }

    @Test
    void getPLAById() {
        String id = "123";
        String tenantId = "456";

        ArrayList<BasicInformation> basicInfoList = new ArrayList<>();
        BasicInformation basicInformation = new BasicInformation();
        basicInfoList.add(basicInformation);

        ArrayList<MatrixPrice> matrixPriceList = new ArrayList<>();
        MatrixPrice matrixPrice = new MatrixPrice();
        matrixPriceList.add(matrixPrice);

        when(adapterClientInterface.getPLAById(any(), any())).thenReturn(priceLogicAlgorithm);
        when(priceLogicAlgorithm.getId()).thenReturn("123");
        when(priceLogicAlgorithm.getAlgorithm()).thenReturn(algorithm);
        when(algorithm.getBasicInformation()).thenReturn(basicInfoList);
        when(algorithm.getMatrixPrice()).thenReturn(matrixPriceList);

        PricePlanInfo pricePlanInfo = productOfferingPriceServiceImpl.getPLAById(id);

        verify(adapterClientInterface, times(1)).getPLAById(any(), any());
    }

    @Test
    void searchPricePlanClient() {
        String offset = "0";
        String limit = "10";
        String planName1 = "Test Plan";
        String planId = "123";
        String planType = "Type";

        String href = "href";
        String description = "description";

        List<PricePlanInfoPlanName> pricePlanInfoPlanNames = new ArrayList<>();
        PricePlanInfoPlanName planName = new PricePlanInfoPlanName();
        planName.setId(planId);
        planName.setName(planName1);
        planName.setPriceType(planType);
        planName.setHref(href);
        planName.setDescription(description);


        ArrayList<PricingLogicAlgorithm> pricingLogicAlgoList = new ArrayList<>();
        PricingLogicAlgorithm pricingLogicAlgorithm1 = new PricingLogicAlgorithm("id", "href2", "name", "description2");
        pricingLogicAlgoList.add(pricingLogicAlgorithm1);

        planName.setPricingLogicAlgorithm(pricingLogicAlgoList);

        pricePlanInfoPlanNames.add(planName);

        PricePlanInfoPlanNameWrapper pricePlanInfoPlanNameWrapper = new PricePlanInfoPlanNameWrapper();
        pricePlanInfoPlanNameWrapper.setPricePlanInfoPlanName(pricePlanInfoPlanNames);
        pricePlanInfoPlanNameWrapper.setTotalCount("10");

        when(adapterClientInterface.searchPricePlan(any(), any())).thenReturn(pricePlanInfoPlanNameWrapper);
        PricePlanInfoResponseWrapper responseWrapper = productOfferingPriceServiceImpl.searchPricePlan(offset, limit, planName1, planId, planType);
        verify(adapterClientInterface, times(1)).searchPricePlan(any(), any());
    }


    @Test
    void test_retrieving_price_plan_info_by_id() {
        // Mock the AdapterClientInterface
        AdapterClientInterface adapterClientInterface = mock(AdapterClientInterface.class);

        // Create a ProductOfferingPriceServiceImpl object with the mocked AdapterClientInterface
        ProductOfferingPriceServiceImpl service = new ProductOfferingPriceServiceImpl(adapterClientInterface);

        // Create a PriceLogicAlgorithm object to be returned by the mocked AdapterClientInterface
        PriceLogicAlgorithm priceLogicAlgorithm = new PriceLogicAlgorithm();
        priceLogicAlgorithm.setId("1");
        priceLogicAlgorithm.setAlgoType("type");
        priceLogicAlgorithm.setAlgorithm(new Algorithm());

        // Mock the getPLAById method of the AdapterClientInterface to return the PriceLogicAlgorithm object
        Mockito.when(adapterClientInterface.getPLAById(Mockito.anyMap(), Mockito.anyMap())).thenReturn(priceLogicAlgorithm);

        // Call the getPLAById method of the ProductOfferingPriceServiceImpl and assert the returned PricePlanInfo object
        PricePlanInfo result = service.getPLAById("1");
        assertEquals("1", result.getId());
        assertEquals("type", result.getAlgoType());
    }

    @Test
    void test_retrieving_product_offering_price_info_by_id() {
        // Arrange
        String id = "123";
        AdapterClientInterface adapterClientInterface = mock(AdapterClientInterface.class);
        ProductOfferingPriceServiceImpl service = new ProductOfferingPriceServiceImpl(adapterClientInterface);
        ProductOfferingPriceInfo productOfferingPriceInfo = new ProductOfferingPriceInfo();
        productOfferingPriceInfo.setId(id);

        productOfferingPriceInfo.setPricingLogicAlgorithm(Collections.singletonList(new com.adl.et.telco.dte.epc.vqm.domain.entities.dto.PricingLogicAlgorithm()));
        when(adapterClientInterface.getProductOfferingPriceById(anyMap(), anyMap())).thenReturn(productOfferingPriceInfo);

        // Act
        PricePlanInformationResponse result = service.getProductOfferingPriceByIdResponse(id);

        // Assert
        assertEquals(id, result.getPricePlanInformation().getId());
        // Add more assertions for other properties of PricePlanInfoById
    }

    @Test
    void test_get_main_canvas_query_parameters() {
        // Mock AdapterClientInterface
        AdapterClientInterface adapterClientInterface = Mockito.mock(AdapterClientInterface.class);

        // Create instance of ProductOfferingPriceServiceImpl with mocked AdapterClientInterface
        ProductOfferingPriceServiceImpl service = new ProductOfferingPriceServiceImpl(adapterClientInterface);

        // Set up test data
        String offset = "0";
        String limit = "10";
        String id = "123";
        String fields = "field1,field2,field3";

        // Create expected query parameters
        Map<String, Object> expectedQueryParams = new HashMap<>();
        expectedQueryParams.put(AppConstants.FIELDS, fields);
        expectedQueryParams.put(AppConstants.OFFSET, offset);
        expectedQueryParams.put(AppConstants.LIMIT, limit);
        expectedQueryParams.put("id", id);

        // Call the method under test
        Map<String, Object> queryParams = service.attachOfferingMetaDataQueryParams(offset, limit, id, fields);

        // Assert the result
        assertEquals(expectedQueryParams, queryParams);
    }

    @Test
    void test_retrieves_price_plan_info_by_id() {
        // Mock AdapterClientInterface
        AdapterClientInterface adapterClientInterface = Mockito.mock(AdapterClientInterface.class);

        // Create instance of ProductOfferingPriceServiceImpl with mocked AdapterClientInterface
        ProductOfferingPriceServiceImpl service = new ProductOfferingPriceServiceImpl(adapterClientInterface);

        // Create mock PriceLogicAlgorithm object
        PriceLogicAlgorithm priceLogicAlgorithm = new PriceLogicAlgorithm();
        priceLogicAlgorithm.setId("123");
        priceLogicAlgorithm.setAlgoType("type");
        Algorithm algorithm = new Algorithm();
        BasicInformation basicInfo = new BasicInformation();
        MatrixPrice matrixPrice = new MatrixPrice();
        algorithm.setBasicInformation(Arrays.asList(basicInfo));
        algorithm.setMatrixPrice(Arrays.asList(matrixPrice));
        priceLogicAlgorithm.setAlgorithm(algorithm);

        // Mock adapterClientInterface.getPLAById() method to return the mock PriceLogicAlgorithm object
        Mockito.when(adapterClientInterface.getPLAById(Mockito.anyMap(), Mockito.anyMap())).thenReturn(priceLogicAlgorithm);

        // Call the method under test
        PricePlanInfo result = service.getPLAById("123");

        // Assert the result
        assertEquals("123", result.getId());
        assertEquals("type", result.getAlgoType());
        assertEquals(Arrays.asList(basicInfo), result.getBasicInfo());
        assertEquals(Arrays.asList(matrixPrice), result.getMatrixPrice());
    }


    @Test
    void test_get_all_main_canvas_query_parameters() {
        // Mock the AdapterClientInterface
        AdapterClientInterface adapterClientInterface = Mockito.mock(AdapterClientInterface.class);

        // Create a ProductOfferingPriceServiceImpl object with the mocked AdapterClientInterface
        ProductOfferingPriceServiceImpl service = new ProductOfferingPriceServiceImpl(adapterClientInterface);

        // Set up the expected query parameters
        String offset = "0";
        String limit = "10";
        String id = "123";
        String fields = "field1,field2,field3";

        // Create a map to hold the expected query parameters
        Map<String, Object> expectedQueryParams = new HashMap<>();
        expectedQueryParams.put(AppConstants.FIELDS, fields);
        expectedQueryParams.put(AppConstants.OFFSET, offset);
        expectedQueryParams.put(AppConstants.LIMIT, limit);
        expectedQueryParams.put("id", id);

        // Call the attachOfferingMetaDataQueryParams method of the ProductOfferingPriceServiceImpl class
        Map<String, Object> result = service.attachOfferingMetaDataQueryParams(offset, limit, id, fields);

        // Assert that the returned query parameters match the expected query parameters
        assertEquals(expectedQueryParams, result);
    }

    @Test
    void test_set_price_plan_info_id() {
        // Mock the AdapterClientInterface
        AdapterClientInterface adapterClientInterface = Mockito.mock(AdapterClientInterface.class);

        // Create a ProductOfferingPriceServiceImpl object with the mocked AdapterClientInterface
        ProductOfferingPriceServiceImpl service = new ProductOfferingPriceServiceImpl(adapterClientInterface);

        // Create a ProductOfferingPriceInfo object to be returned by the mocked AdapterClientInterface
        ProductOfferingPriceInfo productOfferingPriceInfo = new ProductOfferingPriceInfo();
        productOfferingPriceInfo.setId("123");
        productOfferingPriceInfo.setName("Test Price Plan");
        productOfferingPriceInfo.setType("Type");
        productOfferingPriceInfo.setDescription("Test Description");
        productOfferingPriceInfo.setVersion("1.0");
        //productOfferingPriceInfo.setValidFor("2022-01-01");

        // Mock the getProductOfferingPriceById method of the AdapterClientInterface to return the ProductOfferingPriceInfo object
        Mockito.when(adapterClientInterface.getProductOfferingPriceById(Mockito.anyMap(), Mockito.anyMap())).thenReturn(productOfferingPriceInfo);

        // Call the getProductOfferingPriceByIdResponse method of the ProductOfferingPriceServiceImpl class
        PricePlanInformationResponse result = service.getProductOfferingPriceByIdResponse("123");

        // Assert that the returned PricePlanInformationResponse object has the correct values
        assertEquals("123", result.getPricePlanInformation().getId());
        assertEquals("Test Price Plan", result.getPricePlanInformation().getName());
//        assertEquals("Type", result.getPricePlanInformation().getAlgoType());
//        assertEquals("Test Description", result.getPricePlanInformation().getDescription());
//        assertEquals("1.0", result.getPricePlanInformation().getVersion());
        //assertEquals("2022-01-01", result.getPricePlanInformation().getValidFor());
    }

    @Test
    void test_retrieve_price_plan_info_by_id() {
        // Mock the AdapterClientInterface
        AdapterClientInterface adapterClientInterface = Mockito.mock(AdapterClientInterface.class);

        // Create a ProductOfferingPriceServiceImpl object with the mocked AdapterClientInterface
        ProductOfferingPriceServiceImpl service = new ProductOfferingPriceServiceImpl(adapterClientInterface);

        // Create a PriceLogicAlgorithm object to be returned by the mocked AdapterClientInterface
        PriceLogicAlgorithm priceLogicAlgorithm = new PriceLogicAlgorithm();
        priceLogicAlgorithm.setId("123");
        priceLogicAlgorithm.setAlgoType("type");
        Algorithm algorithm = new Algorithm();
        BasicInformation basicInfo = new BasicInformation();
        MatrixPrice matrixPrice = new MatrixPrice();
        algorithm.setBasicInformation(Arrays.asList(basicInfo));
        algorithm.setMatrixPrice(Arrays.asList(matrixPrice));
        priceLogicAlgorithm.setAlgorithm(algorithm);

        // Mock the getPLAById method of the AdapterClientInterface to return the PriceLogicAlgorithm object
        Mockito.when(adapterClientInterface.getPLAById(Mockito.anyMap(), Mockito.anyMap())).thenReturn(priceLogicAlgorithm);

        // Call the getPLAById method of the ProductOfferingPriceServiceImpl class
        PricePlanInfo result = service.getPLAById("123");

        // Assert that the returned PricePlanInfo object has the correct values
        assertEquals("123", result.getId());
        assertEquals("type", result.getAlgoType());
        assertEquals(Arrays.asList(basicInfo), result.getBasicInfo());
        assertEquals(Arrays.asList(matrixPrice), result.getMatrixPrice());
    }

    @Test
    void test_attach_offering_list_dto_is_null() {
        // Create mock AdapterClientInterface
        AdapterClientInterface adapterClientInterface = Mockito.mock(AdapterClientInterface.class);

        // Create instance of ProductOfferingPriceServiceImpl with the mock AdapterClientInterface
        ProductOfferingPriceServiceImpl service = new ProductOfferingPriceServiceImpl(adapterClientInterface);

        // Mock the behavior of adapterClientInterface.getAttachOfferingListDto()
        Mockito.when(adapterClientInterface.getAttachOfferingListDto(Mockito.anyMap(), Mockito.anyMap())).thenReturn(null);

        // Call the method under test
        List<AttachOfferingResponse> result = service.getAttachOfferingListById("1", "10", "123");

        // Assert the result
        assertNotNull(result);
        assertTrue(result.isEmpty());
    }


    @Test
    void getAttachOfferingListById() {
      //  ProductOfferingPriceServiceImpl service = new ProductOfferingPriceServiceImpl(adapterClientInterface);
        List<AttachOfferingList> attachOfferingListDto=new ArrayList<>();
        String id="Test ID 001";
        AttachOfferingList attachOfferingList=new AttachOfferingList();
        attachOfferingList.setId("Test ID 1");
        attachOfferingList.setHref("https://idte.axiatadigitallabs.com/");
        attachOfferingList.setName("Test Offering 1");
        attachOfferingList.setDescription("This is test object only");
        List<ProductOfferingPrice> productOfferingPrice=new ArrayList<>();
        ProductOfferingPrice productOfferingPrice1=new ProductOfferingPrice();
        productOfferingPrice1.setId(id);
        productOfferingPrice1.setName("Test Product 01");
        productOfferingPrice1.setHref("https://idte.axiatadigitallabs.com/");
        productOfferingPrice1.setPriceType("Test Price Cap");
        productOfferingPrice1.setDescription("This is test object");
        productOfferingPrice.add(productOfferingPrice1);
        ProductOfferingPrice productOfferingPrice2 =new ProductOfferingPrice();
        productOfferingPrice2.setId(id);
        productOfferingPrice2.setName("Test Product 02");
        productOfferingPrice2.setHref("https://idte.axiatadigitallabs.com/");
        productOfferingPrice2.setPriceType("Test Price Cap");
        productOfferingPrice2.setDescription("This is test object");
        productOfferingPrice.add(productOfferingPrice2);
        attachOfferingList.setProductOfferingPrice(productOfferingPrice);
        attachOfferingListDto.add(attachOfferingList);
        AttachOfferingList attachOfferingList2 =new AttachOfferingList();
        attachOfferingList2.setId("Test ID 2");
        attachOfferingList2.setHref("https://idte.axiatadigitallabs.com/");
        attachOfferingList2.setName("Test Offering 2");
        attachOfferingList2.setDescription("This is test object only");
        attachOfferingList2.setProductOfferingPrice(productOfferingPrice);
        attachOfferingListDto.add(attachOfferingList2);
        Mockito.when(adapterClientInterface.getAttachOfferingListDto(Mockito.anyMap(), Mockito.anyMap())).thenReturn(attachOfferingListDto);
        List<AttachOfferingResponse> result = productOfferingPriceServiceImpl.getAttachOfferingListById("1", "10", id);
        // Assert the result
        assertNotNull(result);
        assertFalse(result.isEmpty());
    }
    @Test
    void testSneakyThrows() throws Exception {

        when(adapterClientInterface.getPLAById(anyMap(),anyMap())).thenThrow(new RuntimeException());
        when(adapterClientInterface.getAttachOfferingListDto(anyMap(),anyMap())).thenThrow(new RuntimeException());
        assertThrows(Exception.class, () ->  productOfferingPriceServiceImpl.getPLAById(anyString()));
        assertThrows(Exception.class, () ->  productOfferingPriceServiceImpl.getAttachOfferingListById(anyString(),anyString(),anyString()));
    }
}


