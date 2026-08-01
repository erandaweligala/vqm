package com.adl.et.telco.dte.epc.vqm.domain.service;
import com.adl.et.telco.dte.epc.vqm.application.constant.AppConstants;
import com.adl.et.telco.dte.epc.vqm.domain.boundary.AdapterClientInterface;
import com.adl.et.telco.dte.epc.vqm.domain.boundary.CategoryService;
import com.adl.et.telco.dte.epc.vqm.application.constant.ErrorConstants;
import com.adl.et.telco.dte.epc.vqm.application.exception.type.DomainException;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import java.util.Objects;
import java.util.stream.Collectors;

import java.util.*;

@Service
public class CategoryServiceImpl implements CategoryService {


    @Value("${fields.getCategoriesInfo}")
    private String getCategoryFields;


    private final AdapterClientInterface adapterClientInterface;


    public CategoryServiceImpl( AdapterClientInterface adapterClientInterface ) {
        this.adapterClientInterface = adapterClientInterface;

    }


    /**
     * Retrieves the price plan metadata based on the specified offset, limit, and query parameters
     *
     * @param offset      The offset for pagination
     * @param limit       The limit for pagination
     * @return The PricePlanMetaData object containing the retrieved price plan metadata
     */

    public CategoryData getCategoryInfo(String offset, String limit, String id, String status) {
        CategoryInfoWrapper categoryInfo = adapterClientInterface.getCategoryInfo(new HashMap<>(), categoryInfoQueryParams(offset, limit, id, getCategoryFields));

        if (Objects.isNull(categoryInfo) || Objects.isNull(categoryInfo.getCategoryInfo())) {
            throw new DomainException(ErrorConstants.ERROR_GETTING_CATEGORY, ErrorConstants.ERROR_GETTING_CATEGORY_CODE);
        }

        List<CategoryInformation> categoryInformationList = categoryInfo.getCategoryInfo().stream()
                .filter(info -> status != null || (info.getLifecycleStatus() != null && info.getLifecycleStatus().equalsIgnoreCase(AppConstants.ACTIVE)))
                .map(info -> {
                    CategoryInformation categoryInformation = new CategoryInformation();
                    categoryInformation.setId(info.getId());
                    categoryInformation.setName(info.getName());
                    categoryInformation.setHref(info.getHref());
                    categoryInformation.setVersion(info.getVersion());
                    categoryInformation.setDescription(info.getDescription());
                    categoryInformation.setLifecycleStatus(info.getLifecycleStatus());
                    categoryInformation.setValidFor(info.getValidFor());
                    if (Objects.nonNull(info.getSubCategory())) {
                        categoryInformation.setSubCategoryId(getSubCategoryList(info.getSubCategory()));
                    }
                    return categoryInformation;
                })
                .collect(Collectors.toList());

        CategoryData categoryData = new CategoryData();
        categoryData.setCategoryInfo(categoryInformationList);
        categoryData.setCount(Integer.parseInt(categoryInfo.getTotalCount().toString()));
        return categoryData;
    }

    public List<String> getSubCategoryList(List<SubCategory> subCategoryList){
        List<String> subCategoryIdList = new ArrayList<>();

        for(SubCategory subCategory: subCategoryList){
            subCategoryIdList.add(subCategory.getId());
        }
        return subCategoryIdList;
    }

    private Map<String, Object> categoryInfoQueryParams(String offset, String limit, String id, String fields){
        Map<String, Object> getQueryParams = new HashMap<>();
        getQueryParams.put(AppConstants.FIELDS, fields);
        getQueryParams.put(AppConstants.OFFSET,offset);
        getQueryParams.put(AppConstants.LIMIT,limit);
        getQueryParams.put(AppConstants.ID,id);
        getQueryParams.values().removeIf((Objects::isNull));





        return getQueryParams;
    }




}
