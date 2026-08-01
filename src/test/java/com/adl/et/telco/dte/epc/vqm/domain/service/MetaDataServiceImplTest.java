package com.adl.et.telco.dte.epc.vqm.domain.service;

import com.adl.et.telco.dte.epc.vqm.application.transport.response.RateTypeResponse;
import com.adl.et.telco.dte.epc.vqm.domain.boundary.AdapterClientInterface;
import com.adl.et.telco.dte.epc.vqm.domain.boundary.AsyncAdaptorInterface;
import com.adl.et.telco.dte.epc.vqm.domain.boundary.MetaDataService;
import com.adl.et.telco.dte.epc.vqm.domain.boundary.OfferAvailabilityMetaDataService;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.*;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.productoffering.ProductOfferingPrice;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.servicespecification.ServiceSpecification;
import com.adl.et.telco.dte.epc.vqm.domain.meta_data.WorkFlowEntity;
import com.adl.et.telco.dte.epc.vqm.domain.meta_data.WorkFlowEntityWrapper;
import com.adl.et.telco.dte.epc.vqm.external.impl.MetaDataMGtRepositoryImpl;
import com.adl.et.telco.dte.epc.vqm.external.impl.ResourceCandidateRepositoryImpl;
import com.adl.et.telco.dte.epc.vqm.external.repository.AlgoTypesRepositoryInterface;
import com.adl.et.telco.dte.epc.vqm.external.repository.MetaDataRepositoryInterface;
import com.adl.et.telco.dte.epc.vqm.external.repository.RelatedPartyRepositoryInterface;
import com.adl.et.telco.dte.epc.vqm.external.repository.WorkFlowRepositoryInterface;
import com.adl.et.telco.dte.epc.vqm.util.AsyncTestAdaptor;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;
import org.springframework.core.task.TaskExecutor;
import org.springframework.test.util.ReflectionTestUtils;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

import static com.adl.et.telco.dte.epc.vqm.application.constant.AppConstants.ACTIVE;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

class MetaDataServiceImplTest {
    @InjectMocks
    private MetaDataServiceImpl metaDataServiceImpl;
    @Mock
    private AsyncAdaptorInterface asyncAdaptorInterface;
    @Mock
    private AdapterClientInterface adapterClientInterface;
    @Mock
    private RelatedPartyRepositoryInterface relatedPartyRepositoryInterface;
    @Mock
    private WorkFlowRepositoryInterface workFlowRepositoryInterface;
    @Mock
    private TaskExecutor executor;

    private AlgoTypesRepositoryInterface algoTypesRepositoryInterface;

    @Mock
    private MetaDataRepositoryInterface metaDataRepositoryInterface;

    private MetaDataMGtRepositoryImpl metaDataMGtRepositoryImpl;

    @Mock
    private ResourceCandidateRepositoryImpl resourceCandidateRepository;

    @Mock
    private OfferAvailabilityMetaDataService offerAvailabilityMetaDataService;
    @Mock
    private ObjectMapper objectMapper;


    private MetaDataService service;

    @BeforeEach
    void init() {
        MockitoAnnotations.initMocks(this);
        asyncAdaptorInterface = new AsyncTestAdaptor();
        metaDataServiceImpl = new MetaDataServiceImpl(adapterClientInterface, asyncAdaptorInterface, offerAvailabilityMetaDataService, objectMapper, relatedPartyRepositoryInterface, workFlowRepositoryInterface, resourceCandidateRepository, metaDataMGtRepositoryImpl);
        ReflectionTestUtils.setField(metaDataServiceImpl, "getPlaces", "id,description,lifecycleStatus,name,version");
        ReflectionTestUtils.setField(metaDataServiceImpl, "getChannels", "id,description,lifecycleStatus,name,version");
        ReflectionTestUtils.setField(metaDataServiceImpl, "getMarketSegments", "id,description,lifecycleStatus,name,version");
        ReflectionTestUtils.setField(metaDataServiceImpl, "getOfferAvailabilityTimeout", 5000L);
        ReflectionTestUtils.setField(asyncAdaptorInterface, "executor", executor);
        ReflectionTestUtils.setField(metaDataServiceImpl, "resourceCandidateRepository", resourceCandidateRepository);
    }

