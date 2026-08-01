package com.adl.et.telco.dte.epc.vqm.domain.meta_data;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.*;


@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class WorkFlowEntity {
    private Long apiId;
    private String apiName;
    private String apiDesc;
}
