package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.relatedParty;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@JsonIgnoreProperties(ignoreUnknown = true)
public class Skill {
    private String skillName;
    private String evaluatedLevel;
    private String skillCode;
    private String comment;
}
