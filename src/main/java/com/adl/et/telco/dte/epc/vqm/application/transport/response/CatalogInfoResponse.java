package com.adl.et.telco.dte.epc.vqm.application.transport.response;

import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.ValidFor;
import lombok.Data;
@Data
public class CatalogInfoResponse {
    private String id;
    private String name;
    private String catalogType;
    private String lifecycleStatus;
    private ValidFor validFor;
}
