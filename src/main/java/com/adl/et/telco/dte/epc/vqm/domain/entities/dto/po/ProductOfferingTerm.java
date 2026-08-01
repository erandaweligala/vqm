package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.po;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductOfferingTerm {
    private String description;
    private String name;
    private Duration duration;
    private ValidFor validFor;
    private String type;
}
