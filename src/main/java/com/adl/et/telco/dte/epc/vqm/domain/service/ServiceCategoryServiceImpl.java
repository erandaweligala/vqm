package com.adl.et.telco.dte.epc.vqm.domain.service;

import com.adl.et.telco.dte.epc.vqm.application.constant.AppConstants;
import com.adl.et.telco.dte.epc.vqm.application.constant.ErrorConstants;
import com.adl.et.telco.dte.epc.vqm.application.exception.type.DomainException;
import com.adl.et.telco.dte.epc.vqm.domain.boundary.AdapterClientInterface;
import com.adl.et.telco.dte.epc.vqm.domain.boundary.ServiceCategoryService;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.servicecategory.ServiceCategoryByIdResponse;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.servicecategory.ServiceCategoryByIdWrapper;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.servicecategory.ServiceCategoryInfoResponse;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.servicecategory.ServiceCategoryInfoWrapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class ServiceCategoryServiceImpl implements ServiceCategoryService {

    @Value("${fields.getResourceCategory}")
    private String getResourceCategory;

    private final AdapterClientInterface adapterClientInterface;

    public ServiceCategoryServiceImpl(AdapterClientInterface adapterClientInterface) {
        this.adapterClientInterface = adapterClientInterface;
    }

    @Override
    public ServiceCategoryInfoResponse getServiceCategoryInfo(String offset, String limit) {

        ServiceCategoryInfoWrapper serviceCategoryInfoWrapper =
                adapterClientInterface.getServiceCategoryInfo(new HashMap<>(), getServiceCategoryQueryParams(offset, limit));

        if (Objects.isNull(serviceCategoryInfoWrapper)) {
            throw new DomainException(ErrorConstants.ERROR_GETTING_CATEGORY, ErrorConstants.ERROR_GETTING_CATEGORY_CODE);
        }

        ServiceCategoryInfoResponse serviceCategoryInfoResponse = new ServiceCategoryInfoResponse();
        serviceCategoryInfoResponse.setResourceCategoryList(serviceCategoryInfoWrapper.getServiceCategory());
        serviceCategoryInfoResponse.setTotalCount(Integer.parseInt(serviceCategoryInfoWrapper.getTotalCount()));
        return serviceCategoryInfoResponse;
    }

    @Override
    public ServiceCategoryByIdResponse getServiceCategoryById(String id) {

        ServiceCategoryByIdWrapper serviceCategoryByIdWrapper =
                adapterClientInterface.getServiceCategoryById(getServiceCategoryByIdPathParams(id),new HashMap<>());

        if (Objects.isNull(serviceCategoryByIdWrapper)) {
            throw new DomainException(ErrorConstants.ERROR_GETTING_CATEGORY, ErrorConstants.ERROR_GETTING_CATEGORY_CODE);
        }

        ServiceCategoryByIdResponse serviceCategoryByIdResponse = new ServiceCategoryByIdResponse();
        serviceCategoryByIdResponse.setServiceCategory(serviceCategoryByIdWrapper.getServiceCategory());

        return serviceCategoryByIdResponse;

    }

    Map<String, Object> getServiceCategoryByIdPathParams(String id){
        Map<String, Object> pathParams = new HashMap<>();
        pathParams.put(AppConstants.ID, id);
        return pathParams;
    }

    Map<String, Object> getServiceCategoryQueryParams(String offset, String limit){
        Map<String, Object> getQueryParams = new HashMap<>();
        getQueryParams.put(AppConstants.FIELDS, getResourceCategory);
        getQueryParams.put(AppConstants.OFFSET,offset);
        getQueryParams.put(AppConstants.LIMIT,limit);
        return getQueryParams;
    }
}
