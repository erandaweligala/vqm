package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.getproducttemplates;

import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.po.ValidFor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductSpecificationRelationship {
    private String relationshipType;
    private ValidFor validFor;
    private String id;
    private String href;
}
