package com.adl.et.telco.dte.epc.vqm.domain.entities.dto;


import lombok.Data;

import java.util.List;

@Data
public class PricePlanInformation {
    private String id;
    private String name;
    private String algoType;
    private String typeId;
    private String planType;
    private String rateType;
    private String description;
    private String version;
    private ValidFor validFor;
    private List<BasicInformation> basicInfo;
    private List<MatrixPrice> matrixPrice;
}
