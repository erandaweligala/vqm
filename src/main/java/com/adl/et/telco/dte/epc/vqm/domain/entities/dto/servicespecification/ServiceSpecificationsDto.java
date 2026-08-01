package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.servicespecification;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class ServiceSpecificationsDto {

    private String name;
    private String description;
    private String id;
    private String version;
    private List<ServiceSpecRelationship> serviceSpecRelationship;



}
