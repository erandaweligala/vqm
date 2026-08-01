package com.adl.et.telco.dte.epc.vqm.domain.entities.dto;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.mongodb.core.mapping.Document;

import javax.persistence.Id;

@Getter
@Setter
@Document(collection = "AlgorithmType")
public class AlgoType {

    @Id
    private String id;
    private String name;
    private PlanType planType;
    private String status;
    private String description;

}
