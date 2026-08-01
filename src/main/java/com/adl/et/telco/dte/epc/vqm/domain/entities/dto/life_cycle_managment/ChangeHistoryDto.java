package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.life_cycle_managment;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@JsonIgnoreProperties(ignoreUnknown = true)
public class ChangeHistoryDto {

    private String userName;

    private String changedStatus;

    private String oldStatus;

    private String statusReason;

    private LocalDateTime changedDate;
}