    @Test
    void getMainCanvasMetaDataTest() {
        String offset = "0";
        String limit = "10";
        String tenantId = "testTenantId";

        List<Category> categories = new ArrayList<>();
        Category category = new Category();
        category.setId("1");
        category.setName("TestCategory");
        categories.add(category);

        List<ProductTemplatesDto> productTemplatesDtos = new ArrayList<>();
        ProductTemplatesDto productTemplatesDto = new ProductTemplatesDto();
        productTemplatesDto.setId("1");
        productTemplatesDto.setName("TestProductTemplate");
        List<com.adl.et.telco.dte.epc.vqm.domain.entities.dto.ServiceSpecification> serviceSpecification=new ArrayList<>();
        com.adl.et.telco.dte.epc.vqm.domain.entities.dto.ServiceSpecification serviceSpecification1=new com.adl.et.telco.dte.epc.vqm.domain.entities.dto.ServiceSpecification();
        serviceSpecification1.setId("Test ID 1");
        serviceSpecification1.setName("Test Service 1");
        serviceSpecification1.setDescription("This is a test Object");
        serviceSpecification1.setLifecycleStatus("Active");
        serviceSpecification.add(serviceSpecification1);
        productTemplatesDto.setServiceSpecification(serviceSpecification);
        List<ResourceSpecification> resourceSpecification=new ArrayList<>();
        ResourceSpecification resourceSpecification1=new ResourceSpecification();
        resourceSpecification1.setId("Test ID 1");
        resourceSpecification1.setName("Test Resource 1");
        resourceSpecification.add(resourceSpecification1);
        productTemplatesDto.setResourceSpecification(resourceSpecification);
        productTemplatesDto.setHref("https://idte.axiatadigitallabs.com/");
        productTemplatesDto.setDescription("This is Test Object Only");
        productTemplatesDto.setLifecycleStatus("Active");
        productTemplatesDto.setVersion("Test Version 1");
        productTemplatesDtos.add(productTemplatesDto);

        CompletableFuture<Object>[] completableFutures = new CompletableFuture[2];
        completableFutures[0] = CompletableFuture.completedFuture(categories);
        completableFutures[1] = CompletableFuture.completedFuture(productTemplatesDtos);

        when(adapterClientInterface.getCategory(any(), any(), any())).thenReturn(categories);
        when(adapterClientInterface.getProductTemplates(any(), any(), any())).thenReturn(productTemplatesDtos);

        MainCanvasMetaData mainCanvasMetaData = metaDataServiceImpl.getMainCanvasMetaData(offset, limit, tenantId);
        assertNotNull(mainCanvasMetaData);
    }






    @Test
    void getRateTypeTest() {
        String offset = "0";
        String limit = "10";
        String priceType = "SOME_PRICE_TYPE";
        String tenantId = "SOME_TENANT_ID";

        ProductOfferingPriceWrapper productOfferingPriceWrapper = new ProductOfferingPriceWrapper();
        List<ProductOfferingPrice> productOfferingPrices = new ArrayList<>();
        productOfferingPrices.add(new ProductOfferingPrice());
        productOfferingPriceWrapper.setProductOfferingPrices(productOfferingPrices);

        when(adapterClientInterface.getProductOfferingPrice(anyMap(), anyMap()))
                .thenReturn(productOfferingPriceWrapper);

        RateTypeResponse rateTypeResponse = metaDataServiceImpl.getRateType(offset, limit, priceType);

        verify(adapterClientInterface).getProductOfferingPrice(anyMap(), anyMap());
    }

