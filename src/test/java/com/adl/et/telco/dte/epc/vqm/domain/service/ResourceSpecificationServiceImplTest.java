package com.adl.et.telco.dte.epc.vqm.domain.service;

import com.adl.et.telco.dte.epc.vqm.application.constant.AppConstants;
import com.adl.et.telco.dte.epc.vqm.domain.boundary.AdapterClientInterface;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.resourcespecification.GetResourceSpecificationByIdDto;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.ResourceSpecificationByIdWrapper;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.ResourceSpecificationWrapper;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.resourcespecification.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.Mockito.*;


class ResourceSpecificationServiceImplTest {

    @Mock
    private AdapterClientInterface adapterClientInterface;

    @InjectMocks
    private ResourceSpecificationServiceImpl resourceSpecificationService;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.initMocks(this);
    }

    @Test
    void testGetResourceSpecification() {
        // Mocking adapterClientInterface response
        ResourceSpecificationWrapper wrapper = new ResourceSpecificationWrapper();
        wrapper.setTotalCount("5");

        ResourceSpecificationDto resourceSpecificationDto = new ResourceSpecificationDto();

        RelatedPartyRefOrPartyRoleRef relatedParty = new RelatedPartyRefOrPartyRoleRef();
        relatedParty.setRole("role1");

        List<RelatedPartyRefOrPartyRoleRef> relatedPartyList = new ArrayList<>();
        relatedPartyList.add(relatedParty);

        resourceSpecificationDto.setId("1");
        resourceSpecificationDto.setName("Test Resource");
        resourceSpecificationDto.setDescription("Test Description");
        resourceSpecificationDto.setLifecycleStatus("Active");
        resourceSpecificationDto.setRelatedParty(relatedPartyList);

        List<ResourceSpecificationDto> resourceSpecificationDtoList = new ArrayList<>();
        resourceSpecificationDtoList.add(resourceSpecificationDto);

        wrapper.setResourceSpecification(resourceSpecificationDtoList);
        when(adapterClientInterface.getResourceSpecification(anyMap(), anyMap())).thenReturn(wrapper);

        // Testing getResourceSpecification method
        ResourceSpecificationResponse response = resourceSpecificationService.getResourceSpecification("0", "10");
        List<ResourceSpecificationResponseDto> specifications = response.getResourceSpecifications();

        // Verify the returned result
        assertEquals(1, specifications.size());
        assertEquals("1", specifications.get(0).getId());
        assertEquals("Test Resource", specifications.get(0).getName());
        assertEquals("Test Description", specifications.get(0).getDescription());
        assertEquals("Active", specifications.get(0).getStatus());

        // Verify that adapterClientInterface.getResourceSpecification was called
        verify(adapterClientInterface, times(1)).getResourceSpecification(anyMap(), anyMap());
    }

    @Test
    void testGetResourceSpecification_for_null_Specification() {
        // Mocking adapterClientInterface response
        ResourceSpecificationWrapper wrapper = new ResourceSpecificationWrapper();
        wrapper.setTotalCount("10");

        ResourceSpecificationDto resourceSpecificationDto = new ResourceSpecificationDto();

        RelatedPartyRefOrPartyRoleRef relatedParty = new RelatedPartyRefOrPartyRoleRef();
        relatedParty.setRole("role1");

        List<RelatedPartyRefOrPartyRoleRef> relatedPartyList = new ArrayList<>();
        relatedPartyList.add(relatedParty);

        resourceSpecificationDto.setId("1");
        resourceSpecificationDto.setName("Test Resource");
        resourceSpecificationDto.setDescription("Test Description");
        resourceSpecificationDto.setLifecycleStatus("Active");
        resourceSpecificationDto.setRelatedParty(relatedPartyList);

        List<ResourceSpecificationDto> resourceSpecificationDtoList = new ArrayList<>();
        resourceSpecificationDtoList.add(resourceSpecificationDto);

        when(adapterClientInterface.getResourceSpecification(anyMap(), anyMap())).thenReturn(wrapper);

        // Testing getResourceSpecification method
        ResourceSpecificationResponse response = resourceSpecificationService.getResourceSpecification("0", "10");
        List<ResourceSpecificationResponseDto> specifications = response.getResourceSpecifications();

        // Verify the returned result
        assertEquals(0, specifications.size());
       /* assertEquals("1", specifications.get(0).getId());
        assertEquals("Test Resource", specifications.get(0).getName());
        assertEquals("Test Description", specifications.get(0).getDescription());
        assertEquals("Active", specifications.get(0).getStatus());*/

        // Verify that adapterClientInterface.getResourceSpecification was called
        verify(adapterClientInterface, times(1)).getResourceSpecification(anyMap(), anyMap());
    }

    @Test
    void testGetResourceSpecification_for_empty_RelatedParty() {
        // Mocking adapterClientInterface response
        ResourceSpecificationWrapper wrapper = new ResourceSpecificationWrapper();
        wrapper.setTotalCount("2");

        ResourceSpecificationDto resourceSpecificationDto = new ResourceSpecificationDto();
        resourceSpecificationDto.setId("1");
        resourceSpecificationDto.setName("Test Resource");
        resourceSpecificationDto.setDescription("Test Description");
        resourceSpecificationDto.setLifecycleStatus("Active");
        resourceSpecificationDto.setRelatedParty(new ArrayList<>());

        List<ResourceSpecificationDto> resourceSpecificationDtoList = new ArrayList<>();
        resourceSpecificationDtoList.add(resourceSpecificationDto);

        wrapper.setResourceSpecification(resourceSpecificationDtoList);
        when(adapterClientInterface.getResourceSpecification(anyMap(), anyMap())).thenReturn(wrapper);

        // Testing getResourceSpecification method
        ResourceSpecificationResponse response = resourceSpecificationService.getResourceSpecification("0", "10");
        List<ResourceSpecificationResponseDto> specifications = response.getResourceSpecifications();

        // Verify the returned result
        assertEquals(1, specifications.size());
        assertEquals("1", specifications.get(0).getId());
        assertEquals("Test Resource", specifications.get(0).getName());
        assertNull(specifications.get(0).getRole());

        // Verify that adapterClientInterface.getResourceSpecification was called
        verify(adapterClientInterface, times(1)).getResourceSpecification(anyMap(), anyMap());
    }

    @Test
    void testGetResourceSpecificationById() {
        // Mocking adapterClientInterface response
        ResourceSpecificationByIdWrapper resourceSpecificationByIdWrapper = new ResourceSpecificationByIdWrapper();

        GetResourceSpecificationByIdDto getResourceSpecificationByIdDto = new GetResourceSpecificationByIdDto();
        getResourceSpecificationByIdDto.setName("Test Resource");
        getResourceSpecificationByIdDto.setDescription("Test Description");
        getResourceSpecificationByIdDto.setLifecycleStatus("Active");

        ResourceSpecificationRelationship resourceSpecificationRelationship = new ResourceSpecificationRelationship();
        resourceSpecificationRelationship.setId("1");
        resourceSpecificationRelationship.setName("test1");

        List<ResourceSpecificationRelationship> resourceSpecificationRelationshipList = new ArrayList<>();
        resourceSpecificationRelationshipList.add(resourceSpecificationRelationship);

        getResourceSpecificationByIdDto.setResourceSpecRelationship(resourceSpecificationRelationshipList);

        resourceSpecificationByIdWrapper.setResourceSpecification(getResourceSpecificationByIdDto);
        when(adapterClientInterface.getResourceSpecificationById(anyMap(), anyMap())).thenReturn(resourceSpecificationByIdWrapper);

        // Testing getResourceSpecificationById method
        ResourceSpecificationByIdResponse response = resourceSpecificationService.getResourceSpecificationById("1");
        ResourceSpecificationByIdResponseDto specifications = response.getResourceSpecification();

        // Verify the returned result
        assertEquals("Test Resource", specifications.getName());
        assertEquals("Test Description", specifications.getDescription());
        assertEquals("Active", specifications.getLifecycleStatus());

        // Verify that adapterClientInterface.getResourceSpecificationById was called
        verify(adapterClientInterface, times(1)).getResourceSpecificationById(anyMap(), anyMap());
    }

    @Test
    void testGetResourceSpecificationByIdPathParams() {
        // Given
        String id = "123";

        // When
        ResourceSpecificationServiceImpl service = new ResourceSpecificationServiceImpl(null); // Passing null for adapterClientInterface as it's not used in this method
        Map<String, Object> pathParams = service.getResourceSpecificationByIdPathParams(id);

        // Then
        assertEquals(1, pathParams.size());
        assertEquals(id, pathParams.get(AppConstants.ID));
    }

    @Test
    void testGetResourceSpecificationQueryParams() {
        // Create an instance of ResourceSpecificationServiceImpl
        ResourceSpecificationServiceImpl service = new ResourceSpecificationServiceImpl(null); // Pass null for AdapterClientInterface as it's not used in this test

        // Define test data
        String expectedOffset = "0";
        String expectedLimit = "10";

        // Call the method under test
        Map<String, Object> queryParams = service.getResourceSpecificationQueryParams(expectedOffset, expectedLimit);

        // Assert the result
        assertEquals(expectedOffset, queryParams.get("offset"));
        assertEquals(expectedLimit, queryParams.get("limit"));
        assertNull(queryParams.get("fields"));
    }
}
