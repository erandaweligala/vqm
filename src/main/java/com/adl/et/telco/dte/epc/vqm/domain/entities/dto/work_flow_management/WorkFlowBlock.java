package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.work_flow_management;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import org.springframework.data.mongodb.core.mapping.Field;

import java.util.List;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class WorkFlowBlock {
        private String blockType;
        private String blockId;
        private Double locationX;
        private Double locationY;
        private String parentNodeId;
        private String nodeId;
        @JsonProperty("class")
        @Field("class")
        private String className;
        @Field("method")
        @JsonProperty("method")
        private String methodName;
        private List<Param> param;
        @Field("case")
        @JsonProperty("case")
        private List<Cases> cases;
        @Field("default")
        @JsonProperty("default")
        private Defaults defaults;
        private List<WorkFlowVariable> variable;
        private String nextNode;

    }



