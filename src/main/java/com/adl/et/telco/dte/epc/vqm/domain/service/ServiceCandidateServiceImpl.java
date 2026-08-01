package com.adl.et.telco.dte.epc.vqm.domain.service;

import com.adl.et.telco.dte.epc.vqm.application.constant.AppConstants;
import com.adl.et.telco.dte.epc.vqm.application.constant.ErrorConstants;
import com.adl.et.telco.dte.epc.vqm.application.exception.type.DomainException;
import com.adl.et.telco.dte.epc.vqm.domain.boundary.AdapterClientInterface;
import com.adl.et.telco.dte.epc.vqm.domain.boundary.ServiceCandidateService;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.service_candidate.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
public class ServiceCandidateServiceImpl implements ServiceCandidateService {

    @Value("${fields.getServiceCandidateList}")
    private String getServiceCandidateListFields;

    private final AdapterClientInterface adapterClientInterface;


    public ServiceCandidateServiceImpl(AdapterClientInterface adapterClientInterface) {
        this.adapterClientInterface = adapterClientInterface;
    }

    public ServiceCandidateData getServiceCandidatesList(String offset, String limit,String specName,String specId,String fields){

        ServiceCandidateDTOWrapper serviceCandidateDTOWrapper= adapterClientInterface.getServiceCandidatesList(new HashMap<>(), getCandidateListQueryParams(offset, limit,specName, specId, fields));

        ServiceCandidateData serviceCandidateData = new ServiceCandidateData();


        if(Objects.nonNull(serviceCandidateDTOWrapper) && Objects.nonNull(serviceCandidateDTOWrapper.getServiceCandidate()) ) {
            serviceCandidateData.setServiceCandidates(serviceCandidateDTOWrapper.getServiceCandidate()
                    .stream()
                    .map(this::convertServiceSpecifications)
                    .collect(Collectors.toList()));
        }else {
            throw new DomainException(ErrorConstants.SERVICE_CANDIDATE_NOT_FOUND_MESSAGE, ErrorConstants.SERVICE_CANDIDATE_NOT_FOUND_ERROR_CODE);
        }

        serviceCandidateData.setTotalCount(Integer.parseInt(serviceCandidateDTOWrapper.getTotalCount().toString()));
        return serviceCandidateData;
    }



    private ServiceSpecifications convertServiceSpecifications(ServiceCandidate serviceSpecification) {
        ServiceSpecifications serviceSpecifications = new ServiceSpecifications();
        serviceSpecifications.setId(serviceSpecification.getId());
        serviceSpecifications.setName(serviceSpecification.getName());
        serviceSpecifications.setLifecycleStatus(serviceSpecification.getLifecycleStatus());
        serviceSpecifications.setDescription(serviceSpecification.getDescription());
        serviceSpecifications.setSpecificationName(Objects.nonNull(serviceSpecification.getServiceSpecification())
                ? serviceSpecification.getServiceSpecification().getName()
                : null);
        return serviceSpecifications;
    }

    private Map<String, Object> getCandidateListQueryParams(String offset, String limit,String name,String specId, String queryParams) {
        String decodedSpecificationName = "";
        String decodedSpecificationId ="";
        Map<String, Object> getQueryParams = new HashMap<>();
        if (Objects.nonNull(name)) {
            decodedSpecificationName = URLDecoder.decode(name, StandardCharsets.UTF_8);
        }
        if(Objects.nonNull(specId)){
            decodedSpecificationId = URLDecoder.decode(specId, StandardCharsets.UTF_8);
        }
        getQueryParams.put(AppConstants.SPECID,decodedSpecificationId);
        getQueryParams.put(AppConstants.SPEC_NAME, decodedSpecificationName);
        getQueryParams.put(AppConstants.FIELDS, getServiceCandidateListFields);
        getQueryParams.put(AppConstants.OFFSET, offset);
        getQueryParams.put(AppConstants.LIMIT, limit);
        return getQueryParams;
    }


    public ServiceCandidateByIdWrapper getServiceCandidateById(String id){

        ServiceCandidateByIdDTO serviceCandidateByIdDTO = adapterClientInterface.getServiceCandidateById(Map.of("id", id),new HashMap<>());

        if (Objects.isNull(serviceCandidateByIdDTO) || Objects.isNull(serviceCandidateByIdDTO.getServiceCandidate())) {
            throw new DomainException(ErrorConstants.SERVICE_CANDIDATE_NOT_FOUND_MESSAGE, ErrorConstants.SERVICE_CANDIDATE_NOT_FOUND_ERROR_CODE);
        }
        ServiceCandidateById candidate = serviceCandidateByIdDTO.getServiceCandidate();

        ServiceCandidateByIdWrapper serviceCandidateByIdWrapper = new ServiceCandidateByIdWrapper();

        ServiceCandidateById serviceCandidateById=new ServiceCandidateById();
        serviceCandidateById.setId(candidate.getId());
        serviceCandidateById.setName(candidate.getName());
        serviceCandidateById.setDescription(candidate.getDescription());
        serviceCandidateById.setStatus(candidate.getStatus());
        serviceCandidateById.setVersion(candidate.getVersion());
        serviceCandidateById.setServiceSpecification(candidate.getServiceSpecification());
        serviceCandidateById.setValidFor(candidate.getValidFor());
        serviceCandidateById.setCategory(candidate.getCategory());

        serviceCandidateByIdWrapper.setServiceCandidate(serviceCandidateById);

        return serviceCandidateByIdWrapper;

    }



}
