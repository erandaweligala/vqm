package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.po;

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
}
