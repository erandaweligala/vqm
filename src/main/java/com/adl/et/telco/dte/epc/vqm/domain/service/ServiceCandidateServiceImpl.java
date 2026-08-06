package com.adl.et.telco.dte.epc.vqm.domain.service;

import com.adl.et.telco.dte.epc.vqm.application.constant.AppConstants;
import com.adl.et.telco.dte.epc.vqm.application.constant.ErrorConstants;
import com.adl.et.telco.dte.epc.vqm.application.exception.type.DomainException;
import com.adl.et.telco.dte.epc.vqm.domain.boundary.AdapterClientInterface;
import com.adl.et.telco.dte.epc.vqm.domain.boundary.ServiceCandidateService;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.service_candidate.*;
import lombok.SneakyThrows;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.net.URLDecoder;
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

    @SneakyThrows
    public ServiceCandidateData getServiceCandidatesList(String offset, String limit,String specName,String specId,String fields){

        ServiceCandidateDTOWrapper serviceCandidateDTOWrapper= adapterClientInterface.getServiceCandidatesList(new HashMap<>(), getCandidateListQueryParams(offset, limit,specName, specId, fields));

        ServiceCandidateData serviceCandidateData = new ServiceCandidateData();


        if(Objects.nonNull(serviceCandidateDTOWrapper.getServiceCandidate()) ) {
            serviceCandidateData.setServiceCandidates(serviceCandidateDTOWrapper.getServiceCandidate()
                    .stream()
                    .map(this::convertServiceSpecifications)
                    .collect(Collectors.toList()));
        }else {
            throw new DomainException(ErrorConstants.SERVICE_CANDIDATE_NOT_FOUND_ERROR_CODE, ErrorConstants.SERVICE_CANDIDATE_NOT_FOUND);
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
        serviceSpecifications.setSpecificationName(serviceSpecification.getServiceSpecification().getName());
        return serviceSpecifications;
    }

    @SneakyThrows
    private Map<String, Object> getCandidateListQueryParams(String offset, String limit,String name,String specId, String queryParams) {
        String decodedSpecificationName = "";
        String decodedSpecificationId ="";
        Map<String, Object> getQueryParams = new HashMap<>();
        if (Objects.nonNull(name)) {
            decodedSpecificationName = URLDecoder.decode(name, "UTF-8");
        }
        if(Objects.nonNull(specId)){
            decodedSpecificationId = URLDecoder.decode(specId,"UTF-8");
        }
        getQueryParams.put(AppConstants.SPECID,decodedSpecificationId);
        getQueryParams.put(AppConstants.SPEC_NAME, decodedSpecificationName);
        getQueryParams.put(AppConstants.FIELDS, getServiceCandidateListFields);
        getQueryParams.put(AppConstants.OFFSET, offset);
        getQueryParams.put(AppConstants.LIMIT, limit);
        return getQueryParams;
    }


    @SneakyThrows
    public ServiceCandidateByIdWrapper getServiceCandidateById(String id){

        ServiceCandidateByIdDTO serviceCandidateByIdDTO = adapterClientInterface.getServiceCandidateById(Map.of("id", id),new HashMap<>());


        ServiceCandidateByIdWrapper serviceCandidateByIdWrapper = new ServiceCandidateByIdWrapper();

        ServiceCandidateById serviceCandidateById=new ServiceCandidateById();
        serviceCandidateById.setId(serviceCandidateByIdDTO.getServiceCandidate().getId());
        serviceCandidateById.setName(serviceCandidateByIdDTO.getServiceCandidate().getName());
        serviceCandidateById.setDescription(serviceCandidateByIdDTO.getServiceCandidate().getDescription());
        serviceCandidateById.setStatus(serviceCandidateByIdDTO.getServiceCandidate().getStatus());
        serviceCandidateById.setVersion(serviceCandidateByIdDTO.getServiceCandidate().getVersion());
        serviceCandidateById.setServiceSpecification((serviceCandidateByIdDTO.getServiceCandidate().getServiceSpecification()));
        serviceCandidateById.setValidFor(serviceCandidateByIdDTO.getServiceCandidate().getValidFor());
        serviceCandidateById.setCategory(serviceCandidateByIdDTO.getServiceCandidate().getCategory());

        serviceCandidateByIdWrapper.setServiceCandidate(serviceCandidateById);

        return serviceCandidateByIdWrapper;

    }



}
