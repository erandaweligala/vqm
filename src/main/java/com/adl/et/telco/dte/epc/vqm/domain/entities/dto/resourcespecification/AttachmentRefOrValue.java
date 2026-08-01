package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.resourcespecification;

import lombok.Data;

@Data
public class AttachmentRefOrValue {
    private String atType;

    private String atBaseType;

    private String atSchemaLocation;

    private String id;

    private String href;

    private String name;

    private String atReferredType;

    private String description;

    private String url;
}
