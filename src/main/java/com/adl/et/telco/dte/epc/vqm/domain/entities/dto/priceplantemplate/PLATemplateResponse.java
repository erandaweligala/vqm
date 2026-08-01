package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.priceplantemplate;

import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.BasicInformation;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.MatrixPrice;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

import java.util.List;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class PLATemplateResponse {
    private DisplayInfo displayInfo;
    private List<BasicInformation> basicInformation;
    private List<MatrixPrice> matrixPrice;

}
