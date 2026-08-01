package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.resourcespecification;

import lombok.Data;

import java.net.URI;

@Data
public class TargetResourceSchema {

    private String atType;

    private URI atSchemaLocation;
}
