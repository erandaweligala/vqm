package com.adl.et.telco.dte.epc.vqm.external.impl;

import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.*;
import com.adl.et.telco.dte.epc.vqm.external.repository.AlgoTypesRepositoryInterface;
import com.adl.et.telco.dte.epc.vqm.external.repository.MetaDataMGtRepositoryInterface;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.stereotype.Repository;

import org.springframework.data.mongodb.core.query.Query;

import java.util.List;
import java.util.Optional;

@Repository
public class MetaDataMGtRepositoryImpl {

    private final MetaDataMGtRepositoryInterface metaDataMGtRepositoryInterface;
    private final AlgoTypesRepositoryInterface algoTypesRepositoryInterface;
    private final MongoTemplate mongoTemplate;

    private static final Logger LOGGER = LogManager.getLogger(MetaDataMGtRepositoryImpl.class);

    public MetaDataMGtRepositoryImpl(MetaDataMGtRepositoryInterface metaDataMGtRepositoryInterface, AlgoTypesRepositoryInterface algoTypesRepositoryInterface, MongoTemplate mongoTemplate) {
        this.metaDataMGtRepositoryInterface = metaDataMGtRepositoryInterface;
        this.algoTypesRepositoryInterface = algoTypesRepositoryInterface;
        this.mongoTemplate = mongoTemplate;
    }


    public List<MetaDataEntity> findByMetaDataType(String metaDataType) {

        List<MetaDataEntity> metaDataEntities;

        if (metaDataType != null && !metaDataType.isEmpty()) {
            metaDataEntities = metaDataMGtRepositoryInterface.findByMetaDataType(metaDataType);
        } else {
            metaDataEntities = metaDataMGtRepositoryInterface.findAll();
        }

        return metaDataEntities;
    }


    public List<AlgoType> findAlgoTypes(String name) {

        Query query = new Query();
        Optional.ofNullable(name).ifPresent(n -> query.addCriteria(Criteria.where("planType.planName").is(n)));

        List<AlgoType> algoTypeEntities;

        if (name != null) {
            algoTypeEntities = mongoTemplate.find(query, AlgoType.class);
        } else {
            algoTypeEntities = algoTypesRepositoryInterface.findAll();
        }


        LOGGER.info("request completed in RepoImpl");


        return algoTypeEntities;

    }


}

