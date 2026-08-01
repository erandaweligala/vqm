package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.productoffering;

import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.po.ProductSpecCharacteristicValue;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.po.ProductSpecification;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.po.ValidFor;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class ProdSpecCharValueUse {
    @JsonProperty("@baseType")
    private String baseType;
    @JsonProperty("@schemaLocation")
    private String schemaLocation;
    @JsonProperty("@type")
    private String type;
    private String charType;
    private String description;
    private long maxCardinality;
    private long minCardinality;
    private String name;
    private List<ProductSpecCharacteristicValue> productSpecCharacteristicValue;
    private ProductSpecification productSpecification;
    private ValidFor validFor;
    private String valueType;

}
