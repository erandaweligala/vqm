package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.resourcespecification;

import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.ValidFor;
import lombok.Data;

import javax.validation.Valid;
import java.util.List;

@Data
public class FeatureSpecification {

    private String atType;

    private String atBaseType;

    private String atSchemaLocation;

    private String version;

    private String id;

    private Boolean isBundle;

    private ValidFor validFor;

    @Valid
    private List<FeatureSpecificationRelationship> featureSpecRelationship;

    @Valid
    private List<PolicyRef> policyConstraint;

    private Boolean isEnabled;

    @Valid
    private List<CharacteristicSpecification> featureSpecCharacteristic;

    private String name;
}
