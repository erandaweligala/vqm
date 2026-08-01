package com.adl.et.telco.dte.epc.vqm.domain.entities.dto;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Getter
@Setter
@Document(collection = "MetaDataManagement")
public class MetaDataEntity {

    @Id
    private String id;
    private String name;
    private String metaDataType;
    private String status;
    private String description;

}
