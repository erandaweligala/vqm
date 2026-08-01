package com.adl.et.telco.dte.epc.vqm.domain.entities.dto;

import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.productoffering.Attachment;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.productspec.BundledProductSpecification;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.relatedParty.RelatedParty;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.servicespecification.ServiceSpecification;
import lombok.Data;

import java.util.List;

@Data
public class ProductSpecificationDto {
    private String id;
    private String brand;
    private String description;
    private String lastUpdateDate;
    private Boolean isBundle;
    private String name;
    private String lifecycleStatus;
    private String productNumber;
    private String version;
    private Attachment attachment;
    private BundledProductSpecification bundledProductSpecification;
    private List<ProductSpecCharacteristicDto> productSpecCharacteristic;
    private List<ServiceSpecification> serviceSpecification;
    private List<RelatedParty> relatedParty;
}
