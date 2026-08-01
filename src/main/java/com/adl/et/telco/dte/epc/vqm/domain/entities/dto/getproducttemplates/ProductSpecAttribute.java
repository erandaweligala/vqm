package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.getproducttemplates;

import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.po.ValidFor;
import lombok.Data;

@Data
public class ProductSpecAttribute {
    private boolean isDefault;
    private String rangeInterval;
    private String regex;
    private String unitOfMeasure;
    private String valueFrom;
    private String valueTo;
    private String valueType;
    private ValidFor validFor;
    private Object value;
}