    @Test
    void getCandidateMetaDataTest() {
        String offset = "0";
        String limit = "10";
        String serviceSpecificationId = "serviceSpecId";
        String resourceSpecificationId = "resourceSpecId";
        String tenantId = "tenantId";

        List<ServiceCandidate> serviceCandidates = new ArrayList<>();
        serviceCandidates.add(new ServiceCandidate());
        List<ResourceCandidate> resourceCandidates = new ArrayList<>();
        resourceCandidates.add(new ResourceCandidate());
        List<ServiceSpecification> serviceSpecification = new ArrayList<>();
        serviceSpecification.add(new ServiceSpecification());

        ResourceCandidate candidate1 = new ResourceCandidate();
        candidate1.setId("1");
        candidate1.setDescription("Sample description 1");
        candidate1.setLifecycleStatus("Active");
        candidate1.setName("Resource 1");
        candidate1.setVersion("1.0");

        ResourceCandidate candidate2 = new ResourceCandidate();
        candidate2.setId("2");
        candidate2.setDescription("Sample description 2");
        candidate2.setLifecycleStatus("Inactive");
        candidate2.setName("Resource 2");
        candidate2.setVersion("2.0");

        resourceCandidates.add(candidate1);
        resourceCandidates.add(candidate2);

        CompletableFuture<Object>[] completableFutures = new CompletableFuture[2];
        completableFutures[0] = CompletableFuture.completedFuture(serviceCandidates);
        completableFutures[1] = CompletableFuture.completedFuture(resourceCandidates);

        when(adapterClientInterface.getServiceCandidate(any(), any(), anyString())).thenReturn(serviceCandidates);

        //  when(adapterClientInterface.getResourceCandidate(any(), any(), anyString())).thenReturn(resourceCandidates);
        when(adapterClientInterface.getServiceSpecification(any(), any())).thenReturn(serviceSpecification);
        when(resourceCandidateRepository.getResourceCandidate(resourceSpecificationId)).thenReturn(resourceCandidates);

        CandidateMetaData result = metaDataServiceImpl.getCandidateMetaData(offset, limit, serviceSpecificationId, resourceSpecificationId, tenantId);

        assertEquals(serviceCandidates, result.getServiceCandidateList());
        assertEquals(resourceCandidates, result.getResourceCandidateList());


    }
    @Test
    void getCandidateMetaDataTestWithNull() {
        String offset = "0";
        String limit = "10";
        String serviceSpecificationId = "serviceSpecId";
        String resourceSpecificationId = null;
        String tenantId = "tenantId";

        List<ServiceCandidate> serviceCandidates = new ArrayList<>();
        serviceCandidates.add(new ServiceCandidate());
        List<ResourceCandidate> resourceCandidates = new ArrayList<>();
        resourceCandidates.add(new ResourceCandidate());
        List<ServiceSpecification> serviceSpecification = new ArrayList<>();
        serviceSpecification.add(new ServiceSpecification());

        ResourceCandidate candidate1 = new ResourceCandidate();
        candidate1.setId("1");
        candidate1.setDescription("Sample description 1");
        candidate1.setLifecycleStatus("Active");
        candidate1.setName("Resource 1");
        candidate1.setVersion("1.0");

        ResourceCandidate candidate2 = new ResourceCandidate();
        candidate2.setId("2");
        candidate2.setDescription("Sample description 2");
        candidate2.setLifecycleStatus("Inactive");
        candidate2.setName("Resource 2");
        candidate2.setVersion("2.0");

        resourceCandidates.add(candidate1);
        resourceCandidates.add(candidate2);

        CompletableFuture<Object>[] completableFutures = new CompletableFuture[2];
        completableFutures[0] = CompletableFuture.completedFuture(serviceCandidates);
        completableFutures[1] = CompletableFuture.completedFuture(resourceCandidates);

        when(adapterClientInterface.getServiceCandidate(any(), any(), anyString())).thenReturn(serviceCandidates);

        //  when(adapterClientInterface.getResourceCandidate(any(), any(), anyString())).thenReturn(resourceCandidates);
        when(adapterClientInterface.getServiceSpecification(any(), any())).thenReturn(serviceSpecification);
        when(resourceCandidateRepository.getResourceCandidate(resourceSpecificationId)).thenReturn(resourceCandidates);

        CandidateMetaData result = metaDataServiceImpl.getCandidateMetaData(offset, limit, serviceSpecificationId, resourceSpecificationId, tenantId);

        assertEquals(serviceCandidates, result.getServiceCandidateList());
        assertNotEquals(resourceCandidates, result.getResourceCandidateList());


    }
//    @Test
//    void testGetParentAndChildIdsWithNonNullServiceSpecifications() {
//        // Arrange
//        List<ServiceSpecification> serviceSpecifications = Arrays.asList(
//                new ServiceSpecification("specification1"),
//                new ServiceSpecification("specification2")
//        );
//        String serSpecificationIds = "child1,child2";
//
//        // Act
//        List<String> result = metaDataServiceImpl.getParentAndChildIds(serviceSpecifications, serSpecificationIds);
//
//        // Assert
//        assertEquals(4, result.size());
//        assertTrue(result.containsAll(Arrays.asList("specification1", "specification2", "child1", "child2")));
//    }
//
//    @Test
//    void testGetParentAndChildIdsWithNullServiceSpecifications() {
//        // Arrange
//        List<ServiceSpecification> serviceSpecifications = null;
//        String serSpecificationIds = "child1,child2";
//
//        // Act
//        List<String> result = yourClass.getParentAndChildIds(serviceSpecifications, serSpecificationIds);
//
//        // Assert
//        assertEquals(2, result.size());
//        assertTrue(result.containsAll(Arrays.asList("child1", "child2")));
//    }

