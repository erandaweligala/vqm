package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.po;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ProductOfferingInfoByIdResponse {
    private BasicInfo basicInfo;
    private DisplayInfo displayInfo;
    private AvailabilityInfo availabilityInfo;
    private Eligibility eligibility;
    private ProductOfferingPriceInfo productOfferingPriceInfo;
    private AttachmentInfo attachmentInfo;
    private ProductOfferingTermInfo productOfferingTermInfo;
    private CharacteristicsInfo characteristicsInfo;
    private BundledProductOfferingInfo bundledProductOfferingInfo;
    private ProductRelationShipInfo productRelationShipInfo;
}
