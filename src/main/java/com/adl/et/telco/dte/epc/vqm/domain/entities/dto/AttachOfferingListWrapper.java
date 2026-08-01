package com.adl.et.telco.dte.epc.vqm.domain.entities.dto;

import com.adl.et.telco.dte.epc.vqm.application.transport.response.AttachOfferingResponse;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;

@Data
public class AttachOfferingListWrapper {

    private List<AttachOfferingList> attachOfferingList;


}
