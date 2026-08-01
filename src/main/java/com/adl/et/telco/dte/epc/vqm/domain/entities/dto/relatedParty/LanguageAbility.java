package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.relatedParty;

import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.BaseDTO;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@JsonIgnoreProperties(ignoreUnknown = true)
public class LanguageAbility extends BaseDTO {
    private String readingProficiency;
    private String writingProficiency;
    private String isFavouriteLanguage;
    private String speakingProficiency;
    private String listeningProficiency;
    private String languageCode;
    private String languageName;
}
