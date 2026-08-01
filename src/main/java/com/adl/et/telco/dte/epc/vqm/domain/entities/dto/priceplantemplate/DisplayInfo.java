package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.priceplantemplate;

import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.po.ValidFor;
import lombok.Data;


@Data
public class DisplayInfo {
    private Double locationX;
    private Double locationY;
    private String id;
    private String priceType;
    private String algoType;
    private String name;
    private String description;
    private ValidFor validFor;

}
