package com.adl.et.telco.dte.epc.vqm.domain.entities.dto;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.mongodb.core.mapping.Document;

import javax.persistence.Id;

@Getter
@Setter
@Document(collection = "resourceSpecifications")
public class ResourceSpecificationDto {

    @Id
    private String id;
    private String name;
    private String href;
    private String description;
    private String version;
}
