package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.productoffering;

import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.Category;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.ProductOfferingPriceInfo;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.ProductSpecificationDto;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.ResourceCandidate;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.ServiceCandidate;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.relatedParty.RelatedParty;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.servicespecification.ServiceSpecification;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@JsonIgnoreProperties(ignoreUnknown = true)
public class ProductOfferingExportDataModel {
    private ProductOfferingInfo productOffering;
    private List<Category> category;
    private Object valueType;
    private List<ProductOfferingPriceInfo> productOfferingPrice;
    private List<ProductOfferingPrice> PLATemplate;
    private ProductSpecificationDto productTemplate;
    private List<ServiceSpecification> serviceSpecification;
    private List<RelatedParty> relatedParty;
    private List<ResourceCandidate> resourceCandidate;
    private List<ServiceCandidate> serviceCandidate;
}
