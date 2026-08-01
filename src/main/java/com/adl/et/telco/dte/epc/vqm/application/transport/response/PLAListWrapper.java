package com.adl.et.telco.dte.epc.vqm.application.transport.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class PLAListWrapper {
    @JsonProperty("PLATemplate")
    private PLAListResponse plaTemplate;
}
