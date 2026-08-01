package com.adl.et.telco.dte.epc.vqm.domain.meta_data;


import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

import java.util.List;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class WorkFlowEntityWrapper {
    private long totalCount;
    private List<WorkFlowEntity> workflow;
}
