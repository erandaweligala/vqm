package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.life_cycle_managment;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class ChangeHistoryResponse {

    private List<ChangeHistoryDto> changeHistory;
}
