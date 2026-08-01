package com.adl.et.telco.dte.epc.vqm.external.impl;

import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.ResourceCandidate;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.ResourceCandidateDto;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.ResourceSpecificationsDto;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.data.mongodb.core.MongoTemplate;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

class ResourceCandidateRepositoryImplTest {
    @Mock
    MongoTemplate mongoTemplate;
    @Mock
    ResourceCandidateRepositoryImpl resourceCandidateRepository;
    @BeforeEach
    void setUp() {
        MockitoAnnotations.initMocks(this);
        resourceCandidateRepository=new ResourceCandidateRepositoryImpl(mongoTemplate);
    }

    @Test
    void getResourceCandidate() {
        String resourceSpecificationId="Test resource Specification ID";
        List<ResourceCandidateDto> resourceCandidateDtoList=new ArrayList<>();
        ResourceCandidateDto resourceCandidateDto=new ResourceCandidateDto();
        resourceCandidateDto.setId("Test ID 1");
        resourceCandidateDto.setName("Test resource Candidate Dto 1");
        resourceCandidateDto.setDescription("This Is test Object Only Nothing More");
        resourceCandidateDto.setVersion("Test Version 1");
        resourceCandidateDto.setHref("https://idte.axiatadigitallabs.com/");
        resourceCandidateDto.setLifecycleStatus("Active");
        ResourceSpecificationsDto resourceSpecificationsDto=new ResourceSpecificationsDto();
        resourceSpecificationsDto.setId("Test ID 1");
        resourceSpecificationsDto.setName("Test Resource Specifications Dto 1");
        resourceSpecificationsDto.setHref("https://idte.axiatadigitallabs.com/");
        resourceSpecificationsDto.setVersion("Test Version 1");
        resourceCandidateDto.setResourceSpecification(resourceSpecificationsDto);
        resourceCandidateDtoList.add(resourceCandidateDto);
        ResourceCandidateDto resourceCandidateDto2 =new ResourceCandidateDto();
        resourceCandidateDto2.setId("Test ID 2");
        resourceCandidateDto2.setName("Test resource Candidate Dto 2");
        resourceCandidateDto2.setDescription("This Is test Object Only Nothing More");
        resourceCandidateDto2.setVersion("Test Version 2");
        resourceCandidateDto2.setHref("https://idte.axiatadigitallabs.com/");
        resourceCandidateDto2.setLifecycleStatus("Active");
        ResourceSpecificationsDto resourceSpecificationsDto2 =new ResourceSpecificationsDto();
        resourceSpecificationsDto2.setId("Test ID 2");
        resourceSpecificationsDto2.setName("Test Resource Specifications Dto 2");
        resourceSpecificationsDto2.setHref("https://idte.axiatadigitallabs.com/");
        resourceSpecificationsDto2.setVersion("Test Version 2");
        resourceCandidateDto2.setResourceSpecification(resourceSpecificationsDto2);
        resourceCandidateDtoList.add(resourceCandidateDto2);
        when(mongoTemplate.findAll(ResourceCandidateDto.class)).thenReturn(resourceCandidateDtoList);
        List<ResourceCandidate> result=resourceCandidateRepository.getResourceCandidate(resourceSpecificationId);
        for(ResourceCandidate obj :result){
        if(resourceCandidateDto.getName().equals(obj.getName())){
            assertEquals(resourceCandidateDto.getName(),obj.getName());
            assertEquals(resourceCandidateDto.getId(),obj.getId());
            assertEquals(resourceCandidateDto.getVersion(),obj.getVersion());
            assertEquals(resourceCandidateDto.getDescription(),obj.getDescription());
            assertEquals(resourceCandidateDto.getLifecycleStatus(),obj.getLifecycleStatus());
        }else  if(resourceCandidateDto2.getName().equals(obj.getName())){
            assertEquals(resourceCandidateDto2.getName(),obj.getName());
            assertEquals(resourceCandidateDto2.getId(),obj.getId());
            assertEquals(resourceCandidateDto2.getVersion(),obj.getVersion());
            assertEquals(resourceCandidateDto2.getDescription(),obj.getDescription());
            assertEquals(resourceCandidateDto2.getLifecycleStatus(),obj.getLifecycleStatus());
        }
    }
    }
}