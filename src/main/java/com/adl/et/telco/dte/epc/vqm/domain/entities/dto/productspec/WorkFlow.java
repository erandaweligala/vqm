package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.productspec;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@JsonIgnoreProperties(ignoreUnknown = true)
public class WorkFlow {
    private String id;
    private String name;
    private String description;
    private Object value;
}
