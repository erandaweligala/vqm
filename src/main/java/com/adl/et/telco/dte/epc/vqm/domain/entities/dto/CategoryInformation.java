package com.adl.et.telco.dte.epc.vqm.domain.entities.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;

@Data
public class CategoryInformation {

    private String id;
    private String href;
    private String name;
    private String version;
    private String description;
    @JsonProperty("@type")
    private String type;
    @JsonProperty("@baseType")
    private String baseType;
    private String lifecycleStatus;
    private ValidFor  validFor ;
    private List<String> subCategoryId;


}
