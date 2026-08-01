package com.adl.et.telco.dte.epc.vqm.application.transport.response;

import lombok.Data;
import java.util.List;

@Data
public class CatalogInfoResponseWrapper {
    private List<CatalogInfoResponse> catalogInfo;
}
