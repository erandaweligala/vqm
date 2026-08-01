package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.po;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class AttachmentInfo {
    private Double locationX;
    private Double locationY;
    private List<Attachment> attachment;
}
