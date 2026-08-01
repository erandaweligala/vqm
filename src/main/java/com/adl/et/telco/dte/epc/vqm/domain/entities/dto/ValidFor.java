package com.adl.et.telco.dte.epc.vqm.domain.entities.dto;

import lombok.Data;

import java.time.OffsetDateTime;

@Data
public class ValidFor {
    private OffsetDateTime startDateTime;
    private OffsetDateTime endDateTime;
}
