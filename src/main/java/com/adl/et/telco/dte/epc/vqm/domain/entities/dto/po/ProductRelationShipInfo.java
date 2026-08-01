package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.po;

import lombok.Data;

import java.util.List;

@Data
public class ProductRelationShipInfo {
    private Double locationX;
    private Double locationY;
    private List<ProductRelationShip> relationShipList;
}