    @Test
    void getOfferAvailability() throws ExecutionException, InterruptedException {
        String tenantId = "tenantId";
        String offset = "0";
        String limit = "10";

        ArrayList<Place> places = new ArrayList<>();
        Place place = new Place();
        place.setId("1");
        place.setVersion("1.0");
        place.setDescription("description1");
        place.setLifecycleStatus("lifecycle1");
        places.add(place);

        ArrayList<Channel> channels = new ArrayList<>();
        Channel channel = new Channel();
        channel.setId("2");
        channel.setVersion("2.0");
        channel.setDescription("description2");
        channel.setLifecycleStatus("lifecycle2");
        channels.add(channel);

        ArrayList<MarketSegment> marketSegments = new ArrayList<>();
        MarketSegment marketSegment = new MarketSegment();
        marketSegment.setId("3");
        marketSegment.setVersion("3.0");
        marketSegment.setDescription("description3");
        marketSegment.setLifecycleStatus("lifecycle3");
        marketSegments.add(marketSegment);

        CompletableFuture<Object>[] completableFutures = new CompletableFuture[3];
        completableFutures[0] = CompletableFuture.completedFuture(places);
        completableFutures[1] = CompletableFuture.completedFuture(channels);
        completableFutures[2] = CompletableFuture.completedFuture(marketSegments);

        //when(asyncAdaptorInterface.supplyAll(any(),any(),any(),any())).thenReturn(completableFutures);
        when(offerAvailabilityMetaDataService.getPlace(any(), any())).thenReturn(places);
        when(offerAvailabilityMetaDataService.getChannel(any(), any())).thenReturn(channels);
        when(offerAvailabilityMetaDataService.getMarketSegment(any(), any())).thenReturn(marketSegments);

        OfferAvailability offerAvailability = metaDataServiceImpl.getOfferAvailability(tenantId, offset, limit);


        verify(offerAvailabilityMetaDataService).getPlace(any(), any());
        verify(offerAvailabilityMetaDataService).getChannel(any(), any());
        verify(offerAvailabilityMetaDataService).getMarketSegment(any(), any());

    }

    @Test
    void testGetCatalogInfoById_ValidInput() {

        String offset = "0";
        String limit = "10";
        String id = "123";

        CatalogInfoDtoWrapper catalogInfoDtoList = createSampleCatalogInfoDtoList(); // Replace this with your test data
        when(adapterClientInterface.getCatalogInfoDto(anyMap(), any())).thenReturn(catalogInfoDtoList);

        CatalogInfoWrapper result = metaDataServiceImpl.getCatalogInfoById(offset, limit, id);

        assertNotNull(result);
        assertEquals(catalogInfoDtoList.getTotalCount(), result.getTotalCount());
        assertEquals(catalogInfoDtoList.getCatalogInfoList().size(), result.getCatalogInfoList().size());

    }

    private CatalogInfoDtoWrapper createSampleCatalogInfoDtoList() {
        CatalogInfoDtoWrapper catalogInfoDtoWrapper = new CatalogInfoDtoWrapper();

        CatalogInfoDto obj1 = new CatalogInfoDto();
        obj1.setCatalogType("Type1");
        obj1.setId("Id1");
        obj1.setLifecycleStatus("Status1");
        obj1.setName("Name1");
        ValidFor validFor1 = new ValidFor();
        obj1.setValidFor(validFor1);

        CatalogInfoDto obj2 = new CatalogInfoDto();
        obj1.setCatalogType("Type2");
        obj1.setId("Id2");
        obj1.setLifecycleStatus("Status2");
        obj1.setName("Name2");
        ValidFor validFor2 = new ValidFor();
        obj1.setValidFor(validFor2);

        List<CatalogInfoDto> testList = new ArrayList<>();
        testList.add(obj1);
        testList.add(obj2);

        catalogInfoDtoWrapper.setCatalogInfoList(testList);
        catalogInfoDtoWrapper.setTotalCount("20");
        return catalogInfoDtoWrapper;
    }




    @Test
    void testGetRoles() {
        // Create sample data
        Roles role1 = new Roles();
        role1.setId("1");
        role1.setName("Role 1");
        role1.setRoleType("Type 1");
        role1.setDescription("Description 1");
        role1.setStatus("Active");

        Roles role2 = new Roles();
        role2.setId("2");
        role2.setName("Role 2");
        role2.setRoleType("Type 2");
        role2.setDescription("Description 2");
        role2.setStatus("Inactive");

        List<Roles> rolesList = Arrays.asList(role1, role2);

        // Mock the repository call
        when(relatedPartyRepositoryInterface.findAllBy()).thenReturn(rolesList);

        // Call the service method
        List<Roles> result = metaDataServiceImpl.getRoles();

        // Verify that the repository method was called
        verify(relatedPartyRepositoryInterface, times(1)).findAllBy();

        // Verify the result
        assertEquals(2, result.size());
        assertEquals(role1, result.get(0));
        assertEquals(role2, result.get(1));
    }

