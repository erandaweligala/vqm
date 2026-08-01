package com.adl.et.telco.dte.epc.vqm.domain.service;

import com.adl.et.telco.dte.epc.vqm.application.constant.AppConstants;
import com.adl.et.telco.dte.epc.vqm.application.constant.ErrorConstants;
import com.adl.et.telco.dte.epc.vqm.application.exception.type.DomainException;
import com.adl.et.telco.dte.epc.vqm.domain.boundary.AdapterClientInterface;
import com.adl.et.telco.dte.epc.vqm.domain.boundary.ResourceCandidateService;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.ResourceCandidateInfoWrapper;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.resourcecandidate.*;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.*;

@Service
public class ResourceCandidateServiceImpl implements ResourceCandidateService {

    public static final Logger LOGGER = LogManager.getLogger(ResourceCandidateServiceImpl.class);

    @Value("${fields.getResourceCandidateList}")
    private String getResourceCandidateListFields;

    private final AdapterClientInterface adapterClientInterface;

    public ResourceCandidateServiceImpl(AdapterClientInterface adapterClientInterface) {
        this.adapterClientInterface = adapterClientInterface;
    }

    @Override
    public ResourceCandidateInfoResponse getResourceCandidateInfo(String offset, String limit) {

        ResourceCandidateInfoWrapper resourceCandidateInfoWrapper =
                adapterClientInterface.getResourceCandidateInfo(new HashMap<>(), getResourceCandidateQueryParams(offset, limit));

        if (Objects.isNull(resourceCandidateInfoWrapper)) {
            throw new DomainException(ErrorConstants.ERROR_GETTING_RESOURCE_CANDIDATE, ErrorConstants.ERROR_GETTING_RESOURCE_CANDIDATE_CODE);
        }

        ResourceCandidateInfoResponse resourceCandidateInfoResponse = new ResourceCandidateInfoResponse();
        resourceCandidateInfoResponse.setResourceCandidate(resourceCandidateInfoWrapper.getResourceCandidate());
        resourceCandidateInfoResponse.setTotalCount(Integer.parseInt(resourceCandidateInfoWrapper.getTotalCount()));
        return resourceCandidateInfoResponse;

    }

    @Override
    public ResourceCandidateByIdResponse getResourceCandidateById(String id) {

        ResourceCandidateByIdWrapper resourceCandidateInfoWrapper =
                adapterClientInterface.getResourceCandidateById(getResourceCandidateByIdPathParams(id),new HashMap<>());

        if (Objects.isNull(resourceCandidateInfoWrapper)) {
            throw new DomainException(ErrorConstants.ERROR_GETTING_RESOURCE_CANDIDATE_BY_INFO, ErrorConstants.ERROR_GETTING_RESOURCE_CANDIDATE_BY_INFO_CODE);
        }

        ResourceCandidateByIdResponse resourceCandidateByIdResponse = new ResourceCandidateByIdResponse();
        resourceCandidateByIdResponse.setResourceCandidate(resourceCandidateInfoWrapper.getResourceCandidate());

        return resourceCandidateByIdResponse;

    }

    public ResourceCandidateListBySpecResponse getResourceCandidatesList(String offset, String limit, String specName, String specId, String fields){

        ResourceCandidateDTOWrapper resourceCandidateDTOWrapper= adapterClientInterface.getResourceCandidatesList(new HashMap<>(), getCandidateListQueryParams(offset, limit,specName, specId, fields));

        if (Objects.isNull(resourceCandidateDTOWrapper)) {
            throw new DomainException(ErrorConstants.ERROR_GETTING_RESOURCE_CANDIDATE, ErrorConstants.ERROR_GETTING_RESOURCE_CANDIDATE_CODE);
        }

        ResourceCandidateListBySpecResponse resourceCandidateListBySpecResponse = new ResourceCandidateListBySpecResponse();

        resourceCandidateListBySpecResponse.setResourceCandidate(resourceCandidateDTOWrapper.getResourceCandidate());
        resourceCandidateListBySpecResponse.setTotalCount(Integer.parseInt(resourceCandidateDTOWrapper.getTotalCount().toString()));
        return resourceCandidateListBySpecResponse;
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
        getQueryParams.put(AppConstants.FIELDS, getResourceCandidateListFields);
        getQueryParams.put(AppConstants.OFFSET, offset);
        getQueryParams.put(AppConstants.LIMIT, limit);
        return getQueryParams;
    }

    Map<String, Object> getResourceCandidateQueryParams(String offset, String limit){
        Map<String, Object> getQueryParams = new HashMap<>();
        getQueryParams.put(AppConstants.OFFSET,offset);
        getQueryParams.put(AppConstants.LIMIT,limit);
        return getQueryParams;
    }

    Map<String, Object> getResourceCandidateByIdPathParams(String id){
        Map<String, Object> pathParams = new HashMap<>();
        pathParams.put(AppConstants.ID, id);
        return pathParams;
    }
}
