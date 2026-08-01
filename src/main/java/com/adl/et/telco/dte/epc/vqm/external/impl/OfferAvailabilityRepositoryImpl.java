package com.adl.et.telco.dte.epc.vqm.external.impl;

import com.adl.et.telco.dte.epc.vqm.domain.boundary.OfferAvailabilityMetaDataService;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.Channel;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.MarketSegment;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.Place;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.stereotype.Repository;
import org.springframework.data.mongodb.core.query.Query;

import java.util.List;

@Repository
public class OfferAvailabilityRepositoryImpl implements OfferAvailabilityMetaDataService {

    private final MongoTemplate mongoTemplate;

    public OfferAvailabilityRepositoryImpl(MongoTemplate mongoTemplate) {
        this.mongoTemplate = mongoTemplate;
    }


    @Override
    public List<Place> getPlace(String offset, String limit) {
        Query query = createQuery(offset, limit);
        return mongoTemplate.find(query, Place.class);
    }

    @Override
    public List<Channel> getChannel(String offset, String limit) {
        Query query = createQuery(offset, limit);
        return mongoTemplate.find(query, Channel.class);
    }

    @Override
    public List<MarketSegment> getMarketSegment(String offset, String limit) {
        Query query = createQuery(offset, limit);
        return mongoTemplate.find(query, MarketSegment.class);
    }

    private Query createQuery(String offset, String limit) {
        Query query = new Query();

        if (limit != null) {
            query.limit(Integer.parseInt(limit));
        }

        if (offset != null) {
            query.skip(Integer.parseInt(offset));
        }

        return query;
    }
}