    @Test
    void test_getWorkFlow() {
        // Create mock objects
        WorkFlowRepositoryInterface workFlowRepositoryInterface = Mockito.mock(WorkFlowRepositoryInterface.class);
        MetaDataServiceImpl metaDataService = new MetaDataServiceImpl(null, null,null,null,null, workFlowRepositoryInterface, null,null);

        // Create mock data for workFlowRepositoryInterface
        List<WorkFlow> workflows = new ArrayList<>();
        WorkFlow workflow1 = new WorkFlow();
        workflow1.setId("1");
        workflow1.setStatus("Active");
        workflow1.setWorkflowType("Type 1");
        workflow1.setFedWorkFlow("Fed Workflow 1");
        workflow1.setOrderingWF("Ordering WF 1");
        workflow1.setDesc("Description 1");
        workflows.add(workflow1);
        WorkFlow workflow2 = new WorkFlow();
        workflow2.setId("2");
        workflow2.setStatus("Inactive");
        workflow2.setWorkflowType("Type 2");
        workflow2.setFedWorkFlow("Fed Workflow 2");
        workflow2.setOrderingWF("Ordering WF 2");
        workflow2.setDesc("Description 2");
        workflows.add(workflow2);

        // Mock the method of workFlowRepositoryInterface
        Mockito.when(workFlowRepositoryInterface.findAllBy()).thenReturn(workflows);

        // Invoke the method to test
        List<WorkFlow> result = metaDataService.getWorkFlow();

        // Perform assertions
        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals("Type 1", result.get(0).getWorkflowType());
        assertEquals("Type 2", result.get(1).getWorkflowType());
    }


    @Test
    void test_getSimpleProductOfferingsMetaData() {
        // Create mock objects
        AdapterClientInterface adapterClientInterface = Mockito.mock(AdapterClientInterface.class);
        AsyncAdaptorInterface asyncAdaptorInterface = Mockito.mock(AsyncAdaptorInterface.class);
        OfferAvailabilityMetaDataService offerAvailabilityMetaDataService = Mockito.mock(OfferAvailabilityMetaDataService.class);
        ObjectMapper objectMapper = Mockito.mock(ObjectMapper.class);
        RelatedPartyRepositoryInterface relatedPartyRepositoryInterface = Mockito.mock(RelatedPartyRepositoryInterface.class);
        WorkFlowRepositoryInterface workFlowRepositoryInterface = Mockito.mock(WorkFlowRepositoryInterface.class);
        ResourceCandidateRepositoryImpl resourceCandidateRepository = Mockito.mock(ResourceCandidateRepositoryImpl.class);
        AlgoTypesRepositoryInterface algoTypesRepositoryInterface = Mockito.mock(AlgoTypesRepositoryInterface.class);
        MetaDataMGtRepositoryImpl metaDataMGtRepositoryImpl = Mockito.mock(MetaDataMGtRepositoryImpl.class);
        MetaDataRepositoryInterface metaDataRepositoryInterface = Mockito.mock(MetaDataRepositoryInterface.class);

        // Create instance of MetaDataServiceImpl
        MetaDataServiceImpl metaDataService = new MetaDataServiceImpl(adapterClientInterface, asyncAdaptorInterface, offerAvailabilityMetaDataService, objectMapper, relatedPartyRepositoryInterface, workFlowRepositoryInterface, resourceCandidateRepository, metaDataMGtRepositoryImpl);
        // Create mock data for getProductOfferingList
        List<ProductOfferingList> productOfferingLists = new ArrayList<>();
        ProductOfferingList productOfferingList1 = new ProductOfferingList();
        productOfferingList1.setIsBundle(false);
        productOfferingList1.setLifecycleStatus("Active");
        productOfferingLists.add(productOfferingList1);
        ProductOfferingList productOfferingList2 = new ProductOfferingList();
        productOfferingList2.setIsBundle(true);
        productOfferingList2.setLifecycleStatus("Active");
        productOfferingLists.add(productOfferingList2);
        ProductOfferingList productOfferingList3 = new ProductOfferingList();
        productOfferingList3.setIsBundle(false);
        productOfferingList3.setLifecycleStatus("Inactive");
        productOfferingLists.add(productOfferingList3);

        // Mock the method of adapterClientInterface
        Mockito.when(adapterClientInterface.getProductOfferingList(Mockito.any(), Mockito.any())).thenReturn(productOfferingLists);

        // Invoke the method to test
        SimpleProductOfferings result = metaDataService.getSimpleProductOfferingsMetaData("0", "10");
        // Perform assertions
        assertNotNull(result);
        assertEquals(1, result.getProductOfferingList().size());
    }

