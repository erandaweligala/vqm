package com.adl.et.telco.dte.epc.vqm.domain.service;


import com.adl.et.telco.dte.epc.vqm.application.exception.type.DomainException;
import com.adl.et.telco.dte.epc.vqm.domain.boundary.AdapterClientInterface;
import com.adl.et.telco.dte.epc.vqm.domain.boundary.WorkFlowRepository;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.service_candidate.*;
import com.adl.et.telco.dte.epc.vqm.domain.util.WorkFlowMappingUtils;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;


class ServiceCandidateServiceImplTest {


        // getServiceCandidatesList returns ServiceCandidateData object with totalCount and serviceCandidates fields populated when valid input is provided
        @Test
        void test_getServiceCandidatesList_ValidInput() {
            // Arrange
            String offset = "0";
            String limit = "10";
            String specName = "test";
            String specId = "123";
            String fields = "id,name,description";

            AdapterClientInterface adapterClientInterface = mock(AdapterClientInterface.class);
            ServiceCandidateServiceImpl service = new ServiceCandidateServiceImpl(adapterClientInterface);

            ServiceCandidateDTOWrapper dtoWrapper = new ServiceCandidateDTOWrapper();
            List<ServiceCandidate> candidates = new ArrayList<>();
            ServiceCandidate candidate = new ServiceCandidate();
            candidate.setId("1");
            candidate.setName("Test Candidate");
            candidate.setDescription("Test Description");
            candidate.setLifecycleStatus("Active");
            ServiceSpecification specification = new ServiceSpecification();
            specification.setId("1");
            specification.setName("Test Specification");
            candidate.setServiceSpecification(specification);
            candidates.add(candidate);
            dtoWrapper.setTotalCount(1);
            dtoWrapper.setServiceCandidate(candidates);

            when(adapterClientInterface.getServiceCandidatesList(any(), any())).thenReturn(dtoWrapper);

            // Act
            ServiceCandidateData result = service.getServiceCandidatesList(offset, limit, specName, specId, fields);

            // Assert
            //assertNotNull(result);
            assertEquals(1, result.getTotalCount());
            assertEquals(1, result.getServiceCandidates().size());
            assertEquals("1", result.getServiceCandidates().get(0).getId());
            assertEquals("Test Candidate", result.getServiceCandidates().get(0).getName());
            assertEquals("Active", result.getServiceCandidates().get(0).getLifecycleStatus());
            assertEquals("Test Description", result.getServiceCandidates().get(0).getDescription());
            assertEquals("Test Specification", result.getServiceCandidates().get(0).getSpecificationName());
        }
        @Test
    void test_getServiceCandidatesList_Exception() {
        String offset = "0";
        String limit = "10";
        String specName = "test";
        String specId = "123";
        String fields = "id,name,description";
        AdapterClientInterface adapterClientInterface = mock(AdapterClientInterface.class);
        ServiceCandidateServiceImpl service = new ServiceCandidateServiceImpl(adapterClientInterface);

        ServiceCandidateDTOWrapper dtoWrapper = new ServiceCandidateDTOWrapper();
        List<ServiceCandidate> candidates = new ArrayList<>();
        ServiceCandidate candidate = new ServiceCandidate();
        candidate.setId("1");
        candidate.setName("Test Candidate");
        candidate.setDescription("Test Description");
        candidate.setLifecycleStatus("Active");
        ServiceSpecification specification = new ServiceSpecification();
        specification.setId("1");
        specification.setName("Test Specification");
        candidate.setServiceSpecification(specification);
        candidates.add(candidate);
        dtoWrapper.setTotalCount(1);
        //dtoWrapper.setServiceCandidate(candidates);

        when(adapterClientInterface.getServiceCandidatesList(any(), any())).thenReturn(dtoWrapper);

        // Act
        assertThrows(DomainException.class,()->service.getServiceCandidatesList(offset, limit, specName, specId, fields));
    }


    // getServiceCandidateById returns ServiceCandidateByIdWrapper object with serviceCandidate field populated when valid input is provided
        @Test
        void test_getServiceCandidateById_ValidInput() {
            // Arrange
            String id = "1";

            AdapterClientInterface adapterClientInterface = mock(AdapterClientInterface.class);
            ServiceCandidateServiceImpl service = new ServiceCandidateServiceImpl(adapterClientInterface);

            ServiceCandidateByIdDTO dto = new ServiceCandidateByIdDTO();
            ServiceCandidateById candidate = new ServiceCandidateById();
            candidate.setId("1");
            candidate.setName("Test Candidate");
            candidate.setDescription("Test Description");
            candidate.setStatus("Active");
            candidate.setVersion("1.0");
            ServiceSpecification specification = new ServiceSpecification();
            specification.setId("1");
            specification.setName("Test Specification");
            candidate.setServiceSpecification(specification);
            dto.setServiceCandidate(candidate);

            when(adapterClientInterface.getServiceCandidateById(any(), any())).thenReturn(dto);

            // Act
            ServiceCandidateByIdWrapper result = service.getServiceCandidateById(id);

            // Assert
            assertNotNull(result);
            assertNotNull(result.getServiceCandidate());
            assertEquals("1", result.getServiceCandidate().getId());
            assertEquals("Test Candidate", result.getServiceCandidate().getName());
            assertEquals("Active", result.getServiceCandidate().getStatus());
            assertEquals("Test Description", result.getServiceCandidate().getDescription());
            assertEquals("1.0", result.getServiceCandidate().getVersion());
            assertNotNull(result.getServiceCandidate().getServiceSpecification());
            assertEquals("1", result.getServiceCandidate().getServiceSpecification().getId());
            assertEquals("Test Specification", result.getServiceCandidate().getServiceSpecification().getName());
        }
    @Test
    void testSneakyThrows() throws Exception {

        AdapterClientInterface adapterClientInterface = mock(AdapterClientInterface.class);
        ServiceCandidateServiceImpl service = new ServiceCandidateServiceImpl(adapterClientInterface);
        when(adapterClientInterface.getServiceCandidateById(anyMap(),anyMap())).thenThrow(new RuntimeException());
        when(adapterClientInterface.getServiceCandidatesList(anyMap(),anyMap())).thenThrow(new RuntimeException());
        assertThrows(Exception.class, () ->  service.getServiceCandidateById(anyString()));
        assertThrows(Exception.class, () ->  service.getServiceCandidatesList(anyString(),anyString(),anyString(),anyString(),anyString()));
    }

    }
