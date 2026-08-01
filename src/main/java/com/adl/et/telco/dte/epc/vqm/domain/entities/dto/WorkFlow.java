package com.adl.et.telco.dte.epc.vqm.domain.entities.dto;

import lombok.*;
import org.springframework.data.mongodb.core.mapping.Document;

import javax.persistence.Id;

@Getter
@Setter
@ToString
@Document(collection = "workFlows")
@NoArgsConstructor
@AllArgsConstructor
public class WorkFlow {
    @Id
    private String id;
    private String status;
    private String workflowType;
    private String fedWorkFlow;
    private String orderingWF;
    private String desc;

}
