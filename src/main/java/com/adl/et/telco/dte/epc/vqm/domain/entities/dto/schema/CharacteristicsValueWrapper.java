package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.schema;

import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.ProductSpecCharacteristicValue;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class CharacteristicsValueWrapper {
    List<ProductSpecCharacteristicValue> productSpecCharacteristicValue;
}
