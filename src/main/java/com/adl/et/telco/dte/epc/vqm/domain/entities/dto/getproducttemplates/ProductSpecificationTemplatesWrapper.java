package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.getproducttemplates;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class ProductSpecificationTemplatesWrapper {
    private String count;
    @JsonProperty("productSpecification")
    private List<ProductSpecificationTmf> productSpecification;
}
