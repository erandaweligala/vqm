package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.productoffering;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class Wrapper {
    @JsonProperty("productOfferingInfo")
    private ProductOfferingInfo productOfferingInfo;
}
