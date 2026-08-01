package com.adl.et.telco.dte.epc.vqm.domain.service;

import com.adl.et.telco.dte.epc.vqm.application.constant.AppConstants;
import com.adl.et.telco.dte.epc.vqm.domain.boundary.AdapterClientInterface;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.ResourceCandidate;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.ResourceCandidateInfoWrapper;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.resourcecandidate.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyMap;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class ResourceCandidateServiceImplTest {

    @Mock
    private AdapterClientInterface adapterClientInterface;

    private ResourceCandidateServiceImpl resourceCandidateService;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.initMocks(this);
        resourceCandidateService = new ResourceCandidateServiceImpl(adapterClientInterface);
    }

    @Test
    void testGetResourceCandidateById() {
        // Mocking data
        String id = "exampleId";
        ResourceCandidateByIdWrapper wrapper = new ResourceCandidateByIdWrapper();
        ResourceCandidate resourceCandidate = new ResourceCandidate();

        ResourceCandidateDTO resourceCandidateDTO = new ResourceCandidateDTO();
        resourceCandidateDTO.setId("1");

        wrapper.setResourceCandidate(resourceCandidateDTO);
        // Set up your resourceCandidate mock data here...

        // Stubbing the behavior of getResourceCandidateById method
        when(adapterClientInterface.getResourceCandidateById(any(), any())).thenReturn(wrapper);

        // Call the method
        ResourceCandidateByIdResponse response = resourceCandidateService.getResourceCandidateById(id);

        assertEquals("1", response.getResourceCandidate().getId());
    }


    @Test
    void testGetResourceCandidateInfo() {
        // Mocking
        ResourceCandidateInfoWrapper resourceCandidateInfoWrapper  = new ResourceCandidateInfoWrapper();
        ResourceCandidateDTO resourceCandidateDTO = new ResourceCandidateDTO();

        List<ResourceCandidateDTO> resourceCandidateDTOList = new ArrayList<>();
        resourceCandidateDTOList.add(resourceCandidateDTO);

        Map<String, Object> queryParams = new HashMap<>();
        queryParams.put(AppConstants.OFFSET, "0");
        queryParams.put(AppConstants.LIMIT, "10");

        resourceCandidateInfoWrapper.setResourceCandidate(resourceCandidateDTOList); // Assuming ResourceCandidate and other necessary classes are properly defined
        resourceCandidateInfoWrapper.setTotalCount("3");

        when(adapterClientInterface.getResourceCandidateInfo(new HashMap<>(), queryParams))
                .thenReturn(resourceCandidateInfoWrapper);

        // Test
        ResourceCandidateInfoResponse response = resourceCandidateService.getResourceCandidateInfo("0", "10");

        // Verification
        assertEquals(resourceCandidateInfoWrapper.getResourceCandidate(), response.getResourceCandidate());
    }

    @Test
    void testGetResourceCandidateList() {
        // Mocking
        String offset = "0";
        String limit = "10";
        String specName = "specName";
        String specId = "specId";
        String fields = "fields";

        ResourceCandidateDTOWrapper mockWrapper = new ResourceCandidateDTOWrapper();
        // Mock the wrapper's methods as needed
        mockWrapper.setResourceCandidate(new ArrayList<>()); // Set mock data
        mockWrapper.setTotalCount(5); // Mock total count

        when(adapterClientInterface.getResourceCandidatesList(anyMap(), anyMap())).thenReturn(mockWrapper);

        ResourceCandidateListBySpecResponse response = resourceCandidateService.getResourceCandidatesList(offset, limit, specName, specId, fields);

        assertEquals(mockWrapper.getResourceCandidate(), response.getResourceCandidate());
        assertEquals(mockWrapper.getTotalCount(), response.getTotalCount());

        ArgumentCaptor<Map<String, Object>> queryParamsCaptor = ArgumentCaptor.forClass(Map.class);
        verify(adapterClientInterface).getResourceCandidatesList(anyMap(), queryParamsCaptor.capture());

        Map<String, Object> capturedQueryParams = queryParamsCaptor.getValue();
        assertEquals(offset, capturedQueryParams.get(AppConstants.OFFSET));
        assertEquals(limit, capturedQueryParams.get(AppConstants.LIMIT));
        assertEquals(specId, capturedQueryParams.get(AppConstants.SPECID));
        assertEquals(specName, capturedQueryParams.get(AppConstants.SPEC_NAME));
    }

    @Test
    void testGetResourceCandidateQueryParams() {
        // Test
        Map<String, Object> queryParams = resourceCandidateService.getResourceCandidateQueryParams("0", "10");

        // Verification
        assertEquals("0", queryParams.get(AppConstants.OFFSET));
        assertEquals("10", queryParams.get(AppConstants.LIMIT));
    }
}