package com.adl.et.telco.dte.epc.vqm.domain.entities.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class OfferAvailability {
   private List<Place> place;
   private List<Channel> channel;
   private List<MarketSegment> marketSegment;
}
