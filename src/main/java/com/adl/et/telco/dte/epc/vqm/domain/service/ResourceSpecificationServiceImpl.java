package com.adl.et.telco.dte.epc.vqm.domain.service;

import com.adl.et.telco.dte.epc.vqm.application.constant.AppConstants;
import com.adl.et.telco.dte.epc.vqm.application.constant.ErrorConstants;
import com.adl.et.telco.dte.epc.vqm.application.exception.type.DomainException;
import com.adl.et.telco.dte.epc.vqm.domain.boundary.AdapterClientInterface;
import com.adl.et.telco.dte.epc.vqm.domain.boundary.ResourceSpecificationService;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.ResourceSpecificationByIdWrapper;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.ResourceSpecificationWrapper;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.resourcespecification.*;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class ResourceSpecificationServiceImpl implements ResourceSpecificationService {

    public static final Logger LOGGER = LogManager.getLogger(ResourceSpecificationServiceImpl.class);

    @Value("${fields.getResourceSpecification}")
    private String getResourceSpecification;

    private final AdapterClientInterface adapterClientInterface;

    public ResourceSpecificationServiceImpl(AdapterClientInterface adapterClientInterface) {
        this.adapterClientInterface = adapterClientInterface;
    }

    @Override
    public ResourceSpecificationResponse getResourceSpecification(String offset, String limit) {


        ResourceSpecificationWrapper resourceSpecificationDtoWrapper =
                adapterClientInterface.getResourceSpecification(new HashMap<>(), getResourceSpecificationQueryParams(offset, limit));

        if (Objects.isNull(resourceSpecificationDtoWrapper)) {
            throw new DomainException(ErrorConstants.ERROR_GETTING_RESOURCE_SPECIFICATION, ErrorConstants.ERROR_GETTING_RESOURCE_SPECIFICATION_CODE);
        }

        List<ResourceSpecificationResponseDto> resourceSpecificationResponseDtoList = new ArrayList<>();

        if(Objects.nonNull(resourceSpecificationDtoWrapper.getResourceSpecification())){

            resourceSpecificationResponseDtoList = resourceSpecificationDtoWrapper.getResourceSpecification().stream()
                    .map(resourceSpecificationDto -> {
                        ResourceSpecificationResponseDto resourceSpecificationResponseDto = new ResourceSpecificationResponseDto();
                        resourceSpecificationResponseDto.setId(resourceSpecificationDto.getId());
                        resourceSpecificationResponseDto.setName(resourceSpecificationDto.getName());
                        resourceSpecificationResponseDto.setDescription(resourceSpecificationDto.getDescription());
                        resourceSpecificationResponseDto.setStatus(resourceSpecificationDto.getLifecycleStatus());
                        resourceSpecificationResponseDto.setValidFor(resourceSpecificationDto.getValidFor());
                        if (Objects.nonNull(resourceSpecificationDto.getRelatedParty()) && !resourceSpecificationDto.getRelatedParty().isEmpty()) {
                            resourceSpecificationResponseDto.setRole(resourceSpecificationDto.getRelatedParty().get(0).getRole());
                        }
                        return resourceSpecificationResponseDto;
                    })
                    .collect(Collectors.toList());
        }

        ResourceSpecificationResponse resourceSpecificationResponse = new ResourceSpecificationResponse();
        resourceSpecificationResponse.setResourceSpecifications(resourceSpecificationResponseDtoList);
        resourceSpecificationResponse.setTotalCount(Integer.parseInt(resourceSpecificationDtoWrapper.getTotalCount()));

        return resourceSpecificationResponse;

    }

    @Override
    public ResourceSpecificationByIdResponse getResourceSpecificationById(String id) {

        ResourceSpecificationByIdWrapper resourceSpecificationByIdWrapper =
                adapterClientInterface.getResourceSpecificationById(getResourceSpecificationByIdPathParams(id),new HashMap<>());

        if (Objects.isNull(resourceSpecificationByIdWrapper) || Objects.isNull(resourceSpecificationByIdWrapper.getResourceSpecification())) {
            throw new DomainException(ErrorConstants.ERROR_GETTING_RESOURCE_SPECIFICATION_BY_ID, ErrorConstants.ERROR_GETTING_RESOURCE_SPECIFICATION_CODE);
        }
        GetResourceSpecificationByIdDto resourceSpecification = resourceSpecificationByIdWrapper.getResourceSpecification();

        ResourceSpecificationByIdResponseDto resourceSpecificationByIdResponseDto = new ResourceSpecificationByIdResponseDto();

        resourceSpecificationByIdResponseDto.setId(resourceSpecification.getId());
        resourceSpecificationByIdResponseDto.setHref(resourceSpecification.getHref());
        resourceSpecificationByIdResponseDto.setName(resourceSpecification.getName());
        resourceSpecificationByIdResponseDto.setDescription(resourceSpecification.getDescription());
        resourceSpecificationByIdResponseDto.setCategory(resourceSpecification.getCategory());
        resourceSpecificationByIdResponseDto.setLifecycleStatus(resourceSpecification.getLifecycleStatus());
        resourceSpecificationByIdResponseDto.setValidFor(resourceSpecification.getValidFor());

        if (Objects.nonNull(resourceSpecification.getResourceSpecRelationship()) &&
                !resourceSpecification.getResourceSpecRelationship().isEmpty()) {

            resourceSpecificationByIdResponseDto.setResourceSpecRelationship(resourceSpecification.getResourceSpecRelationship().get(0));
        }

        resourceSpecificationByIdResponseDto.setResourceSpecCharacteristic(resourceSpecification.getResourceSpecCharacteristic());

        ResourceSpecificationByIdResponse resourceSpecificationByIdResponse = new ResourceSpecificationByIdResponse();
        resourceSpecificationByIdResponse.setResourceSpecification(resourceSpecificationByIdResponseDto);
        return resourceSpecificationByIdResponse;
    }

    Map<String, Object> getResourceSpecificationByIdPathParams(String id){
        Map<String, Object> pathParams = new HashMap<>();
        pathParams.put(AppConstants.ID, id);
        return pathParams;
    }

    Map<String, Object> getResourceSpecificationQueryParams(String offset, String limit){
        Map<String, Object> getQueryParams = new HashMap<>();
        getQueryParams.put(AppConstants.FIELDS, getResourceSpecification);
        getQueryParams.put(AppConstants.OFFSET,offset);
        getQueryParams.put(AppConstants.LIMIT,limit);
        return getQueryParams;
    }
}
