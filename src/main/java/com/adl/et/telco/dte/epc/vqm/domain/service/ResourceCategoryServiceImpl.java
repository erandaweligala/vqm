package com.adl.et.telco.dte.epc.vqm.domain.service;

import com.adl.et.telco.dte.epc.vqm.application.constant.AppConstants;
import com.adl.et.telco.dte.epc.vqm.application.constant.ErrorConstants;
import com.adl.et.telco.dte.epc.vqm.application.exception.type.DomainException;
import com.adl.et.telco.dte.epc.vqm.domain.boundary.AdapterClientInterface;
import com.adl.et.telco.dte.epc.vqm.domain.boundary.ResourceCategoryService;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.resourcecategory.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class ResourceCategoryServiceImpl implements ResourceCategoryService {

    @Value("${fields.getResourceCategory}")
    private String getResourceCategory;

    private final AdapterClientInterface adapterClientInterface;

    public ResourceCategoryServiceImpl(AdapterClientInterface adapterClientInterface) {
        this.adapterClientInterface = adapterClientInterface;
    }

    @Override
    public ResourceCategoryInfoResponse getResourceCategoryInfo(String offset, String limit) {

        ResourceCategoryInfoWrapper resourceCategoryInfoWrapper =
                adapterClientInterface.getResourceCategoryInfo(new HashMap<>(), getResourceCategoryQueryParams(offset, limit));

        if (Objects.isNull(resourceCategoryInfoWrapper)) {
            throw new DomainException(ErrorConstants.ERROR_GETTING_CATEGORY, ErrorConstants.ERROR_GETTING_CATEGORY_CODE);
        }

        List<ResourceCategoryInfoDTO> resourceCategoryInfoDTOList = new ArrayList<>();

        if(Objects.nonNull(resourceCategoryInfoWrapper.getResourceCategory())){

            resourceCategoryInfoDTOList = resourceCategoryInfoWrapper.getResourceCategory().stream()
                    .map(resourceCategoryDTO -> {
                        ResourceCategoryInfoDTO resourceCategoryInfoDTO = new ResourceCategoryInfoDTO();
                        resourceCategoryInfoDTO.setId(resourceCategoryDTO.getId());
                        resourceCategoryInfoDTO.setName(resourceCategoryDTO.getName());
                        resourceCategoryInfoDTO.setDescription(resourceCategoryDTO.getDescription());
                        resourceCategoryInfoDTO.setLifecycleStatus(resourceCategoryDTO.getLifecycleStatus());
                        resourceCategoryInfoDTO.setIsRoot(resourceCategoryDTO.getIsRoot());
                        return resourceCategoryInfoDTO;
                    })
                    .collect(Collectors.toList());
        }
        ResourceCategoryInfoResponse resourceCategoryInfoResponse = new ResourceCategoryInfoResponse();
        resourceCategoryInfoResponse.setResourceCategoryList(resourceCategoryInfoDTOList);
        resourceCategoryInfoResponse.setTotalCount(Integer.parseInt(resourceCategoryInfoWrapper.getTotalCount()));
        return resourceCategoryInfoResponse;
    }

    @Override
    public ResourceCategoryByIdResponse getResourceCategoryById(String id) {

        ResourceCategoryByIdWrapper resourceCategoryByIdWrapper =
                adapterClientInterface.getResourceCategoryById(getResourceCategoryByIdPathParams(id),new HashMap<>());

        if (Objects.isNull(resourceCategoryByIdWrapper)) {
            throw new DomainException(ErrorConstants.ERROR_GETTING_CATEGORY, ErrorConstants.ERROR_GETTING_CATEGORY_CODE);
        }

        ResourceCategoryByIdResponse resourceCategoryByIdResponse = new ResourceCategoryByIdResponse();
        resourceCategoryByIdResponse.setResourceCategory(resourceCategoryByIdWrapper.getResourceCategory());

        return resourceCategoryByIdResponse;

    }

    Map<String, Object> getResourceCategoryByIdPathParams(String id){
        Map<String, Object> pathParams = new HashMap<>();
        pathParams.put(AppConstants.ID, id);
        return pathParams;
    }

    Map<String, Object> getResourceCategoryQueryParams(String offset, String limit){
        Map<String, Object> getQueryParams = new HashMap<>();
        getQueryParams.put(AppConstants.FIELDS, getResourceCategory);
        if(!offset.isEmpty() && !limit.isEmpty()){
            getQueryParams.put(AppConstants.OFFSET,offset);
            getQueryParams.put(AppConstants.LIMIT,limit);
        }
        return getQueryParams;
    }
}
