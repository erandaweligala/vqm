package com.adl.et.telco.dte.epc.vqm.domain.service;

import com.adl.et.telco.dte.epc.vqm.application.transport.response.RelatedPartyWrapper;
import com.adl.et.telco.dte.epc.vqm.domain.boundary.AdapterClientInterface;
import com.adl.et.telco.dte.epc.vqm.domain.boundary.AsyncAdaptorInterface;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.ResourceCandidate;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.ServiceCandidate;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.*;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.productoffering.ProductOfferingPrice;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.productoffering.ProductSpecification;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.productoffering.*;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.relatedParty.RelatedParty;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.servicespecification.ServiceSpecification;
import com.adl.et.telco.dte.epc.vqm.external.impl.ResourceCandidateRepositoryImpl;
import com.adl.et.telco.dte.epc.vqm.util.AsyncTestAdaptor;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;
import org.springframework.core.task.TaskExecutor;
import org.springframework.test.util.ReflectionTestUtils;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

class ExportProductOfferingServiceImplTest {

    @Mock
    private AdapterClientInterface adapterClientInterface;

    @Mock
    private ObjectMapper objectMapper;

    @Mock
    private AsyncAdaptorInterface asyncAdaptorInterface;

    @Mock
    private ResourceCandidateRepositoryImpl resourceCandidateRepositoryInterface;


    private ExportProductOfferingServiceImpl exportService;

    @Mock
    private TaskExecutor executor;

    @BeforeEach
    void setUp() throws Exception {
        MockitoAnnotations.initMocks(this);
        asyncAdaptorInterface = new AsyncTestAdaptor();
        exportService = new ExportProductOfferingServiceImpl(adapterClientInterface, objectMapper, asyncAdaptorInterface, resourceCandidateRepositoryInterface);

        ReflectionTestUtils.setField(exportService, "uploadDirectory", "/");
        ReflectionTestUtils.setField(exportService, "exportTimeout", 5000L);
        ReflectionTestUtils.setField(asyncAdaptorInterface, "executor", executor);
    }


