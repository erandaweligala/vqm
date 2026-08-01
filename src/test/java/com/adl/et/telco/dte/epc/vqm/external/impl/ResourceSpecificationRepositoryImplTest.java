package com.adl.et.telco.dte.epc.vqm.external.impl;

import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.ResourceSpecificationDto;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.resourcespecification.ResourceSpecification;
import com.adl.et.telco.dte.epc.vqm.external.repository.ResourceSpecificationRepositoryInterface;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

class ResourceSpecificationRepositoryImplTest {
    @Mock
    ResourceSpecificationRepositoryInterface resourceSpecificationRepositoryInterface;
    @Mock
    ResourceSpecificationRepositoryImpl resourceSpecificationRepository;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.initMocks(this);
        resourceSpecificationRepository=new ResourceSpecificationRepositoryImpl(resourceSpecificationRepositoryInterface);
    }

    @Test
    void getResourceSpecification() {
        List<ResourceSpecificationDto> resourceSpecificationDtoList=new ArrayList<>();
        ResourceSpecificationDto resourceSpecificationsDto=new ResourceSpecificationDto();
        resourceSpecificationsDto.setId("Test ID 1");
        resourceSpecificationsDto.setName("Test Resource Specifications Dto 1");
        resourceSpecificationsDto.setHref("https://idte.axiatadigitallabs.com/");
        resourceSpecificationsDto.setVersion("Test Version 1");
        resourceSpecificationsDto.setDescription("This Is test Object Only Nothing More");
        resourceSpecificationDtoList.add(resourceSpecificationsDto);
        ResourceSpecificationDto resourceSpecificationsDto2 =new ResourceSpecificationDto();
        resourceSpecificationsDto2.setId("Test ID 1");
        resourceSpecificationsDto2.setName("Test Resource Specifications Dto 1");
        resourceSpecificationsDto2.setHref("https://idte.axiatadigitallabs.com/");
        resourceSpecificationsDto2.setVersion("Test Version 1");
        resourceSpecificationsDto2.setDescription("This Is test Object Only Nothing More");
        resourceSpecificationDtoList.add(resourceSpecificationsDto2);
        when(resourceSpecificationRepositoryInterface.findAll()).thenReturn(resourceSpecificationDtoList);
        List<ResourceSpecification> result=resourceSpecificationRepository.getResourceSpecification();
        for(ResourceSpecification obj : result){
            if(resourceSpecificationsDto.getName().equals(obj.getName())){
                assertEquals(resourceSpecificationsDto.getName(),obj.getName());
                assertEquals(resourceSpecificationsDto.getId(),obj.getId());
                assertEquals(resourceSpecificationsDto.getVersion(),obj.getVersion());
                assertEquals(resourceSpecificationsDto.getDescription(),obj.getDescription());
                assertEquals(resourceSpecificationsDto.getHref(),obj.getHref());
            }else  if(resourceSpecificationsDto2.getName().equals(obj.getName())){
                assertEquals(resourceSpecificationsDto2.getName(),obj.getName());
                assertEquals(resourceSpecificationsDto2.getId(),obj.getId());
                assertEquals(resourceSpecificationsDto2.getVersion(),obj.getVersion());
                assertEquals(resourceSpecificationsDto2.getDescription(),obj.getDescription());
                assertEquals(resourceSpecificationsDto2.getHref(),obj.getHref());
            }
        }
    }
}