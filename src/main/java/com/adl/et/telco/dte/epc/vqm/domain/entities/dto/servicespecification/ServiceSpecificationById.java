package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.servicespecification;

import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.ValidFor;
import lombok.Getter;
import lombok.Setter;


import java.util.List;

@Getter
@Setter
public class ServiceSpecificationById {

    private String id;
    private String href;
    private String name;
    private String description;
    private String status;
    private ValidFor validFor;
    private ServiceSpecRelationship serviceSpecRelationship;
    private List<SpecCharacteristic> specCharacteristic;


}
