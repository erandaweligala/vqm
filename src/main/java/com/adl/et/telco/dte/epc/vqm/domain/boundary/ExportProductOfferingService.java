package com.adl.et.telco.dte.epc.vqm.domain.boundary;

public interface ExportProductOfferingService {
    byte[] exportProductOffering(String offeringId, String name);
}
