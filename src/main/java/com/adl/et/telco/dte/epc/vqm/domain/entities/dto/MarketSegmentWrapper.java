package com.adl.et.telco.dte.epc.vqm.domain.entities.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;

@Data
public class MarketSegmentWrapper {

    @JsonProperty("marketSegment")
    public List<MarketSegment> marketSegmentList;
}
