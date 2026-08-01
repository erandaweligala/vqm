package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.getproducttemplates;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class Properties {
    private String name;
    private String type;
}
