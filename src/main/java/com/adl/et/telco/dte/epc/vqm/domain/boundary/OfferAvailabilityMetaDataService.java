package com.adl.et.telco.dte.epc.vqm.domain.boundary;

import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.Channel;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.MarketSegment;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.Place;

import java.util.List;

public interface OfferAvailabilityMetaDataService {

    List<Place> getPlace(String offset, String limit);
    List<Channel> getChannel(String offset, String limit);
    List<MarketSegment> getMarketSegment(String offset, String limit);

}
