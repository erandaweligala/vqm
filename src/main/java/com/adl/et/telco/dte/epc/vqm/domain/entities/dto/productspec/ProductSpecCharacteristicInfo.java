package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.productspec;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class ProductSpecCharacteristicInfo {
    private Double locationX;
    private Double locationY;
    private List<ProductSpecCharacteristicResponse> productSpecCharacteristic;

}
