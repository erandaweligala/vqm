package com.adl.et.telco.dte.epc.vqm.domain.service;

import com.adl.et.telco.dte.epc.vqm.application.constant.AppConstants;
import com.adl.et.telco.dte.epc.vqm.domain.boundary.AdapterClientInterface;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.resourcecategory.*;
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

class ResourceCategoryServiceImplTest {

    @Mock
    private AdapterClientInterface adapterClientInterface;

    @InjectMocks
    private ResourceCategoryServiceImpl resourceCategoryService;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.initMocks(this);
    }

    @Test
    void testGetResourceCategoryById() {
        // Mocking adapterClientInterface response
        ResourceCategoryByIdWrapper resourceCategoryByIdWrapper = new ResourceCategoryByIdWrapper();

        ResourceCategoryDTO resourceCategoryDTO = new ResourceCategoryDTO();
        resourceCategoryDTO.setName("Test Resource");
        resourceCategoryDTO.setDescription("Test Description");
        resourceCategoryDTO.setLifecycleStatus("Active");

        resourceCategoryByIdWrapper.setResourceCategory(resourceCategoryDTO);
        when(adapterClientInterface.getResourceCategoryById(anyMap(), anyMap())).thenReturn(resourceCategoryByIdWrapper);

        // Testing getResourceSpecificationById method
        ResourceCategoryByIdResponse response = resourceCategoryService.getResourceCategoryById("1");
        response.getResourceCategory();

        // Verify the returned result
        assertEquals("Test Resource", response.getResourceCategory().getName());
        assertEquals("Test Description", response.getResourceCategory().getDescription());
        assertEquals("Active", response.getResourceCategory().getLifecycleStatus());

        // Verify that adapterClientInterface.getResourceSpecificationById was called
        verify(adapterClientInterface, times(1)).getResourceCategoryById(anyMap(), anyMap());
    }


    @Test
    void testGetResourceCategoryInfo() {
        // Mocking
        ResourceCategoryInfoWrapper resourceCategoryInfoWrapper  = new ResourceCategoryInfoWrapper();
        resourceCategoryInfoWrapper.setTotalCount("1");
        ResourceCategoryDTO resourceCategoryDTO = new ResourceCategoryDTO();
        resourceCategoryDTO.setId("1");
        resourceCategoryDTO.setDescription("test");
        resourceCategoryDTO.setName("test");
        resourceCategoryDTO.setLifecycleStatus("test");
        resourceCategoryDTO.setIsRoot(true);

        List<ResourceCategoryDTO> resourceCategoryDTOList = new ArrayList<>();
        resourceCategoryDTOList.add(resourceCategoryDTO);

        Map<String, Object> queryParams = new HashMap<>();
        queryParams.put(AppConstants.OFFSET, "0");
        queryParams.put(AppConstants.LIMIT, "10");

        resourceCategoryInfoWrapper.setResourceCategory(resourceCategoryDTOList); // Assuming ResourceCandidate and other necessary classes are properly defined

        when(adapterClientInterface.getResourceCategoryInfo(anyMap(), anyMap()))
                .thenReturn(resourceCategoryInfoWrapper);

        // Test
        ResourceCategoryInfoResponse response = resourceCategoryService.getResourceCategoryInfo("0", "10");

        // Verification
        assertEquals(resourceCategoryInfoWrapper.getResourceCategory().get(0).getName(), response.getResourceCategoryList().get(0).getName());
    }

    @Test
    void testGetResourceCategoryByIdPathParams() {
        // Given
        String id = "123";

        // When
        Map<String, Object> pathParams = resourceCategoryService.getResourceCategoryByIdPathParams(id);

        // Then
        assertEquals(1, pathParams.size());
        assertEquals(id, pathParams.get(AppConstants.ID));
    }

    @Test
    void testGetResourceCandidateQueryParams() {
        // Test
        Map<String, Object> queryParams = resourceCategoryService.getResourceCategoryQueryParams("0", "10");

        // Verification
        assertEquals("0", queryParams.get(AppConstants.OFFSET));
        assertEquals("10", queryParams.get(AppConstants.LIMIT));
    }

}