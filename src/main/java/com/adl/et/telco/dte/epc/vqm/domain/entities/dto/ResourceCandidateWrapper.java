package com.adl.et.telco.dte.epc.vqm.domain.entities.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import java.util.List;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class ResourceCandidateWrapper {
    @JsonProperty("resourceCandidate")
    private List<ResourceCandidate> resourceCandidate;
}
