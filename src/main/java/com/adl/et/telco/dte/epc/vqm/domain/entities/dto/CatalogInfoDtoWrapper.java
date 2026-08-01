package com.adl.et.telco.dte.epc.vqm.domain.entities.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;

@Data
public class CatalogInfoDtoWrapper {
    @JsonProperty("catalogInfo")
    private List<CatalogInfoDto> catalogInfoList;
    private String totalCount;

}
