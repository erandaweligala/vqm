package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.productspec;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class ProductSpecificationResponse {
    private BasicInfo basicInfo;
    private RelatedPartiesInfo relatedPartiesInfo;
    private List<BundledProductSpecification> bundledProductSpecification;
    private ServiceSpecificationInfo serviceSpecificationInfo;
    private ResourceSpecificationInfo resourceSpecificationInfo;
    private ProductSpecCharacteristicInfo productSpecCharacteristicInfo;
}
