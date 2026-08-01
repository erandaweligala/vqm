package com.adl.et.telco.dte.epc.vqm.external.impl;

import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.AlgoType;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.MetaDataEntity;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.PlanType;
import com.adl.et.telco.dte.epc.vqm.external.repository.AlgoTypesRepositoryInterface;
import com.adl.et.telco.dte.epc.vqm.external.repository.MetaDataMGtRepositoryInterface;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

class MetaDataMGtRepositoryImplTest {
    @Mock
    MetaDataMGtRepositoryInterface metaDataMGtRepositoryInterface;
    @Mock
    AlgoTypesRepositoryInterface algoTypesRepositoryInterface;
    @Mock
    MongoTemplate mongoTemplate;
    MetaDataMGtRepositoryImpl metaDataMGtRepository;
    @BeforeEach
    void setUp() {
        MockitoAnnotations.initMocks(this);
        metaDataMGtRepository=new MetaDataMGtRepositoryImpl(metaDataMGtRepositoryInterface,algoTypesRepositoryInterface,mongoTemplate);
    }

    @Test
    void findByMetaDataType() {
        String metaDataType="Test Object";
        List<MetaDataEntity> metaDataEntityList=new ArrayList<>();
        MetaDataEntity metaDataEntity=new MetaDataEntity();
        metaDataEntity.setId("Test ID 1");
        metaDataEntity.setName("Test Meta Data");
        metaDataEntity.setMetaDataType("Test Meta Data Type");
        metaDataEntity.setStatus("Active");
        metaDataEntity.setDescription("This is test Object only nothing more");
        metaDataEntityList.add(metaDataEntity);
        MetaDataEntity metaDataEntity2 =new MetaDataEntity();
        metaDataEntity2.setId("Test ID 2");
        metaDataEntity2.setName("Test Meta Data");
        metaDataEntity2.setMetaDataType("Test Meta Data Type");
        metaDataEntity2.setStatus("Deactivate");
        metaDataEntity2.setDescription("This is test Object only nothing more");
        metaDataEntityList.add(metaDataEntity2);
        when(metaDataMGtRepositoryInterface.findByMetaDataType(metaDataType)).thenReturn(metaDataEntityList);

        List<MetaDataEntity> result=metaDataMGtRepository.findByMetaDataType(metaDataType);
        assertEquals(metaDataEntityList,result);  }
    @Test
    void findByMetaDataTypeNullTest() {
        String metaDataType=null;
        List<MetaDataEntity> metaDataEntityList=new ArrayList<>();
        MetaDataEntity metaDataEntity=new MetaDataEntity();
        metaDataEntity.setId("Test ID 1");
        metaDataEntity.setName("Test Meta Data");
        metaDataEntity.setMetaDataType("Test Meta Data Type");
        metaDataEntity.setStatus("Active");
        metaDataEntity.setDescription("This is test Object only nothing more");
        metaDataEntityList.add(metaDataEntity);
        MetaDataEntity metaDataEntity2 =new MetaDataEntity();
        metaDataEntity2.setId("Test ID 2");
        metaDataEntity2.setName("Test Meta Data");
        metaDataEntity2.setMetaDataType("Test Meta Data Type");
        metaDataEntity2.setStatus("Deactivate");
        metaDataEntity2.setDescription("This is test Object only nothing more");
        metaDataEntityList.add(metaDataEntity2);
        when(metaDataMGtRepositoryInterface.findAll()).thenReturn(metaDataEntityList);
        List<MetaDataEntity> result=metaDataMGtRepository.findByMetaDataType(metaDataType);
        assertEquals(metaDataEntityList,result);
    }

    @Test
    void findAlgoTypes() {
        String name="Test Name";
        Query query = new Query();
        Optional.ofNullable(name).ifPresent(n -> query.addCriteria(Criteria.where("planType.planName").is(n)));
        List<AlgoType> algoTypeEntities=new ArrayList<>();
        AlgoType algoType =new AlgoType();
        algoType.setId("Test ID 1");
        algoType.setName("Test Algo Type Data");
        PlanType planType=new PlanType();
        planType.setId("Test ID 1");
        planType.setPlanName("Test Plan");
        algoType.setPlanType(planType);
        algoType.setStatus("Active");
        algoType.setDescription("This is test Object only nothing more");
        algoTypeEntities.add(algoType);
        AlgoType algoType1 =new AlgoType();
        algoType1.setId("Test ID 2");
        algoType1.setName("Test Algo Type Data");
        algoType1.setPlanType(planType);
        algoType1.setStatus("Deactivate");
        algoType1.setDescription("This is test Object only nothing more");
        algoTypeEntities.add(algoType1);
        when(mongoTemplate.find(query, AlgoType.class)).thenReturn(algoTypeEntities);
        List<AlgoType> result=metaDataMGtRepository.findAlgoTypes(name);
        assertEquals(algoTypeEntities,result);
    }
    @Test
    void findAlgoTypesWithNull() {
        String name=null;
        Query query = new Query();
        List<AlgoType> algoTypeEntities=new ArrayList<>();
        AlgoType algoType =new AlgoType();
        algoType.setId("Test ID 1");
        algoType.setName("Test Algo Type Data");
        PlanType planType=new PlanType();
        planType.setId("Test ID 1");
        planType.setPlanName("Test Plan");
        algoType.setPlanType(planType);
        algoType.setStatus("Active");
        algoType.setDescription("This is test Object only nothing more");
        algoTypeEntities.add(algoType);
        AlgoType algoType1 =new AlgoType();
        algoType1.setId("Test ID 2");
        algoType1.setName("Test Algo Type Data");
        algoType1.setPlanType(planType);
        algoType1.setStatus("Deactivate");
        algoType1.setDescription("This is test Object only nothing more");
        algoTypeEntities.add(algoType1);
        when(algoTypesRepositoryInterface.findAll()).thenReturn(algoTypeEntities);
        List<AlgoType> result=metaDataMGtRepository.findAlgoTypes(name);
        assertEquals(algoTypeEntities,result);
    }
}