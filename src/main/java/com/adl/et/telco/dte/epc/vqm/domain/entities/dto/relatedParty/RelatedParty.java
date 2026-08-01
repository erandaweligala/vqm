package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.relatedParty;

import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.BaseDTO;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Getter;
import lombok.Setter;

import java.time.OffsetDateTime;
import java.util.List;

@Getter
@Setter
@JsonIgnoreProperties(ignoreUnknown = true)
public class RelatedParty extends BaseDTO {
    private List<TaxExemptionCertificate> taxExemptionCertificate;
    private List<PartyCharacteristic> partyCharacteristic;
    private List<ContactMedium> contactMedium;
    private String aristocraticTitle;
    private String gender;
    private List<Disability> disability;
    private String formattedName;
    private List<IndividualIdentification> individualIdentification;
    private String title;
    private String legalName;
    private String countryOfBirth;
    private String familyName;
    private List<Skill> skill;
    private String deathDate;
    private List<CreditRating> creditRating;
    private String generation;
    private String placeOfBirth;
    private String givenName;
    private String fullName;
    private OffsetDateTime birthDate;
    private List<ExternalReference> externalReference;
    private List<LanguageAbility> languageAbility;
    private String nationality;
    private String preferredGivenName;
    private String familyNamePrefix;
    private String location;
    private String middleName;
    private List<OtherName> otherName;
    private String maritalStatus;
    private String status;
}
