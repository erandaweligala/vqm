package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.resourcespecification;

import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.ValidFor;
import lombok.Data;

import java.net.URI;
@Data
public class CharacteristicSpecificationRelationship {

    private String atType;

    private String atBaseType;

    private String atSchemaLocation;

    private String relationshipType;

    private String name;

    private String characteristicSpecificationId;

    private URI parentSpecificationHref;

    private ValidFor validFor;

    private String parentSpecificationId;
}
