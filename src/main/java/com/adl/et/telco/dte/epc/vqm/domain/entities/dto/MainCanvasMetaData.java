package com.adl.et.telco.dte.epc.vqm.domain.entities.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class MainCanvasMetaData {
    private List<Category> category;
    private List<ProductTemplates> productTemplates;
}