    @Test
    void test_getMetaDataTypes_withStatus_noType_noResult_multipleResults() {
        // Mock metaDataMGtRepositoryImpl
        MetaDataMGtRepositoryImpl metaDataMGtRepositoryImpl = Mockito.mock(MetaDataMGtRepositoryImpl.class);

        // Create a MetaDataServiceImpl object with the mocked dependency
        MetaDataServiceImpl metaDataService = new MetaDataServiceImpl(adapterClientInterface, asyncAdaptorInterface, offerAvailabilityMetaDataService, objectMapper, relatedPartyRepositoryInterface, workFlowRepositoryInterface, resourceCandidateRepository, metaDataMGtRepositoryImpl);

        // Create sample data for the mocked response
        List<MetaDataEntity> metaDataEntityList = new ArrayList<>();
        MetaDataEntity metaDataEntity1 = new MetaDataEntity();
        metaDataEntity1.setId("1");
        metaDataEntity1.setName("Sample Metadata 1");
        metaDataEntity1.setMetaDataType("Type");
        metaDataEntity1.setStatus("Active");
        metaDataEntity1.setDescription("Sample description 1");
        metaDataEntityList.add(metaDataEntity1);
        MetaDataEntity metaDataEntity2 = new MetaDataEntity();
        metaDataEntity2.setId("2");
        metaDataEntity2.setName("Sample Metadata 2");
        metaDataEntity2.setMetaDataType("Type");
        metaDataEntity2.setStatus("Active");
        metaDataEntity2.setDescription("Sample description 2");
        metaDataEntityList.add(metaDataEntity2);

        // Set up the mocked response
        Mockito.when(metaDataMGtRepositoryImpl.findByMetaDataType(Mockito.anyString())).thenReturn(metaDataEntityList);

        // Call the method under test
        MetaDataEntityWrapper result = metaDataService.getMetaDataTypes("type", "Active", "tenantId");

        // Assert the result
        assertNotNull(result);
        assertEquals(2, result.getMetaDataTypes().size());
        assertEquals(metaDataEntity1.getId(), result.getMetaDataTypes().get(0).getId());
        assertEquals(metaDataEntity1.getName(), result.getMetaDataTypes().get(0).getName());
        assertEquals(metaDataEntity1.getMetaDataType(), result.getMetaDataTypes().get(0).getMetaDataType());
        assertEquals(metaDataEntity1.getStatus(), result.getMetaDataTypes().get(0).getStatus());
        assertEquals(metaDataEntity1.getDescription(), result.getMetaDataTypes().get(0).getDescription());
        assertEquals(metaDataEntity2.getId(), result.getMetaDataTypes().get(1).getId());
        assertEquals(metaDataEntity2.getName(), result.getMetaDataTypes().get(1).getName());
        assertEquals(metaDataEntity2.getMetaDataType(), result.getMetaDataTypes().get(1).getMetaDataType());
        assertEquals(metaDataEntity2.getStatus(), result.getMetaDataTypes().get(1).getStatus());
        assertEquals(metaDataEntity2.getDescription(), result.getMetaDataTypes().get(1).getDescription());
    }

    @Test
    void test_getAlgoType_noParams_noTenantId_noStatus_withResult() {
        // Mock metaDataMGtRepositoryImpl
        MetaDataMGtRepositoryImpl metaDataMGtRepositoryImpl = Mockito.mock(MetaDataMGtRepositoryImpl.class);

        // Create a MetaDataServiceImpl object with the mocked dependencies
        MetaDataServiceImpl metaDataService = new MetaDataServiceImpl(adapterClientInterface, asyncAdaptorInterface, offerAvailabilityMetaDataService, objectMapper, relatedPartyRepositoryInterface, workFlowRepositoryInterface, resourceCandidateRepository, metaDataMGtRepositoryImpl);

        // Create sample data for the mocked response
        List<AlgoType> algoTypes = new ArrayList<>();
        AlgoType algoType = new AlgoType();
        algoType.setId("1");
        algoType.setName("Sample Algo Type");
        algoType.setPlanType(new PlanType());
        algoType.setStatus("Active");
        algoType.setDescription("Sample description");
        algoTypes.add(algoType);

        // Set up the mocked response
        Mockito.when(metaDataMGtRepositoryImpl.findAlgoTypes(Mockito.anyString())).thenReturn(algoTypes);

        // Call the method under test
        AlgoTypeEntityWrapper result = metaDataService.getAlgoType("name", "status", "tenantId");

        // Assert the result
        assertNotNull(result);
        assertEquals(1, result.getAlgoTypes().size());
        assertEquals(algoType.getId(), result.getAlgoTypes().get(0).getId());
        assertEquals(algoType.getName(), result.getAlgoTypes().get(0).getName());
        assertEquals(algoType.getPlanType(), result.getAlgoTypes().get(0).getPlanType());
        assertEquals(algoType.getStatus(), result.getAlgoTypes().get(0).getStatus());
        assertEquals(algoType.getDescription(), result.getAlgoTypes().get(0).getDescription());
    }

