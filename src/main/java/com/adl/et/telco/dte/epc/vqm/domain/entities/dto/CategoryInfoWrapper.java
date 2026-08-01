package com.adl.et.telco.dte.epc.vqm.domain.entities.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;


import java.util.List;

@Data
public class CategoryInfoWrapper {


    @JsonProperty("category")
    private List<CategoryInfo> categoryInfo;
    private Object totalCount;

}
