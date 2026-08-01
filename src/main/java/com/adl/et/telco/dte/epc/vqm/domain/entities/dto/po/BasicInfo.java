package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.po;

import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.Category;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class BasicInfo {
    private String id;
    private String name;
    private String version;
    private String lifecycleStatus;
    private String productNumber;
    private ValidFor validFor;
    private String description;
    private Boolean isBundle;
    private Boolean isSellable;
    private Double locationX;
    private Double locationY;
    private ServiceCandidate serviceCandidate;
    private ProductSpecification productSpecification;
    private List<Category> category;
    private ResourceCandidate resourceCandidate;
}
