package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.servicespecification.service_spec_by_id;

import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.ValidFor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CharacteristicValueSpecification {


    private Boolean isDefault;
    private String valueType;
    private ValidFor validFor;
    private Object value;

}
