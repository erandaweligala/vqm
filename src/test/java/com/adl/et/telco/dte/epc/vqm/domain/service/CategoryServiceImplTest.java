package com.adl.et.telco.dte.epc.vqm.domain.service;


import com.adl.et.telco.dte.epc.vqm.application.constant.AppConstants;
import com.adl.et.telco.dte.epc.vqm.application.transport.response.RelatedPartyWrapper;
import com.adl.et.telco.dte.epc.vqm.domain.boundary.AdapterClientInterface;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.*;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.relatedParty.RelatedParty;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyMap;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

class CategoryServiceImplTest {


    // getCategoryInfo returns CategoryData with correct count and CategoryInformation list
    @Test
    void test_getCategoryInfo_returnsCorrectCountAndCategoryInformationList() {
        // Mock AdapterClientInterface
        AdapterClientInterface adapterClientInterface = Mockito.mock(AdapterClientInterface.class);

        // Create CategoryServiceImpl instance with the mocked AdapterClientInterface
        CategoryServiceImpl categoryService = new CategoryServiceImpl(adapterClientInterface);

        // Create sample data for the test
        String offset = "0";
        String limit = "10";
        String id = null;
        String status = null;

        // Create sample CategoryInfoWrapper with categoryInfo and totalCount
        CategoryInfoWrapper categoryInfoWrapper = new CategoryInfoWrapper();
        List<CategoryInfo> categoryInfoList = new ArrayList<>();
        CategoryInfo categoryInfo1 = new CategoryInfo();
        categoryInfo1.setId("1");
        categoryInfo1.setName("Category 1");
        categoryInfo1.setHref("http://example.com/category/1");
        categoryInfo1.setVersion("1.0");
        categoryInfo1.setDescription("Category 1 description");
        categoryInfo1.setLifecycleStatus("Active");
        categoryInfo1.setValidFor(new ValidFor());
        List<SubCategory> subCategory=new ArrayList<>();
        SubCategory subCategory1=new SubCategory();
        subCategory1.setId("Test Category 1");
        subCategory1.setName("Test Category");
        subCategory1.setType("Test Type");
        subCategory1.setHref("https://idte.axiatadigitallabs.com/");
        subCategory1.setVersion("Test Version 1");
        subCategory.add(subCategory1);
        categoryInfo1.setSubCategory(subCategory);
        categoryInfoList.add(categoryInfo1);
        categoryInfoWrapper.setCategoryInfo(categoryInfoList);
        categoryInfoWrapper.setTotalCount(1);

        // Mock the getCategoryInfo method of AdapterClientInterface to return the sample CategoryInfoWrapper
        Mockito.when(adapterClientInterface.getCategoryInfo(anyMap(), anyMap())).thenReturn(categoryInfoWrapper);

        // Call the getCategoryInfo method of CategoryServiceImpl
        CategoryData categoryData = categoryService.getCategoryInfo(offset, limit, id, status);

        // Assert that the CategoryData has the correct count and CategoryInformation list
        assertEquals(1, categoryData.getCount());
        assertEquals(1, categoryData.getCategoryInfo().size());
        assertEquals("1", categoryData.getCategoryInfo().get(0).getId());
        assertEquals("Category 1", categoryData.getCategoryInfo().get(0).getName());
        assertEquals("http://example.com/category/1", categoryData.getCategoryInfo().get(0).getHref());
        assertEquals("1.0", categoryData.getCategoryInfo().get(0).getVersion());
        assertEquals("Category 1 description", categoryData.getCategoryInfo().get(0).getDescription());
        assertEquals("Active", categoryData.getCategoryInfo().get(0).getLifecycleStatus());
        assertNotNull(categoryData.getCategoryInfo().get(0).getValidFor());
        assertNotNull(categoryData.getCategoryInfo().get(0).getSubCategoryId());
    }

    // getCategoryInfo returns CategoryData with empty CategoryInformation list when no categories are found
    @Test
    void test_getCategoryInfo_returnsEmptyCategoryInformationListWhenNoCategoriesFound() {
        // Mock AdapterClientInterface
        AdapterClientInterface adapterClientInterface = Mockito.mock(AdapterClientInterface.class);

        // Create CategoryServiceImpl instance with the mocked AdapterClientInterface
        CategoryServiceImpl categoryService = new CategoryServiceImpl(adapterClientInterface);

        // Create sample data for the test
        String offset = "0";
        String limit = "10";
        String id = null;
        String status = null;

        // Create empty CategoryInfoWrapper
        CategoryInfoWrapper categoryInfoWrapper = new CategoryInfoWrapper();
        categoryInfoWrapper.setCategoryInfo(new ArrayList<>());
        categoryInfoWrapper.setTotalCount(0);

        // Mock the getCategoryInfo method of AdapterClientInterface to return the empty CategoryInfoWrapper
        Mockito.when(adapterClientInterface.getCategoryInfo(anyMap(), anyMap())).thenReturn(categoryInfoWrapper);

        // Call the getCategoryInfo method of CategoryServiceImpl
        CategoryData categoryData = categoryService.getCategoryInfo(offset, limit, id, status);

        // Assert that the CategoryData has an empty CategoryInformation list and count is 0
        assertEquals(0, categoryData.getCount());
        assertTrue(categoryData.getCategoryInfo().isEmpty());
    }
    @Test
    void testSneakyThrows() throws Exception {
        AdapterClientInterface adapterClientInterface = Mockito.mock(AdapterClientInterface.class);

        // Create CategoryServiceImpl instance with the mocked AdapterClientInterface
        CategoryServiceImpl categoryService = new CategoryServiceImpl(adapterClientInterface);
        when( adapterClientInterface.getCategoryInfo(anyMap(),anyMap())).thenThrow(new RuntimeException());
        assertThrows(Exception.class, () -> categoryService.getCategoryInfo(anyString(), anyString(),anyString(),anyString()));
    }

}