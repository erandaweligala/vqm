package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.work_flow_management;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import java.util.List;

@Document(collection = "workFlowDefinition")
@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class WorkFlowById {
    @Id
    private Long id;
    private String name;
    private String description;
    private List<WorkFlowBlock> workFlows;
    @Field("return")
    @JsonProperty("return")
    private WorkFlowReturn returns;
    @JsonProperty("class")
    @Field("class")
    private String classString;
}