    @Test
    void testExportProductOffering() {

        List<ProdSpecCharValueUse> prodSpecCharValueUseList = new ArrayList<>();

        ProdSpecCharValueUse prodSpecCharValueUse = new ProdSpecCharValueUse();
        prodSpecCharValueUse.setName("Name");
        prodSpecCharValueUse.setType("Type");
        prodSpecCharValueUse.setValueType("Test Value Type");

        ProdSpecCharValueUse prodSpecCharValueUse1 = new ProdSpecCharValueUse();
        prodSpecCharValueUse1.setName("Name1");
        prodSpecCharValueUse1.setType("Type1");
        prodSpecCharValueUse1.setValueType("Test Value Type");
        prodSpecCharValueUseList.add(prodSpecCharValueUse);
        prodSpecCharValueUseList.add(prodSpecCharValueUse1);


        List<PricingLogicAlgorithm> pricingLogicAlgorithmList = new ArrayList<>();

        PricingLogicAlgorithm pricingLogicAlgorithm1 = new PricingLogicAlgorithm();
        pricingLogicAlgorithm1.setId("1");

        pricingLogicAlgorithmList.add(pricingLogicAlgorithm1);

        List<Attachment> attachmentList = new ArrayList<>();

        Attachment attachment1 = new Attachment();
        attachment1.setName("name");

        attachmentList.add(attachment1);


        Object ValueType = new Object();


        List<Category> mockCategoryResult = new ArrayList<>();

        Category category1 = new Category();
        category1.setId("1");
        category1.setName("Category");


        mockCategoryResult.add(category1);


        List<ResourceCandidate> mockResourceCandidateResult = new ArrayList<>();
        ResourceCandidate resourceCandidate1 = new ResourceCandidate();
        resourceCandidate1.setId("1");
        resourceCandidate1.setName("Resource Candidate 1");
        ResourceCandidate resourceCandidate2 = new ResourceCandidate();
        resourceCandidate2.setId("2");
        resourceCandidate2.setName("Resource Candidate 2");
        mockResourceCandidateResult.add(resourceCandidate1);
        mockResourceCandidateResult.add(resourceCandidate2);

        // Mock object for callServiceCandidate method
        List<ServiceCandidate> mockServiceCandidateResult = new ArrayList<>();
        ServiceCandidate serviceCandidate1 = new ServiceCandidate();
        serviceCandidate1.setId("1");
        serviceCandidate1.setName("Service Candidate 1");
        ServiceCandidate serviceCandidate2 = new ServiceCandidate();
        serviceCandidate2.setId("2");
        serviceCandidate2.setName("Service Candidate 2");
        mockServiceCandidateResult.add(serviceCandidate1);
        mockServiceCandidateResult.add(serviceCandidate2);

        // Mock object for callProductOfferingPrice method
        List<ProductOfferingPriceInfo> mockProductOfferingPriceResult = new ArrayList<>();

        ProductOfferingPriceInfo productOfferingPriceInfo = new ProductOfferingPriceInfo();
        productOfferingPriceInfo.setId("1");
        productOfferingPriceInfo.setPricingLogicAlgorithm(pricingLogicAlgorithmList);
        productOfferingPriceInfo.setName("product offering price 1");
        ProductOfferingPriceInfo productOfferingPriceInfo1 = new ProductOfferingPriceInfo();
        productOfferingPriceInfo1.setId("2");
        productOfferingPriceInfo1.setName("product offering price 2");
        productOfferingPriceInfo1.setPricingLogicAlgorithm(pricingLogicAlgorithmList);

        mockProductOfferingPriceResult.add(productOfferingPriceInfo);
        mockProductOfferingPriceResult.add(productOfferingPriceInfo1);

        List<ProductOfferingPrice> productOfferingPriceList = new ArrayList<>();

        ProductOfferingPrice productOfferingPrice1 = new ProductOfferingPrice();
        productOfferingPrice1.setId("1");
        productOfferingPrice1.setName("name");

        ProductOfferingPrice productOfferingPrice2 = new ProductOfferingPrice();
        productOfferingPrice1.setId("2");
        productOfferingPrice1.setName("name");

        productOfferingPriceList.add(productOfferingPrice1);
        productOfferingPriceList.add(productOfferingPrice2);

        ProductOfferingPriceWrapper productOfferingPriceWrapper = new ProductOfferingPriceWrapper();
        productOfferingPriceWrapper.setProductOfferingPrices(productOfferingPriceList);

        List<ServiceSpecification> serviceSpecifications = new ArrayList<>();


        ServiceSpecification serviceSpec1 = new ServiceSpecification();
        serviceSpec1.setId("1");
        serviceSpec1.setName("Service 1");

        ServiceSpecification serviceSpec2 = new ServiceSpecification();
        serviceSpec2.setId("2");
        serviceSpec2.setName("Service 2");

        serviceSpecifications.add(serviceSpec1);
        serviceSpecifications.add(serviceSpec2);


        List<RelatedParty> relatedPartyList = new ArrayList<>();

        RelatedParty relatedParty1 = new RelatedParty();
        relatedParty1.setId("1");
        relatedParty1.setFullName("name 1");

        RelatedParty relatedParty2 = new RelatedParty();
        relatedParty2.setId("2");
        relatedParty2.setFullName("name 2");

        relatedPartyList.add(relatedParty1);
        relatedPartyList.add(relatedParty2);


        List<ProductSpecCharacteristic> productSpecCharacteristicList = new ArrayList<>();

        ProductSpecification productSpecification = new ProductSpecification();
        productSpecification.setId("1");


        ProductSpecificationDto mockProductSpecificationResult = new ProductSpecificationDto();
        mockProductSpecificationResult.setServiceSpecification(serviceSpecifications);
        mockProductSpecificationResult.setRelatedParty(relatedPartyList);


        ProductOfferingInfo productOfferingById = new ProductOfferingInfo();
        productOfferingById.setProdSpecCharValueUse(prodSpecCharValueUseList);
        productOfferingById.setId("1");
        productOfferingById.setAttachment(attachmentList);
        productOfferingById.setCategory(mockCategoryResult);
        productOfferingById.setProdSpecCharValueUse(prodSpecCharValueUseList);
        productOfferingById.setResourceCandidate(resourceCandidate1);
        productOfferingById.setServiceCandidate(serviceCandidate1);
        productOfferingById.setProductOfferingPrice(productOfferingPriceList);
        productOfferingById.setProductSpecification(productSpecification);
        RelatedPartyWrapper relatedPartyWrapper=new RelatedPartyWrapper();
        relatedPartyWrapper.setTotalCount("3");
        relatedPartyWrapper.setRelatedParty(relatedPartyList);
        when(adapterClientInterface.getRelatedParty(anyMap(),anyMap())).thenReturn(relatedPartyWrapper);
        // Mock the necessary dependencies and their behavior.
        when(adapterClientInterface.getProductOfferingById(anyMap())).thenReturn(productOfferingById);


        when(adapterClientInterface.getCategory(any(), any(), any())).thenReturn(mockCategoryResult);


//        when(adapterClientInterface.getResourceCandidate(any(), any(), any())).thenReturn(mockResourceCandidateResult);

        when(adapterClientInterface.getServiceCandidate(any(), any(), any())).thenReturn(mockServiceCandidateResult);

        when(adapterClientInterface.getProductOfferingPriceById(any(), any())).thenReturn(productOfferingPriceInfo);

        when(adapterClientInterface.getProductSpecification(any(), any(), any())).thenReturn(mockProductSpecificationResult);

        when(adapterClientInterface.getProductOfferingPrice(any(), any())).thenReturn(productOfferingPriceWrapper);

        when(adapterClientInterface.getServiceSpecification(any(), any())).thenReturn(serviceSpecifications);

        //  when(adapterClientInterface.getRelatedParty(any(),any())).thenReturn(relatedPartyList);
        //  when(adapterClientInterface.getValueTypes(any(),any())).thenReturn(new Object());


        byte[] result = exportService.exportProductOffering("1", "name");


        verify(adapterClientInterface, times(1)).getCategory(any(), any(), any());
        verify(adapterClientInterface, times(1)).getProductOfferingPrice(any(), any());
        verify(adapterClientInterface, times(1)).getServiceSpecification(any(), any());
        verify(adapterClientInterface, times(1)).getProductSpecification(any(), any(), any());
        verify(adapterClientInterface, times(1)).getProductOfferingPriceById(any(), any());


    }
    @Test
    void testExportProductOfferingWithNull() {

        List<ProdSpecCharValueUse> prodSpecCharValueUseList = new ArrayList<>();

        ProdSpecCharValueUse prodSpecCharValueUse = new ProdSpecCharValueUse();
        prodSpecCharValueUse.setName("Name");
        prodSpecCharValueUse.setType("Type");
        prodSpecCharValueUse.setValueType("Test Value Type");

        ProdSpecCharValueUse prodSpecCharValueUse1 = new ProdSpecCharValueUse();
        prodSpecCharValueUse1.setName("Name1");
        prodSpecCharValueUse1.setType("Type1");
        prodSpecCharValueUse1.setValueType("Test Value Type");
        prodSpecCharValueUseList.add(prodSpecCharValueUse);
        prodSpecCharValueUseList.add(prodSpecCharValueUse1);


        List<PricingLogicAlgorithm> pricingLogicAlgorithmList = new ArrayList<>();

        PricingLogicAlgorithm pricingLogicAlgorithm1 = new PricingLogicAlgorithm();
        pricingLogicAlgorithm1.setId("1");

        pricingLogicAlgorithmList.add(pricingLogicAlgorithm1);

        List<Attachment> attachmentList = new ArrayList<>();

        Attachment attachment1 = new Attachment();
        attachment1.setName("name");

        attachmentList.add(attachment1);


        Object ValueType = new Object();


        List<Category> mockCategoryResult = new ArrayList<>();

        Category category1 = new Category();
        category1.setId("1");
        category1.setName("Category");


        mockCategoryResult.add(category1);


        List<ResourceCandidate> mockResourceCandidateResult = new ArrayList<>();
        ResourceCandidate resourceCandidate1 = new ResourceCandidate();
        resourceCandidate1.setId("1");
        resourceCandidate1.setName("Resource Candidate 1");
        ResourceCandidate resourceCandidate2 = new ResourceCandidate();
        resourceCandidate2.setId("2");
        resourceCandidate2.setName("Resource Candidate 2");
        mockResourceCandidateResult.add(resourceCandidate1);
        mockResourceCandidateResult.add(resourceCandidate2);

        // Mock object for callServiceCandidate method
        List<ServiceCandidate> mockServiceCandidateResult = new ArrayList<>();
        ServiceCandidate serviceCandidate1 = new ServiceCandidate();
        serviceCandidate1.setName("Service Candidate 1");
        ServiceCandidate serviceCandidate2 = new ServiceCandidate();
        serviceCandidate2.setId("2");
        serviceCandidate2.setName("Service Candidate 2");
        mockServiceCandidateResult.add(serviceCandidate1);
        mockServiceCandidateResult.add(serviceCandidate2);

        // Mock object for callProductOfferingPrice method
        List<ProductOfferingPriceInfo> mockProductOfferingPriceResult = new ArrayList<>();

        ProductOfferingPriceInfo productOfferingPriceInfo = new ProductOfferingPriceInfo();
        productOfferingPriceInfo.setId("1");
        productOfferingPriceInfo.setPricingLogicAlgorithm(pricingLogicAlgorithmList);
        productOfferingPriceInfo.setName("product offering price 1");
        ProductOfferingPriceInfo productOfferingPriceInfo1 = new ProductOfferingPriceInfo();
        productOfferingPriceInfo1.setId("2");
        productOfferingPriceInfo1.setName("product offering price 2");
        productOfferingPriceInfo1.setPricingLogicAlgorithm(pricingLogicAlgorithmList);

        mockProductOfferingPriceResult.add(productOfferingPriceInfo);
        mockProductOfferingPriceResult.add(productOfferingPriceInfo1);

        List<ProductOfferingPrice> productOfferingPriceList = new ArrayList<>();

        ProductOfferingPrice productOfferingPrice1 = new ProductOfferingPrice();
        productOfferingPrice1.setId("1");
        productOfferingPrice1.setName("name");

        ProductOfferingPrice productOfferingPrice2 = new ProductOfferingPrice();
        productOfferingPrice1.setId("2");
        productOfferingPrice1.setName("name");

        productOfferingPriceList.add(productOfferingPrice1);
        productOfferingPriceList.add(productOfferingPrice2);

        ProductOfferingPriceWrapper productOfferingPriceWrapper = new ProductOfferingPriceWrapper();
        productOfferingPriceWrapper.setProductOfferingPrices(productOfferingPriceList);

        List<ServiceSpecification> serviceSpecifications = new ArrayList<>();


        ServiceSpecification serviceSpec1 = new ServiceSpecification();
        serviceSpec1.setId("1");
        serviceSpec1.setName("Service 1");

        ServiceSpecification serviceSpec2 = new ServiceSpecification();
        serviceSpec2.setId("2");
        serviceSpec2.setName("Service 2");

        serviceSpecifications.add(serviceSpec1);
        serviceSpecifications.add(serviceSpec2);


        List<RelatedParty> relatedPartyList = new ArrayList<>();

        RelatedParty relatedParty1 = new RelatedParty();
        relatedParty1.setId("1");
        relatedParty1.setFullName("name 1");

        RelatedParty relatedParty2 = new RelatedParty();
        relatedParty2.setId("2");
        relatedParty2.setFullName("name 2");

        relatedPartyList.add(relatedParty1);
        relatedPartyList.add(relatedParty2);


        List<ProductSpecCharacteristic> productSpecCharacteristicList = new ArrayList<>();

        ProductSpecification productSpecification = new ProductSpecification();
        productSpecification.setId("1");


        ProductSpecificationDto mockProductSpecificationResult = new ProductSpecificationDto();
        mockProductSpecificationResult.setServiceSpecification(serviceSpecifications);


        ProductOfferingInfo productOfferingById = new ProductOfferingInfo();
        productOfferingById.setId("1");
        productOfferingById.setAttachment(attachmentList);
        productOfferingById.setServiceCandidate(serviceCandidate1);
        RelatedPartyWrapper relatedPartyWrapper=new RelatedPartyWrapper();
        relatedPartyWrapper.setTotalCount("3");
        when(adapterClientInterface.getRelatedParty(anyMap(),anyMap())).thenReturn(relatedPartyWrapper);
        // Mock the necessary dependencies and their behavior.
        when(adapterClientInterface.getProductOfferingById(anyMap())).thenReturn(productOfferingById);


        when(adapterClientInterface.getCategory(any(), any(), any())).thenReturn(mockCategoryResult);


//        when(adapterClientInterface.getResourceCandidate(any(), any(), any())).thenReturn(mockResourceCandidateResult);

        when(adapterClientInterface.getServiceCandidate(any(), any(), any())).thenReturn(mockServiceCandidateResult);

        when(adapterClientInterface.getProductOfferingPriceById(any(), any())).thenReturn(productOfferingPriceInfo);

        when(adapterClientInterface.getProductSpecification(any(), any(), any())).thenReturn(mockProductSpecificationResult);

        when(adapterClientInterface.getProductOfferingPrice(any(), any())).thenReturn(productOfferingPriceWrapper);

        when(adapterClientInterface.getServiceSpecification(any(), any())).thenReturn(serviceSpecifications);

        //  when(adapterClientInterface.getRelatedParty(any(),any())).thenReturn(relatedPartyList);
        //  when(adapterClientInterface.getValueTypes(any(),any())).thenReturn(new Object());


        byte[] result = exportService.exportProductOffering("1", "name");
assertNull(result);
/*
        verify(adapterClientInterface, times(1)).getCategory(any(), any(), any());
        verify(adapterClientInterface, times(1)).getProductOfferingPrice(any(), any());
        verify(adapterClientInterface, times(1)).getServiceSpecification(any(), any());
        verify(adapterClientInterface, times(1)).getProductSpecification(any(), any(), any());
        verify(adapterClientInterface, times(1)).getProductOfferingPriceById(any(), any());*/


    }
    @Test
    void testSneakyThrows() throws Exception {
        when( adapterClientInterface.getProductOfferingById(anyMap())).thenThrow(new RuntimeException());
        assertThrows(Exception.class, () ->  exportService.exportProductOffering(anyString(), anyString()));
    }

}


