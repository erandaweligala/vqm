package com.adl.et.telco.dte.epc.vqm.external.repository;

import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.MetaDataEntity;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories;
import org.springframework.stereotype.Repository;

import java.util.List;

@EntityScan
@EnableMongoRepositories
@Repository
public interface MetaDataMGtRepositoryInterface extends MongoRepository<MetaDataEntity,String> {

    List<MetaDataEntity> findByMetaDataType(String metaDataType);
}
