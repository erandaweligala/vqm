package com.adl.et.telco.dte.epc.vqm.domain.service;

import com.adl.et.telco.dte.epc.vqm.application.constant.AppConstants;
import com.adl.et.telco.dte.epc.vqm.domain.boundary.AdapterClientInterface;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.resourcecategory.*;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.servicecategory.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyMap;
import static org.mockito.Mockito.*;
import static org.mockito.Mockito.when;

class ServiceCategoryServiceImplTest {
    @Mock
    private AdapterClientInterface adapterClientInterface;

    @InjectMocks
    private ServiceCategoryServiceImpl serviceCategoryService;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.initMocks(this);
    }

    @Test
    void testGetServiceCategoryById() {
        // Mocking adapterClientInterface response
        ServiceCategoryByIdWrapper serviceCategoryByIdWrapper = new ServiceCategoryByIdWrapper();

        ServiceCategoryDTO serviceCategoryDTO = new ServiceCategoryDTO();
        serviceCategoryDTO.setName("Test Resource");
        serviceCategoryDTO.setDescription("Test Description");
        serviceCategoryDTO.setLifecycleStatus("Active");

        serviceCategoryByIdWrapper.setServiceCategory(serviceCategoryDTO);
        when(adapterClientInterface.getServiceCategoryById(anyMap(), anyMap())).thenReturn(serviceCategoryByIdWrapper);

        // Testing getResourceSpecificationById method
        ServiceCategoryByIdResponse response = serviceCategoryService.getServiceCategoryById("1");
        response.getServiceCategory();

        // Verify the returned result
        assertEquals("Test Resource", response.getServiceCategory().getName());
        assertEquals("Test Description", response.getServiceCategory().getDescription());
        assertEquals("Active", response.getServiceCategory().getLifecycleStatus());
    }


    @Test
    void testGetServiceCategoryInfo() {
        // Mocking
        ServiceCategoryInfoWrapper serviceCategoryInfoWrapper  = new ServiceCategoryInfoWrapper();
        serviceCategoryInfoWrapper.setTotalCount("1");
        ServiceCategoryDTO serviceCategoryDTO = new ServiceCategoryDTO();
        serviceCategoryDTO.setId("1");
        serviceCategoryDTO.setDescription("test");
        serviceCategoryDTO.setName("test");
        serviceCategoryDTO.setLifecycleStatus("test");
        serviceCategoryDTO.setIsRoot(true);

        List<ServiceCategoryDTO> serviceCategoryDTOList = new ArrayList<>();
        serviceCategoryDTOList.add(serviceCategoryDTO);

        Map<String, Object> queryParams = new HashMap<>();
        queryParams.put(AppConstants.OFFSET, "0");
        queryParams.put(AppConstants.LIMIT, "10");

        serviceCategoryInfoWrapper.setServiceCategory(serviceCategoryDTOList); // Assuming ResourceCandidate and other necessary classes are properly defined

        when(adapterClientInterface.getServiceCategoryInfo(anyMap(), anyMap()))
                .thenReturn(serviceCategoryInfoWrapper);

        // Test
        ServiceCategoryInfoResponse response = serviceCategoryService.getServiceCategoryInfo("0", "10");

        // Verification
        assertEquals(serviceCategoryInfoWrapper.getServiceCategory().get(0).getName(), response.getResourceCategoryList().get(0).getName());
    }

    @Test
    void testGetResourceCategoryByIdPathParams() {
        // Given
        String id = "123";

        // When
        Map<String, Object> pathParams = serviceCategoryService.getServiceCategoryByIdPathParams(id);

        // Then
        assertEquals(1, pathParams.size());
        assertEquals(id, pathParams.get(AppConstants.ID));
    }

    @Test
    void testGetResourceCandidateQueryParams() {
        // Test
        Map<String, Object> queryParams = serviceCategoryService.getServiceCategoryQueryParams("0", "10");

        // Verification
        assertEquals("0", queryParams.get(AppConstants.OFFSET));
        assertEquals("10", queryParams.get(AppConstants.LIMIT));
    }

}