package com.adl.et.telco.dte.epc.vqm.domain.entities.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class MetaDataEntityWrapper {

    private List<MetaDataResponseDTO> metaDataTypes;

}