    @Test
    void test_getAlgoType_Null_Params() {
        MetaDataMGtRepositoryImpl metaDataMGtRepositoryImpl = Mockito.mock(MetaDataMGtRepositoryImpl.class);
        MetaDataServiceImpl metaDataService = new MetaDataServiceImpl(adapterClientInterface, asyncAdaptorInterface, offerAvailabilityMetaDataService, objectMapper, relatedPartyRepositoryInterface, workFlowRepositoryInterface, resourceCandidateRepository, metaDataMGtRepositoryImpl);
        List<AlgoType> algoTypes = new ArrayList<>();
        AlgoType algoType = new AlgoType();
        algoType.setId("1");
        algoType.setName("Sample Algo Type");
        algoType.setPlanType(new PlanType());
        algoType.setStatus(ACTIVE);
        algoType.setDescription("Sample description");
        algoTypes.add(algoType);

        Mockito.when(metaDataMGtRepositoryImpl.findAlgoTypes(Mockito.anyString())).thenReturn(algoTypes);
        AlgoTypeEntityWrapper result = metaDataService.getAlgoType(null, null, "tenantId");

        // Assert the result
        assertNotNull(result);
        assertEquals(0, result.getAlgoTypes().size());
    }
    @Test
    void test_getMetaDataTypes_Null_Params() {
        MetaDataMGtRepositoryImpl metaDataMGtRepositoryImpl = Mockito.mock(MetaDataMGtRepositoryImpl.class);
        MetaDataServiceImpl metaDataService = new MetaDataServiceImpl(adapterClientInterface, asyncAdaptorInterface, offerAvailabilityMetaDataService, objectMapper, relatedPartyRepositoryInterface, workFlowRepositoryInterface, resourceCandidateRepository, metaDataMGtRepositoryImpl);
        List<MetaDataEntity> metaDataEntityList = new ArrayList<>();
        MetaDataEntity metaDataEntity1 = new MetaDataEntity();
        metaDataEntity1.setId("1");
        metaDataEntity1.setName("Sample Metadata 1");
        metaDataEntity1.setMetaDataType("Type");
        metaDataEntity1.setStatus("Active");
        metaDataEntity1.setDescription("Sample description 1");
        metaDataEntityList.add(metaDataEntity1);
        MetaDataEntity metaDataEntity2 = new MetaDataEntity();
        metaDataEntity2.setId("2");
        metaDataEntity2.setName("Sample Metadata 2");
        metaDataEntity2.setMetaDataType("Type");
        metaDataEntity2.setStatus("Active");
        metaDataEntity2.setDescription("Sample description 2");
        metaDataEntityList.add(metaDataEntity2);
        when(metaDataMGtRepositoryImpl.findByMetaDataType(Mockito.anyString())).thenReturn(metaDataEntityList);
        MetaDataEntityWrapper result = metaDataService.getMetaDataTypes("type", null, "tenantId");
        assertNotNull(result);
        assertEquals(2, result.getMetaDataTypes().size());
        assertEquals(metaDataEntity1.getId(), result.getMetaDataTypes().get(0).getId());
        assertEquals(metaDataEntity1.getName(), result.getMetaDataTypes().get(0).getName());
        assertEquals(metaDataEntity1.getMetaDataType(), result.getMetaDataTypes().get(0).getMetaDataType());
        assertEquals(metaDataEntity1.getStatus(), result.getMetaDataTypes().get(0).getStatus());
        assertEquals(metaDataEntity1.getDescription(), result.getMetaDataTypes().get(0).getDescription());
        assertEquals(metaDataEntity2.getId(), result.getMetaDataTypes().get(1).getId());
        assertEquals(metaDataEntity2.getName(), result.getMetaDataTypes().get(1).getName());
        assertEquals(metaDataEntity2.getMetaDataType(), result.getMetaDataTypes().get(1).getMetaDataType());
        assertEquals(metaDataEntity2.getStatus(), result.getMetaDataTypes().get(1).getStatus());
        assertEquals(metaDataEntity2.getDescription(), result.getMetaDataTypes().get(1).getDescription());
    }
    @Test
    void test_getFedWorkFlows() {
        MetaDataMGtRepositoryImpl metaDataMGtRepositoryImpl = Mockito.mock(MetaDataMGtRepositoryImpl.class);
        MetaDataServiceImpl metaDataService = new MetaDataServiceImpl(adapterClientInterface, asyncAdaptorInterface, offerAvailabilityMetaDataService, objectMapper, relatedPartyRepositoryInterface, workFlowRepositoryInterface, resourceCandidateRepository, metaDataMGtRepositoryImpl);
        WorkFlowEntityWrapper fedWorkFlows=new WorkFlowEntityWrapper();
        fedWorkFlows.setTotalCount(10);
        List<WorkFlowEntity> workflow=new ArrayList<>();
        WorkFlowEntity workFlowEntity=new WorkFlowEntity();
        workFlowEntity.setApiDesc("This Test API Object For Testing");
        workFlowEntity.setApiId(1000L);
        workFlowEntity.setApiName("Test API");
        workflow.add(workFlowEntity);
        fedWorkFlows.setWorkflow(workflow);
        when(adapterClientInterface.getFedWorkFlows(anyString(), anyString(), anyString(), anyString())).thenReturn(fedWorkFlows);
        WorkFlowEntityWrapper result=metaDataService.getFedWorkFlows("Test ID","Test name","5","10");
        assertEquals(fedWorkFlows,result);
    }
   /* @Test
    void testSneakyThrows() throws NoSuchMethodException {
        Class<IOException> exceptionType = IOException.class;

        //assertThrows(exceptionType, this::MetaDataServiceImpl);
        assertFalse(Arrays.asList(getClass().getMethod("myMethod").getExceptionTypes()).contains(exceptionType));
    }*/
   @Test
   void testSneakyThrows() throws Exception {
       MetaDataMGtRepositoryImpl metaDataMGtRepositoryImpl = Mockito.mock(MetaDataMGtRepositoryImpl.class);
       MetaDataServiceImpl metaDataService = new MetaDataServiceImpl(adapterClientInterface, asyncAdaptorInterface, offerAvailabilityMetaDataService, objectMapper, relatedPartyRepositoryInterface, workFlowRepositoryInterface, resourceCandidateRepository, metaDataMGtRepositoryImpl);
       String name = "testName";
       String status = "testStatus";
       String tenantId = "testTenantId";
       when(metaDataMGtRepositoryImpl.findAlgoTypes(name)).thenThrow(new RuntimeException());
       when(adapterClientInterface.getFedWorkFlows("id", "name", "offset", "limit")).thenThrow(new RuntimeException());
       when(workFlowRepositoryInterface.findAllBy()).thenThrow(new RuntimeException());
       when(relatedPartyRepositoryInterface.findAllBy()).thenThrow(new RuntimeException());
       when(adapterClientInterface.getCatalogInfoDto(anyMap(), any())).thenThrow(new RuntimeException());
       when(offerAvailabilityMetaDataService.getPlace("offset", "limit")).thenThrow(new RuntimeException());
       when(adapterClientInterface.getProductOfferingList(any(), any())).thenThrow(new RuntimeException());
       when(adapterClientInterface.getServiceSpecification(any(), any())).thenThrow(new RuntimeException());
       when(adapterClientInterface.getProductOfferingPrice(anyMap(), anyMap())).thenThrow(new RuntimeException());
       when(adapterClientInterface.getCategory(any(), any(), any())).thenThrow(new RuntimeException());

       assertThrows(Exception.class, () -> metaDataService.getAlgoType(name, status, tenantId));
       assertThrows(Exception.class, () -> metaDataService.getFedWorkFlows("id", "name", "offset", "limit"));
       assertThrows(Exception.class, () -> metaDataService.getWorkFlow());
       assertThrows(Exception.class, () -> metaDataService.getRoles());
       assertThrows(Exception.class, () -> metaDataService.getCatalogInfoById("id", "name", "offset"));
       assertThrows(Exception.class, () -> metaDataService.getOfferAvailability("id", "offset", "limit"));
       assertThrows(Exception.class, () -> metaDataService.getSimpleProductOfferingsMetaData("offset", "limit"));
       assertThrows(Exception.class, () -> metaDataService.getCandidateMetaData("offset", "limit","id","DI","ID"));
       assertThrows(Exception.class, () -> metaDataService.getRateType("offset", "limit","id"));
       assertThrows(Exception.class, () -> metaDataService.getMainCanvasMetaData("offset", "limit","id"));
   }
}




