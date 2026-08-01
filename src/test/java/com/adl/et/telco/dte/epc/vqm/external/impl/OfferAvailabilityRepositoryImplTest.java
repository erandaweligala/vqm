package com.adl.et.telco.dte.epc.vqm.external.impl;

import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.Channel;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.MarketSegment;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.Place;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Query;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

class OfferAvailabilityRepositoryImplTest {
    @Mock
    MongoTemplate mongoTemplate;
    @Mock
    OfferAvailabilityRepositoryImpl offerAvailabilityRepository;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.initMocks(this);
        offerAvailabilityRepository=new OfferAvailabilityRepositoryImpl(mongoTemplate);
    }

    @Test
    void getPlace() {
        String offset="5";
        String limit="10";
        Query query = new Query();
        query.limit(10);
        query.skip(5);
        List<Place> placeList=new ArrayList<>();
        Place place=new Place();
        place.setId("Test ID 1");
        place.setName("Test Place");
        place.setVersion("Test Version 1");
        place.setDescription("This is test Object only nothing more");
        place.setLifecycleStatus("Active life cycle");
        placeList.add(place);
        Place place2 =new Place();
        place2.setId("Test ID 1");
        place2.setName("Test Place");
        place2.setVersion("Test Version 1");
        place2.setDescription("This is test Object only nothing more");
        place2.setLifecycleStatus("Active life cycle");
        placeList.add(place2);
        when(mongoTemplate.find(query, Place.class)).thenReturn(placeList);
        List<Place> result=offerAvailabilityRepository.getPlace(offset,limit);
        assertEquals(placeList,result);
    }

    @Test
    void getChannel() {
        String offset="5";
        String limit="10";
        Query query = new Query();
        query.limit(10);
        query.skip(5);
        List<Channel> channelList =new ArrayList<>();
        Channel channel =new Channel();
        channel.setId("Test ID 1");
        channel.setName("Test Channel");
        channel.setVersion("Test Version 1");
        channel.setDescription("This is test Object only nothing more");
        channel.setLifecycleStatus("Active life cycle");
        channelList.add(channel);
        Channel channel2 =new Channel();
        channel2.setId("Test ID 1");
        channel2.setName("Test Channel");
        channel2.setVersion("Test Version 1");
        channel2.setDescription("This is test Object only nothing more");
        channel2.setLifecycleStatus("Active life cycle");
        channelList.add(channel2);
        when(mongoTemplate.find(query, Channel.class)).thenReturn(channelList);
        List<Channel> result=offerAvailabilityRepository.getChannel(offset,limit);
        assertEquals(channelList,result);
    }

    @Test
    void getMarketSegment() {
        String offset="5";
        String limit="10";
        Query query = new Query();
        query.limit(10);
        query.skip(5);
        List<MarketSegment> marketSegmentList =new ArrayList<>();
        MarketSegment marketSegment =new MarketSegment();
        marketSegment.setId("Test ID 1");
        marketSegment.setName("Test Market Segment");
        marketSegment.setVersion("Test Version 1");
        marketSegment.setDescription("This is test Object only nothing more");
        marketSegment.setLifecycleStatus("Active life cycle");
        marketSegmentList.add(marketSegment);
        MarketSegment marketSegment2 =new MarketSegment();
        marketSegment2.setId("Test ID 1");
        marketSegment2.setName("Test Market Segment");
        marketSegment2.setVersion("Test Version 1");
        marketSegment2.setDescription("This is test Object only nothing more");
        marketSegment2.setLifecycleStatus("Active life cycle");
        marketSegmentList.add(marketSegment2);
        when(mongoTemplate.find(query, MarketSegment.class)).thenReturn(marketSegmentList);
        List<MarketSegment> result=offerAvailabilityRepository.getMarketSegment(offset,limit);
        assertEquals(marketSegmentList,result);
    }
}