package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.servicespecification;

import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.ValidFor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ServiceSpecifications {


    private String id;
    private String href;
    private String name;
    private String description;
    private String status;
    private String role;
    private ValidFor validFor;
}
