package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.po;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class AvailabilityInfo {
    private Double locationX;
    private Double locationY;
    private List<Channel> channel;
    private List<MarketSegment> marketSegment;
    private List<Place> place;
}
