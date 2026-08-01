package com.adl.et.telco.dte.epc.vqm.domain.entities.dto;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.mongodb.core.mapping.Document;

@Getter
@Setter
@Document(collection = "places")
public class Place {

    private String id;

    private String description;
    private String lifecycleStatus;
    private String name;
    private String version;
}



