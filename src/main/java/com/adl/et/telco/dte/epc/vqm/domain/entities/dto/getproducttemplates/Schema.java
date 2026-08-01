package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.getproducttemplates;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

import java.util.List;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class Schema {
    private List<Properties> properties;
}
