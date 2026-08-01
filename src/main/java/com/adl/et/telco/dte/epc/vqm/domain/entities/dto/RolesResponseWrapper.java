package com.adl.et.telco.dte.epc.vqm.domain.entities.dto;

import lombok.Data;
import java.util.List;

@Data
public class RolesResponseWrapper {

    private List<Roles> relatedParty;
}
