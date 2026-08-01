package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.productoffering;

import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.po.Size;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.po.ValidFor;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Attachment {
    private String id;
    private String href;
    private String attachmentType;
    private String content;
    private String description;
    private String mimeType;
    private String name;
    private String url;
    private Size size;
    private ValidFor validFor;
    @JsonProperty("@baseType")
    private String baseType;
    @JsonProperty("@referredType")
    private String referredType;
    @JsonProperty("@schemaLocation")
    private String schemaLocation;
    @JsonProperty("@type")
    private String type;
}
