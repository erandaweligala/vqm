package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.resourcespecification;

import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.ValidFor;
import lombok.Data;

@Data
public class BasicInfo {

    private String name;
    private String description;
    private String category;
    private ValidFor validFor;
}