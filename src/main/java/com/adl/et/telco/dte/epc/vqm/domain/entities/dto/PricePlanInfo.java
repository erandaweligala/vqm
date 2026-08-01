package com.adl.et.telco.dte.epc.vqm.domain.entities.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

import java.util.List;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class PricePlanInfo {
    private String id;
    private String algoType;
    private List<BasicInformation> basicInfo;
    private List<MatrixPrice> matrixPrice;
}
