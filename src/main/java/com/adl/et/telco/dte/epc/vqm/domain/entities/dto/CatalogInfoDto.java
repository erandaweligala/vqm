package com.adl.et.telco.dte.epc.vqm.domain.entities.dto;

import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.catalog.RelatedParty;
import lombok.Data;

import java.util.List;

@Data
public class CatalogInfoDto {
    private String id;
    private String name;
    private String catalogType;
    private String description;
    private String lifecycleStatus;
    private ValidFor validFor;
    private List<RelatedParty> relatedParty;
    private List<Category> category;
}
