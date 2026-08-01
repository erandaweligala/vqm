package com.adl.et.telco.dte.epc.vqm.domain.service;

import com.adl.et.telco.dte.epc.vqm.application.transport.response.CheckUniqueNameWrapper;
import com.adl.et.telco.dte.epc.vqm.domain.boundary.AdapterClientInterface;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.CatalogInfoDtoWrapper;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.Category;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.ProductOfferingList;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.ProductOfferingPriceWrapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

import static com.adl.et.telco.dte.epc.vqm.application.constant.AppConstants.*;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class CheckUniqueNameServiceImplTest {

    @Mock
    private AdapterClientInterface adapterClientInterface;

    @InjectMocks
    private CheckUniqueNameServiceImpl checkUniqueNameService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.initMocks(this);
    }

    @Test
    void testCheckUniqueName_PricePlanTemplate() {
        // Mock data
        String name = "testName";
        String type = PRICE_PLAN_TEMPLATE;
        ProductOfferingPriceWrapper mockPriceWrapper = new ProductOfferingPriceWrapper();
        mockPriceWrapper.setCount("1");

        // Mock behavior of the adapterClientInterface
        when(adapterClientInterface.getProductOfferingPrice(any(), any())).thenReturn(mockPriceWrapper);

        // Call the method to test
        CheckUniqueNameWrapper result = checkUniqueNameService.checkUniqueName(name, type);

        // Assertions
        verify(adapterClientInterface, times(1)).getProductOfferingPrice(any(), any());
    }

    @Test
    void testCheckUniqueNameUpdate_Category() {
        // Mock data
        String id = "123";
        String name = "testName";
        String type = CATEGORY;

        // Mock behavior of the adapterClientInterface
        when(adapterClientInterface.getCategory(any(), any(), any())).thenReturn(Collections.singletonList(new Category()));

        // Call the method to test
        CheckUniqueNameWrapper result = checkUniqueNameService.checkUniqueNameUpdate(id, name, type);

        // Assertions
        verify(adapterClientInterface, times(2)).getCategory(any(), any(), any()); // Called twice for beforeName and afterName
    }

    @Test
    void testCheckUniqueName_ProductTemplate_NoData() {
        // Mock data
        String name = "testName";
        String type = PRODUCT_TEMPLATE;

        // Mock behavior of the adapterClientInterface
        when(adapterClientInterface.getProductTemplates(any(), any(), any())).thenReturn(Collections.emptyList());

        // Call the method to test
        CheckUniqueNameWrapper result = checkUniqueNameService.checkUniqueName(name, type);

        // Assertions
        verify(adapterClientInterface, times(1)).getProductTemplates(any(), any(), any());
    }

    @Test
    void testCheckUniqueNameUpdate_Catalog_NoData() {
        // Mock data
        String id = "123";
        String name = "testName";
        String type = CATALOG;

        // Mock behavior of the adapterClientInterface
        when(adapterClientInterface.getCatalogInfoDto(any(), any())).thenReturn(new CatalogInfoDtoWrapper());

        // Call the method to test
        CheckUniqueNameWrapper result = checkUniqueNameService.checkUniqueNameUpdate(id, name, type);

        // Assertions
        //assertFalse(result.getExistValue().isValue());
        verify(adapterClientInterface, times(2)).getCatalogInfoDto(any(), any()); // Called twice for beforeName and afterName
    }

    @Test
    void testCheckUniqueNameUpdateWhenTypeIsProductOffering() {
        // Mock data
        String id = "123";
        String name = "testName";
        String type = PRODUCT_OFFERING;

        // Mock behavior of the adapterClientInterface
        List<ProductOfferingList> productOfferingLists = new ArrayList<>();
        when(adapterClientInterface.getProductOfferingList(anyMap(), anyMap())).thenReturn(productOfferingLists);

        // Call the method to test
        CheckUniqueNameWrapper result = checkUniqueNameService.checkUniqueName(id,type);

        // Assertions
        //assertFalse(result.getExistValue().isValue());
        verify(adapterClientInterface, times(1)).getProductOfferingList(any(), any()); // Called twice for beforeName and afterName
    }

    @Test
    void testCheckUniqueNameUpdateWhenTypeIsCategory() {
        // Mock data
        String id = "123";
        String name = "testName";
        String type = CATEGORY;

        // Mock behavior of the adapterClientInterface
        List<ProductOfferingList> productOfferingLists = new ArrayList<>();
        when(adapterClientInterface.getCategory(anyMap(), anyMap(),any())).thenReturn(new ArrayList<>());

        // Call the method to test
        CheckUniqueNameWrapper result = checkUniqueNameService.checkUniqueName(id,type);

        // Assertions
        //assertFalse(result.getExistValue().isValue());
        verify(adapterClientInterface, times(1)).getCategory(any(), any(), any()); // Called twice for beforeName and afterName
    }

    @Test
    void testCheckUniqueNameUpdate_Category_NameChange() {
        // Mock data
        String id = "123";
        String name = "testName";
        String type = CATEGORY;

        // Mock behavior of the adapterClientInterface
        when(adapterClientInterface.getCategory(any(), any(), any()))
                .thenReturn(Collections.singletonList(new Category()))
                .thenReturn(Collections.emptyList());

        // Call the method to test
        CheckUniqueNameWrapper result = checkUniqueNameService.checkUniqueNameUpdate(id, name, type);

        // Assertions
        //assertTrue(result.getExistValue().isValue());
        verify(adapterClientInterface, times(2)).getCategory(any(), any(), any()); // Called twice for beforeName and afterName
    }

    @Test
    void test_methodExecutionCompletedInCheckUniqueNameWhenUpdate() {
        // Create mock AdapterClientInterface
        AdapterClientInterface adapterClientInterface = Mockito.mock(AdapterClientInterface.class);

        // Create instance of CheckUniqueNameServiceImpl
        CheckUniqueNameServiceImpl checkUniqueNameService = new CheckUniqueNameServiceImpl(adapterClientInterface);

        // Call the method to be tested
        CheckUniqueNameWrapper result = checkUniqueNameService.checkUniqueNameUpdate("id", "name", "type");

        // Assert the expected behavior
        assertNotNull(result);

    }

    @Test
    void testMethodExecutionCompletedInCheckUniqueName() {
        // Create mock AdapterClientInterface
        AdapterClientInterface adapterClientInterface = Mockito.mock(AdapterClientInterface.class);

        // Create instance of CheckUniqueNameServiceImpl
        CheckUniqueNameServiceImpl checkUniqueNameService = new CheckUniqueNameServiceImpl(adapterClientInterface);

        // Call the method to be tested
        CheckUniqueNameWrapper result = checkUniqueNameService.checkUniqueName("name", "type");

        // Assert the expected behavior
        assertNotNull(result);

    }

    @Test
    void test_checkUniqueNameWrapperNotNull() {
        // Create mock AdapterClientInterface
        AdapterClientInterface adapterClientInterface = Mockito.mock(AdapterClientInterface.class);

        // Create instance of CheckUniqueNameServiceImpl
        CheckUniqueNameServiceImpl checkUniqueNameService = new CheckUniqueNameServiceImpl(adapterClientInterface);

        // Call the method to be tested
        CheckUniqueNameWrapper result = checkUniqueNameService.checkUniqueName("name", "type");

        // Assert the expected behavior
        assertNotNull(result);
    }
    @Test
    void test_checkUniqueName_CATALOG_Type(){
        String name = "testName";
        String type = CATALOG;
        CatalogInfoDtoWrapper catalogInfoDtoWrapper=new CatalogInfoDtoWrapper();
        catalogInfoDtoWrapper.setTotalCount("1");
        when(adapterClientInterface.getCatalogInfoDto(any(), any())).thenReturn(catalogInfoDtoWrapper);
        CheckUniqueNameWrapper result = checkUniqueNameService.checkUniqueName(name, type);
        verify(adapterClientInterface, times(1)).getCatalogInfoDto(any(), any());
    }
    @Test
    void test_checkUniqueName_VALUE_TYPE_Type(){
        String name = "testName";
        String type = VALUE_TYPE;
        List<Object> response=new ArrayList<>();
        Object obj1=String.class;
        Object obj2=Integer.class;
        Object obj3= Map.class;
        response.add(obj1);
        response.add(obj2);
        response.add(obj3);
        when(adapterClientInterface.getValueTypes(any(), any())).thenReturn(response);
        CheckUniqueNameWrapper result = checkUniqueNameService.checkUniqueName(name, type);
        verify(adapterClientInterface, times(1)).getValueTypes(any(), any());
    }
    @Test
    void test_checkUniqueName_VALUE_TYPE_Type_WithNull(){
        String name = "testName";
        String type = VALUE_TYPE;
        CatalogInfoDtoWrapper catalogInfoDtoWrapper=new CatalogInfoDtoWrapper();
        catalogInfoDtoWrapper.setTotalCount("1");
        when(adapterClientInterface.getValueTypes(any(), any())).thenReturn(catalogInfoDtoWrapper);
        CheckUniqueNameWrapper result = checkUniqueNameService.checkUniqueName(name, type);
        verify(adapterClientInterface, times(1)).getValueTypes(any(), any());
    }
}
