package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.resourcespecification;

import lombok.Data;

@Data
public class ResourceSpecRelationship {
    private String id;
    private String href;
    private String name;
    private String relationshipType;
    private String role;

}
