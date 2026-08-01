package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.service_candidate;

import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.ValidFor;
import lombok.Data;

import java.util.List;

@Data
public class ServiceCandidateById {
    private  String id;
    private  String name;
    private  String description;
    private  String status;
    private  String version;
    private ServiceSpecification serviceSpecification;
    private ValidFor validFor;
    private List<ServiceCategoryRef> category;
}
