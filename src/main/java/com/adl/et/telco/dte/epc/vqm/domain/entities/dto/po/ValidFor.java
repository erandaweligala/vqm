package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.po;

import lombok.Getter;
import lombok.Setter;

import java.time.OffsetDateTime;

@Getter
@Setter
public class ValidFor {
    private OffsetDateTime endDateTime;
    private OffsetDateTime startDateTime;
}
