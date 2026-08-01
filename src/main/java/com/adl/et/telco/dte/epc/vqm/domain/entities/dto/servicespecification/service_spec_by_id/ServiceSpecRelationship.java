package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.servicespecification.service_spec_by_id;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ServiceSpecRelationship {

    private String id;
    private String href;
    private String name;
    private String relationshipType;
    private String role;
}
