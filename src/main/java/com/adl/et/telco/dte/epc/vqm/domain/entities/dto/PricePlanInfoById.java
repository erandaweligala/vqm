package com.adl.et.telco.dte.epc.vqm.domain.entities.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

import java.util.List;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class PricePlanInfoById {

    private String id;
    private String name;
    private String type;
    private String planType;
    private RateType rateType;
    private String description;
    private String version;
    private ValidFor validFor;
    private List<BasicInformation> basicInfo;
    private List<MatrixPrice> matrixPrice;


}
